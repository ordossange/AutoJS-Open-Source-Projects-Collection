from typing import Dict, Any, Callable, Optional
from datetime import datetime
import os
from dotenv import load_dotenv
load_dotenv()
import json
import pickle
import uuid

import numpy as np
import pandas as pd


# ============================================================
# POSTGRESQL IMPORT
# ============================================================

try:
    import psycopg2
    from psycopg2.extras import Json

    POSTGRES_AVAILABLE = True

except ImportError:
    psycopg2 = None
    Json = None
    POSTGRES_AVAILABLE = False


# ============================================================
# CHROMADB IMPORT
# ============================================================

try:
    import chromadb

    CHROMADB_AVAILABLE = True

except ImportError:
    chromadb = None
    CHROMADB_AVAILABLE = False


# ============================================================
# LANGGRAPH IMPORTS
# ============================================================

try:
    from langgraph.graph import StateGraph, END
    from langgraph.checkpoint.memory import MemorySaver

    LANGGRAPH_AVAILABLE = True

except ImportError:

    StateGraph = None
    END = "__end__"
    MemorySaver = None
    LANGGRAPH_AVAILABLE = False


# ============================================================
# EXISTING PROJECT IMPORTS
# ============================================================

from core.state import DataScienceState, AgentLogEntry

from agents.data_prep_agent import DataPreparationAgent
from agents.feature_eng_agent import FeatureEngineeringAgent
from agents.experiment_agent import ExperimentAgent
from agents.explainability_agent import ExplainabilityAgent


# ============================================================
# AUTONOMOUS PIPELINE ORCHESTRATOR
# ============================================================

class AutonomousPipelineOrchestrator:

    """
    Coordinates Data Preparation, Feature Engineering,
    Experimentation, and Explainability.

    Implements:

    1. Conditional Data Preparation skipping.
    2. Conditional Feature Engineering skipping.
    3. Conditional feedback routing.
    4. Human-in-the-Loop support through external approval gates.
    5. LangGraph checkpointing.
    6. PostgreSQL persistent result storage.
    7. ChromaDB searchable result storage.
    """

    def __init__(
        self,
        llm_router=None,
        output_dir: str = "exports",
        satisfaction_threshold: float = 0.80,
        max_optimization_loops: int = 3,
        checkpointer=None
    ):

        self.llm_router = llm_router
        self.output_dir = output_dir

        self.satisfaction_threshold = satisfaction_threshold
        self.max_optimization_loops = max_optimization_loops

        self.max_feature_retries = max_optimization_loops

        # ====================================================
        # INITIALIZE AGENTS
        # ====================================================

        self.prep_agent = DataPreparationAgent(
            llm_router=llm_router
        )

        self.feat_agent = FeatureEngineeringAgent(
            llm_router=llm_router
        )

        self.exp_agent = ExperimentAgent(
            llm_router=llm_router
        )

        self.expl_agent = ExplainabilityAgent(
            llm_router=llm_router,
            output_dir=output_dir
        )

        # ====================================================
        # INITIALIZE CHECKPOINTER
        # ====================================================

        if checkpointer is not None:

            self.checkpointer = checkpointer

        elif LANGGRAPH_AVAILABLE and MemorySaver is not None:

            self.checkpointer = MemorySaver()

        else:

            self.checkpointer = None

        # ====================================================
        # INITIALIZE POSTGRESQL
        # ====================================================

        self.postgres_connection = None

        self._initialize_postgresql()

        # ====================================================
        # INITIALIZE CHROMADB
        # ====================================================

        self.chroma_client = None
        self.chroma_collection = None

        self._initialize_chromadb()

        # ====================================================
        # BUILD LANGGRAPH WORKFLOW
        # ====================================================

        self.compiled_graph = self.build_graph(
            checkpointer=self.checkpointer
        )

    # =========================================================
    # FEATURE ENGINEERING SKIP FLAG
    # =========================================================

    def _feature_engineering_is_skipped(
        self,
        state: DataScienceState
    ) -> bool:

        """
        Centralized Feature Engineering skip detection.

        Canonical key:
            skip_feature_engineering

        Backward-compatible key:
            skip_feature_eng
        """

        return bool(

            state.get(
                "skip_feature_engineering",
                False
            )

            or state.get(
                "skip_feature_eng",
                False
            )

            or state.get(
                "force_skip_feature_engineering",
                False
            )
        )

    # =========================================================
    # MODEL-READY DATASET FOR THE EXPERIMENT AGENT
    # (used only when Feature Engineering is skipped)
    # =========================================================

    def _prepare_dataset_for_experiment(
        self,
        df: pd.DataFrame,
        target: Optional[str]
    ) -> pd.DataFrame:

        """
        When Feature Engineering is skipped, the Experiment Agent
        receives the prepared (or even raw) dataset directly.

        The Experiment Agent only trains on numeric columns and cannot
        handle missing values, so this applies a minimal, safe conversion:

            - drops rows with a missing target
            - converts datetime / boolean columns to numbers
            - label-encodes categorical columns
            - drops identifier-like text columns (every value unique)
            - fills missing numeric values with the median
            - label-encodes a non-numeric target

        No feature creation, scaling or selection is performed.
        """

        from sklearn.preprocessing import LabelEncoder

        df_out = df.copy()

        if target is None or target not in df_out.columns:

            raise ValueError(
                "Cannot prepare dataset for the Experiment Agent: "
                "target column is missing."
            )

        df_out = df_out.replace(
            [np.inf, -np.inf],
            np.nan
        )

        df_out = df_out.dropna(
            subset=[target]
        ).reset_index(drop=True)

        feature_cols = [
            c for c in df_out.columns
            if c != target
        ]

        for col in feature_cols:

            series = df_out[col]

            if pd.api.types.is_datetime64_any_dtype(series):

                df_out[col] = (
                    series - pd.Timestamp("1970-01-01")
                ).dt.days

            elif pd.api.types.is_bool_dtype(series):

                df_out[col] = series.astype(int)

            elif not pd.api.types.is_numeric_dtype(series):

                non_null = series.dropna()

                # Drop empty and identifier-like columns.
                if (
                    non_null.empty
                    or (
                        len(df_out) > 1
                        and non_null.nunique() == len(df_out)
                    )
                ):

                    df_out = df_out.drop(columns=[col])

                    continue

                df_out[col] = pd.factorize(
                    series.astype(str)
                )[0]

        remaining_features = [
            c for c in df_out.columns
            if c != target
        ]

        if not remaining_features:

            raise ValueError(
                "No usable feature columns remain for the "
                "Experiment Agent after skipping Feature Engineering."
            )

        for col in remaining_features:

            if df_out[col].isna().any():

                median_value = df_out[col].median()

                df_out[col] = df_out[col].fillna(
                    0 if pd.isna(median_value) else median_value
                )

        if not pd.api.types.is_numeric_dtype(df_out[target]):

            df_out[target] = LabelEncoder().fit_transform(
                df_out[target].astype(str)
            )

        return df_out

    # =========================================================
    # POSTGRESQL INITIALIZATION
    # =========================================================

    def _initialize_postgresql(self):

        if not POSTGRES_AVAILABLE:

            print(
                "WARNING: psycopg2 is not installed. "
                "PostgreSQL persistence disabled."
            )

            return

        try:

            self.postgres_connection = psycopg2.connect(

                host=os.getenv(
                    "POSTGRES_HOST",
                    "localhost"
                ),

                port=os.getenv(
                    "POSTGRES_PORT",
                    "5432"
                ),

                database=os.getenv(
                    "POSTGRES_DB",
                    "autoxlab"
                ),

                user=os.getenv(
                    "POSTGRES_USER",
                    "postgres"
                ),

                password=os.getenv(
                    "POSTGRES_PASSWORD",
                    "postgres"
                )
            )

            self.postgres_connection.autocommit = True

            cursor = self.postgres_connection.cursor()

            cursor.execute(
                """
                CREATE TABLE IF NOT EXISTS pipeline_results (
                    id UUID PRIMARY KEY,
                    thread_id TEXT,
                    dataset_name TEXT,
                    current_step TEXT,
                    result_type TEXT,
                    result_json JSONB,
                    serialized_state BYTEA,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """
            )

            cursor.execute(
                """
                CREATE INDEX IF NOT EXISTS idx_pipeline_results_thread
                ON pipeline_results(thread_id)
                """
            )

            cursor.execute(
                """
                CREATE INDEX IF NOT EXISTS idx_pipeline_results_dataset
                ON pipeline_results(dataset_name)
                """
            )

            cursor.close()

            print(
                "PostgreSQL persistent storage initialized successfully."
            )

        except Exception as e:

            self.postgres_connection = None

            print(
                f"WARNING: PostgreSQL initialization failed: {e}"
            )

    # =========================================================
    # CHROMADB INITIALIZATION
    # =========================================================

    def _initialize_chromadb(self):

        if not CHROMADB_AVAILABLE:

            print(
                "WARNING: chromadb is not installed. "
                "ChromaDB persistence disabled."
            )

            return

        try:

            chroma_directory = os.getenv(
                "CHROMA_PERSIST_DIRECTORY",
                os.path.join(
                    self.output_dir,
                    "chromadb"
                )
            )

            os.makedirs(
                chroma_directory,
                exist_ok=True
            )

            self.chroma_client = chromadb.PersistentClient(
                path=chroma_directory
            )

            self.chroma_collection = (
                self.chroma_client.get_or_create_collection(
                    name="autoxlab_pipeline_results"
                )
            )

            print(
                "ChromaDB persistent storage initialized successfully."
            )

        except Exception as e:

            self.chroma_client = None
            self.chroma_collection = None

            print(
                f"WARNING: ChromaDB initialization failed: {e}"
            )

    # =========================================================
    # MAKE STATE JSON SERIALIZABLE
    # =========================================================

    def _make_json_safe(self, value):

        try:

            if value is None:
                return None

            if isinstance(
                value,
                (str, int, float, bool)
            ):
                return value

            if isinstance(value, dict):

                return {
                    str(k): self._make_json_safe(v)
                    for k, v in value.items()
                }

            if isinstance(value, (list, tuple, set)):

                return [
                    self._make_json_safe(v)
                    for v in value
                ]

            if hasattr(value, "to_dict"):

                try:

                    return value.to_dict(
                        orient="records"
                    )

                except Exception:

                    return str(value)

            if hasattr(value, "tolist"):

                try:

                    return value.tolist()

                except Exception:

                    return str(value)

            return str(value)

        except Exception:

            return str(value)

    # =========================================================
    # CREATE PIPELINE RESULT SUMMARY
    # =========================================================

    def _build_result_summary(
        self,
        state: DataScienceState,
        result_type: str
    ):

        summary = {

            "dataset_name": state.get(
                "dataset_name",
                "unknown_dataset"
            ),

            "current_step": state.get(
                "current_step",
                "unknown"
            ),

            "result_type": result_type,

            "best_model_name": state.get(
                "best_model_name",
                "unknown"
            ),

            "best_model_metrics": self._make_json_safe(
                state.get(
                    "best_model_metrics",
                    {}
                )
            ),

            "selected_features": self._make_json_safe(
                state.get(
                    "selected_features",
                    []
                )
            ),

            "optimization_history": self._make_json_safe(
                state.get(
                    "optimization_history",
                    []
                )
            ),

            "agent_logs": self._make_json_safe(
                state.get(
                    "agent_logs",
                    []
                )
            ),

            "experiment_satisfactory": state.get(
                "experiment_satisfactory"
            ),

            "feature_engineering_skipped":
                self._feature_engineering_is_skipped(state),

            "re_engineering_loops": state.get(
                "re_engineering_loops",
                0
            ),

            "satisfaction_threshold": state.get(
                "satisfaction_threshold",
                self.satisfaction_threshold
            ),

            "created_at": datetime.now().isoformat()
        }

        return summary

    # =========================================================
    # SAVE RESULT TO POSTGRESQL
    # =========================================================

    def _save_result_to_postgresql(
        self,
        state: DataScienceState,
        result_type: str,
        thread_id: str = "default_session"
    ):

        if self.postgres_connection is None:
            return

        try:

            result_id = str(uuid.uuid4())

            summary = self._build_result_summary(
                state,
                result_type
            )

            serialized_state = pickle.dumps(
                state,
                protocol=pickle.HIGHEST_PROTOCOL
            )

            cursor = self.postgres_connection.cursor()

            cursor.execute(
                """
                INSERT INTO pipeline_results
                (
                    id,
                    thread_id,
                    dataset_name,
                    current_step,
                    result_type,
                    result_json,
                    serialized_state
                )
                VALUES
                (
                    %s, %s, %s, %s, %s, %s, %s
                )
                """,
                (
                    result_id,
                    thread_id,
                    str(
                        state.get(
                            "dataset_name",
                            "unknown_dataset"
                        )
                    ),
                    str(
                        state.get(
                            "current_step",
                            "unknown"
                        )
                    ),
                    result_type,
                    Json(summary),
                    psycopg2.Binary(serialized_state)
                )
            )

            cursor.close()

            print(
                f"PostgreSQL: {result_type} result saved. "
                f"ID = {result_id}"
            )

        except Exception as e:

            print(
                f"WARNING: Could not save result to PostgreSQL: {e}"
            )

    # =========================================================
    # SAVE RESULT TO CHROMADB
    # =========================================================

    def _save_result_to_chromadb(
        self,
        state: DataScienceState,
        result_type: str,
        thread_id: str = "default_session"
    ):

        if self.chroma_collection is None:
            return

        try:

            summary = self._build_result_summary(
                state,
                result_type
            )

            document = json.dumps(
                summary,
                indent=2,
                default=str
            )

            result_id = str(uuid.uuid4())

            metadata = {

                "thread_id": str(thread_id),

                "dataset_name": str(
                    state.get(
                        "dataset_name",
                        "unknown_dataset"
                    )
                ),

                "current_step": str(
                    state.get(
                        "current_step",
                        "unknown"
                    )
                ),

                "result_type": str(result_type),

                "best_model": str(
                    state.get(
                        "best_model_name",
                        "unknown"
                    )
                ),

                "created_at": datetime.now().isoformat()
            }

            self.chroma_collection.add(
                ids=[result_id],
                documents=[document],
                metadatas=[metadata]
            )

            print(
                f"ChromaDB: {result_type} result saved. "
                f"ID = {result_id}"
            )

        except Exception as e:

            print(
                f"WARNING: Could not save result to ChromaDB: {e}"
            )

    # =========================================================
    # SAVE RESULT TO BOTH DATABASES
    # =========================================================

    def _persist_result(
        self,
        state: DataScienceState,
        result_type: str,
        thread_id: str = "default_session"
    ):

        self._save_result_to_postgresql(
            state,
            result_type,
            thread_id
        )

        self._save_result_to_chromadb(
            state,
            result_type,
            thread_id
        )

    # =========================================================
    # SEARCH CHROMADB RESULTS
    # =========================================================

    def search_past_results(
        self,
        query: str,
        n_results: int = 5
    ):

        if self.chroma_collection is None:
            return []

        try:

            return self.chroma_collection.query(
                query_texts=[query],
                n_results=n_results
            )

        except Exception as e:

            print(
                f"WARNING: ChromaDB search failed: {e}"
            )

            return []

    # =========================================================
    # GET RESULTS FROM POSTGRESQL
    # =========================================================

    def get_past_results(
        self,
        thread_id: Optional[str] = None,
        dataset_name: Optional[str] = None,
        limit: int = 20
    ):

        if self.postgres_connection is None:
            return []

        try:

            cursor = self.postgres_connection.cursor()

            query = """
                SELECT
                    id,
                    thread_id,
                    dataset_name,
                    current_step,
                    result_type,
                    result_json,
                    created_at
                FROM pipeline_results
                WHERE 1 = 1
            """

            params = []

            if thread_id is not None:

                query += " AND thread_id = %s"
                params.append(thread_id)

            if dataset_name is not None:

                query += " AND dataset_name = %s"
                params.append(dataset_name)

            query += """
                ORDER BY created_at DESC
                LIMIT %s
            """

            params.append(limit)

            cursor.execute(
                query,
                tuple(params)
            )

            rows = cursor.fetchall()

            cursor.close()

            return rows

        except Exception as e:

            print(
                f"WARNING: PostgreSQL retrieval failed: {e}"
            )

            return []

    # =========================================================
    # LOG EVENT
    # =========================================================

    def _log_event(
        self,
        state: DataScienceState,
        agent: str,
        status: str,
        message: str,
        details: Optional[Dict] = None
    ):

        logs = state.get(
            "agent_logs",
            []
        )

        entry: AgentLogEntry = {

            "timestamp": datetime.now().strftime(
                "%H:%M:%S"
            ),

            "agent": agent,

            "status": status,

            "message": message,

            "details": details or {}
        }

        logs.append(entry)

        state["agent_logs"] = logs

    # =========================================================
    # SAVE CHECKPOINT
    # =========================================================

    def _save_checkpoint(
        self,
        state: DataScienceState,
        checkpoint_name: str
    ):

        checkpoints = state.get(
            "checkpoints",
            {}
        )

        checkpoints[checkpoint_name] = {

            "saved_at": datetime.now().strftime(
                "%Y-%m-%d %H:%M:%S"
            ),

            "current_step": state.get(
                "current_step",
                checkpoint_name
            ),

            "re_engineering_loops": state.get(
                "re_engineering_loops",
                0
            ),

            "best_score": (
                state.get(
                    "best_model_metrics",
                    {}
                ).get("Primary Score")
                or state.get(
                    "best_model_metrics",
                    {}
                ).get("F1-Score")
            )
        }

        state["checkpoints"] = checkpoints

        self._persist_result(
            state,
            f"checkpoint:{checkpoint_name}"
        )

    # =========================================================
    # DATA PREPARATION NODE
    # =========================================================

    def run_data_prep_node(
        self,
        state: DataScienceState,
        force_skip: bool = False,
        imputation_strategy: str = "auto",
        outlier_strategy: str = "cap"
    ) -> DataScienceState:

        raw_df = state["raw_df"]

        target = state.get("target_column")

        if force_skip:

            cleaned_df = raw_df

            state["prepared_df"] = cleaned_df
            state["skip_data_prep"] = True

            state["data_is_clean"] = True
            state["prep_actions_taken"] = []

            self._log_event(
                state,
                "Data Preparation Agent",
                "SKIPPED",
                "Data Preparation Agent manually bypassed."
            )

            state["current_step"] = "feature_engineering"

            return state

        self._log_event(
            state,
            "Data Preparation Agent",
            "RUNNING",
            f"Evaluating quality profile for "
            f"{state.get('dataset_name', 'data')}"
        )

        cleaned_df, prep_res = self.prep_agent.run(
            raw_df,
            target_col=target,
            force_skip=False,
            imputation_strategy=imputation_strategy,
            outlier_strategy=outlier_strategy
        )

        state["prepared_df"] = cleaned_df

        state["data_profile"] = prep_res["profile"]
        state["prep_actions_taken"] = prep_res["actions"]
        state["data_is_clean"] = prep_res["is_clean"]
        state["skip_data_prep"] = prep_res["skipped"]

        status = (
            "SKIPPED"
            if prep_res["skipped"]
            else "COMPLETED"
        )

        msg = (
            "Preprocessing skipped (dataset verified clean)."
            if prep_res["skipped"]
            else f"Cleaned dataset. Actions: {len(prep_res['actions'])}"
        )

        self._log_event(
            state,
            "Data Preparation Agent",
            status,
            msg,
            {
                "actions": prep_res["actions"]
            }
        )

        state["current_step"] = "feature_engineering"

        self._save_checkpoint(
            state,
            "data_prep_checkpoint"
        )

        self._persist_result(
            state,
            "data_preparation"
        )

        return state

    # =========================================================
    # FEATURE ENGINEERING NODE
    # =========================================================

    def run_feature_engineering_node(
        self,
        state: DataScienceState,
        scaling_method: str = "StandardScaler",
        selection_method: str = "combined",
        k_features: int = 12,
        apply_pca: bool = False,
        force_skip: bool = False
    ) -> DataScienceState:

        """
        Execute Feature Engineering only when it is enabled.

        When skipped:
            prepared_df -> Experiment Agent

        The actual FeatureEngineeringAgent.run() is NOT called.
        """

        # ----------------------------------------------------
        # FEATURE ENGINEERING SKIP
        # ----------------------------------------------------

        if (
            force_skip
            or self._feature_engineering_is_skipped(state)
        ):

            input_df = state.get(
                "prepared_df",
                state.get("raw_df")
            )

            if input_df is None:

                raise ValueError(
                    "Cannot skip Feature Engineering: "
                    "prepared_df and raw_df are unavailable."
                )

            state["skip_feature_engineering"] = True
            state["skip_feature_eng"] = True

            # Model-ready copy of the prepared dataset
            # (no feature creation, scaling or selection).
            experiment_df = self._prepare_dataset_for_experiment(
                input_df,
                state.get("target_column")
            )

            state["experiment_input_df"] = experiment_df

            # Remove previous feature engineering output.
            state.pop("engineered_df", None)

            state["selected_features"] = [
                c for c in experiment_df.columns
                if c != state.get("target_column")
            ]
            state["created_features"] = []

            self._log_event(
                state,
                "Feature Engineering Agent",
                "SKIPPED",
                "Feature Engineering Agent bypassed. "
                "Prepared dataset passed directly to Experiment Agent."
            )

            state["current_step"] = "experimentation"

            self._persist_result(
                state,
                "feature_engineering_skipped"
            )

            return state

        # ----------------------------------------------------
        # NORMAL FEATURE ENGINEERING
        # ----------------------------------------------------

        input_df = state.get(
            "prepared_df",
            state.get("raw_df")
        )

        if input_df is None:

            raise ValueError(
                "Feature Engineering requires prepared_df or raw_df."
            )

        target = state.get("target_column")

        prob_type = state.get(
            "problem_type",
            "classification"
        )

        loop_count = state.get(
            "re_engineering_loops",
            0
        )

        # Adaptive retry strategy.
        if loop_count > 0:

            k_features = min(
                k_features + 6 * loop_count,
                max(
                    1,
                    input_df.shape[1] - 1
                )
            )

            apply_pca = True

            scaling_method = (
                "RobustScaler"
                if loop_count == 1
                else "StandardScaler"
            )

            self._log_event(
                state,
                "Feature Engineering Agent",
                "LOOPBACK_ENRICH",
                f"Conditional Loop {loop_count}: "
                f"Adaptively expanding features "
                f"(k={k_features}, PCA={apply_pca}, "
                f"Scaling={scaling_method})."
            )

        else:

            self._log_event(
                state,
                "Feature Engineering Agent",
                "RUNNING",
                f"Creating features and executing "
                f"{selection_method} selection."
            )

        df_feat, feat_res = self.feat_agent.run(
            input_df,
            target_col=target,
            problem_type=prob_type,
            scaling_method=scaling_method,
            selection_method=selection_method,
            k_features=k_features,
            apply_pca_dim_red=apply_pca
        )

        state["engineered_df"] = df_feat

        state["experiment_input_df"] = df_feat

        state["skip_feature_engineering"] = False
        state["skip_feature_eng"] = False

        state["created_features"] = (
            feat_res["created_features"]
        )

        state["selected_features"] = (
            feat_res["selected_features"]
        )

        state["scaling_method_used"] = (
            feat_res["scaling_method"]
        )

        state["encoding_summary"] = (
            feat_res["encoding_summary"]
        )

        state["feature_actions_taken"] = (
            feat_res["actions"]
        )

        self._log_event(
            state,
            "Feature Engineering Agent",
            "COMPLETED",
            f"Retained "
            f"{len(feat_res['selected_features'])} "
            f"key features with "
            f"{scaling_method} scaling.",
            {
                "selected": feat_res["selected_features"],
                "loop": loop_count
            }
        )

        state["current_step"] = "experimentation"

        self._save_checkpoint(
            state,
            f"feature_engineering_checkpoint_loop_{loop_count}"
        )

        self._persist_result(
            state,
            f"feature_engineering_loop_{loop_count}"
        )

        return state

    # =========================================================
    # EXPERIMENT NODE
    # =========================================================

    def run_experiment_node(
        self,
        state: DataScienceState,
        test_size: float = 0.2,
        cv_folds: int = 5,
        selected_models: Optional[list] = None
    ) -> DataScienceState:

        """
        Select the correct dataset based on Feature Engineering status.
        """

        if self._feature_engineering_is_skipped(state):

            # Works whether Data Preparation ran, was skipped, or was
            # never run: falls back to the raw dataset.
            base_df = state.get("prepared_df")

            if base_df is None:

                base_df = state.get("raw_df")

            input_df = (
                None
                if base_df is None
                else self._prepare_dataset_for_experiment(
                    base_df,
                    state.get("target_column")
                )
            )

            state["skip_feature_engineering"] = True
            state["skip_feature_eng"] = True

            if input_df is not None:

                state["experiment_input_df"] = input_df

        else:

            input_df = state.get(
                "experiment_input_df",
                state.get(
                    "engineered_df",
                    state.get(
                        "prepared_df",
                        state.get("raw_df")
                    )
                )
            )

        if input_df is None:

            raise ValueError(
                "Experiment Agent has no dataset to process."
            )

        target = state.get("target_column")
        prob_type = state.get("problem_type")

        loop_count = state.get(
            "re_engineering_loops",
            0
        )

        self._log_event(
            state,
            "Experiment Agent",
            "RUNNING",
            f"Training candidate algorithms under "
            f"{cv_folds}-Fold CV "
            f"(Benchmark Iteration {loop_count + 1})."
        )

        exp_res = self.exp_agent.run(
            input_df,
            target_col=target,
            problem_type=prob_type,
            test_size=test_size,
            cv_folds=cv_folds,
            selected_models=selected_models
        )

        if (
            not exp_res["leaderboard"]
            or exp_res["best_model_name"] is None
        ):

            raise ValueError(
                "Experiment Agent could not train any model on the "
                "supplied dataset. Check the target column and data."
            )

        state["problem_type"] = exp_res["problem_type"]

        state["model_leaderboard"] = exp_res["leaderboard"]

        state["best_model_name"] = exp_res["best_model_name"]

        state["best_model_metrics"] = exp_res["best_model_metrics"]

        state["best_model_pipeline"] = exp_res["best_model_pipeline"]

        state["trained_models_dict"] = exp_res["trained_models_dict"]

        state["confusion_matrix_data"] = exp_res["confusion_matrix_data"]

        state["residuals_data"] = exp_res["residuals_data"]

        state["roc_curve_data"] = exp_res["roc_curve_data"]

        state["recommendation_report"] = exp_res["recommendation_report"]

        state["X_train"] = exp_res["X_train"]
        state["X_test"] = exp_res["X_test"]

        state["y_train"] = exp_res["y_train"]
        state["y_test"] = exp_res["y_test"]

        # ----------------------------------------------------
        # PRIMARY SCORE
        # ----------------------------------------------------

        metrics = exp_res["best_model_metrics"] or {}

        primary_score = (

            metrics.get("Primary Score")

            or metrics.get("F1-Score")

            or metrics.get("R2 Score")

            or metrics.get("Accuracy")

            or 0.0
        )

        try:

            primary_score = float(primary_score)

        except (ValueError, TypeError):

            primary_score = 0.0

        target_threshold = state.get(
            "satisfaction_threshold",
            self.satisfaction_threshold
        )

        max_loops = state.get(
            "max_optimization_loops",
            self.max_optimization_loops
        )

        is_satisfactory = (
            primary_score >= target_threshold
        )

        state["experiment_satisfactory"] = is_satisfactory

        # ----------------------------------------------------
        # OPTIMIZATION HISTORY
        # ----------------------------------------------------

        opt_history = state.get(
            "optimization_history",
            []
        )

        opt_history.append({

            "iteration": loop_count + 1,

            "champion_model": exp_res["best_model_name"],

            "primary_score": round(
                primary_score,
                4
            ),

            "threshold": target_threshold,

            "satisfactory": is_satisfactory
        })

        state["optimization_history"] = opt_history

        # ----------------------------------------------------
        # EXPERIMENT VERDICT
        # ----------------------------------------------------

        if (
            is_satisfactory
            or loop_count >= max_loops
        ):

            verdict_msg = (
                f"Champion Model validated: "
                f"{exp_res['best_model_name']} "
                f"(Score: {primary_score:.4f} "
                f">= Threshold: {target_threshold:.4f})"
            )

            status = "COMPLETED"

        else:

            verdict_msg = (
                f"Model Score ({primary_score:.4f}) "
                f"< Threshold ({target_threshold:.4f}). "
                f"Evaluating conditional routing."
            )

            status = "NEEDS_OPTIMIZATION"

        self._log_event(
            state,
            "Experiment Agent",
            status,
            verdict_msg,
            {
                "best_model": exp_res["best_model_name"],
                "score": primary_score,
                "feature_engineering_skipped":
                    self._feature_engineering_is_skipped(state)
            }
        )

        state["current_step"] = "experiment_evaluated"

        self._save_checkpoint(
            state,
            f"experiment_checkpoint_loop_{loop_count}"
        )

        self._persist_result(
            state,
            f"experiment_loop_{loop_count}"
        )

        return state

    # =========================================================
    # EXPLAINABILITY NODE
    # =========================================================

    def run_explainability_node(
        self,
        state: DataScienceState
    ) -> DataScienceState:

        self._log_event(
            state,
            "Explainability & Reporting Agent",
            "RUNNING",
            "Generating SHAP attributions, PDF report, and Notebook artifact."
        )

        expl_res = self.expl_agent.run(state)

        state["feature_importance_df"] = (
            expl_res["feature_importance_df"]
        )

        state["shap_feature_importance_df"] = (
            expl_res.get(
                "shap_feature_importance_df"
            )
        )

        state["lime_feature_importance_df"] = (
            expl_res.get(
                "lime_feature_importance_df"
            )
        )

        state["exported_pdf_path"] = expl_res["pdf_path"]

        state["exported_notebook_path"] = expl_res["notebook_path"]

        state["exported_html_path"] = expl_res["html_path"]

        state["exported_model_path"] = expl_res["model_path"]

        self._log_event(
            state,
            "Explainability & Reporting Agent",
            "COMPLETED",
            "Compiled PDF Executive Report, HTML Dashboard, and .ipynb Notebook.",
            {
                "pdf": expl_res["pdf_path"]
            }
        )

        state["current_step"] = "finished"

        self._save_checkpoint(
            state,
            "final_pipeline_checkpoint"
        )

        self._persist_result(
            state,
            "final_pipeline_result"
        )

        return state

    # =========================================================
    # LANGGRAPH CONDITIONAL ROUTING
    # =========================================================

    def route_initial_step(
        self,
        state: DataScienceState
    ) -> str:

        """
        Entry routing:
        Data Prep -> Feature Engineering -> Experiment

        If Feature Engineering is skipped:
        Data Prep -> Experiment
        """

        if state.get("skip_data_prep", False):

            if self._feature_engineering_is_skipped(state):

                self._log_event(
                    state,
                    "LangGraph Orchestrator",
                    "ROUTING",
                    "Skipping Data Preparation and Feature Engineering. "
                    "Routing directly to Experiment Agent."
                )

                return "experiment"

            return "feature_engineering"

        return "data_prep"

    def route_after_data_prep(
        self,
        state: DataScienceState
    ) -> str:

        if self._feature_engineering_is_skipped(state):

            self._log_event(
                state,
                "LangGraph Orchestrator",
                "ROUTING",
                "Bypassing Feature Engineering Agent. "
                "Routing directly to Experiment Agent."
            )

            return "experiment"

        return "feature_engineering"

    def route_after_experiment(
        self,
        state: DataScienceState
    ) -> str:

        """
        If Feature Engineering was skipped, never return to it.
        """

        if self._feature_engineering_is_skipped(state):

            self._log_event(
                state,
                "LangGraph Orchestrator",
                "ROUTING",
                "Feature Engineering remains skipped. "
                "Proceeding to Explainability."
            )

            return "explainability"

        is_satisfactory = state.get(
            "experiment_satisfactory",
            True
        )

        re_loops = state.get(
            "re_engineering_loops",
            0
        )

        max_loops = state.get(
            "max_optimization_loops",
            self.max_optimization_loops
        )

        if (
            not is_satisfactory
            and re_loops < max_loops
        ):

            state["re_engineering_loops"] = re_loops + 1

            self._log_event(
                state,
                "LangGraph Orchestrator",
                "CONDITIONAL_EDGE_TRIGGERED",
                f"Conditional Feedback Loop "
                f"{re_loops + 1}/{max_loops}: "
                f"Performance below threshold. "
                f"Returning to Feature Engineering."
            )

            return "feature_engineering"

        self._log_event(
            state,
            "LangGraph Orchestrator",
            "ROUTING",
            "Experiment benchmarks completed. "
            "Proceeding to Explainability."
        )

        return "explainability"

    # =========================================================
    # LANGGRAPH STATEGRAPH ASSEMBLY
    # =========================================================

    def build_graph(
        self,
        checkpointer=None
    ) -> Any:

        if (
            not LANGGRAPH_AVAILABLE
            or StateGraph is None
        ):

            return None

        workflow = StateGraph(DataScienceState)

        # ----------------------------------------------------
        # REGISTER NODES
        # ----------------------------------------------------

        workflow.add_node(
            "data_prep",
            self.run_data_prep_node
        )

        workflow.add_node(
            "feature_engineering",
            self.run_feature_engineering_node
        )

        workflow.add_node(
            "experiment",
            self.run_experiment_node
        )

        workflow.add_node(
            "explainability",
            self.run_explainability_node
        )

        # ----------------------------------------------------
        # CONDITIONAL ENTRY
        # ----------------------------------------------------

        workflow.set_conditional_entry_point(
            self.route_initial_step,
            {
                "data_prep": "data_prep",
                "feature_engineering": "feature_engineering",
                "experiment": "experiment"
            }
        )

        # ----------------------------------------------------
        # DATA PREP ROUTING
        # ----------------------------------------------------

        workflow.add_conditional_edges(
            "data_prep",
            self.route_after_data_prep,
            {
                "feature_engineering": "feature_engineering",
                "experiment": "experiment"
            }
        )

        # ----------------------------------------------------
        # FEATURE ENGINEERING -> EXPERIMENT
        # ----------------------------------------------------

        workflow.add_edge(
            "feature_engineering",
            "experiment"
        )

        # ----------------------------------------------------
        # EXPERIMENT CONDITIONAL FEEDBACK ROUTING
        # ----------------------------------------------------

        workflow.add_conditional_edges(
            "experiment",
            self.route_after_experiment,
            {
                "feature_engineering": "feature_engineering",
                "explainability": "explainability"
            }
        )

        # ----------------------------------------------------
        # FINAL NODE
        # ----------------------------------------------------

        workflow.add_edge(
            "explainability",
            END
        )

        # ----------------------------------------------------
        # COMPILE
        # ----------------------------------------------------

        if checkpointer is not None:

            return workflow.compile(
                checkpointer=checkpointer
            )

        return workflow.compile()

    # =========================================================
    # LANGGRAPH EXECUTION
    # =========================================================

    def invoke_graph(
        self,
        state: DataScienceState,
        thread_id: str = "default_session",
        force_skip_prep: bool = False,
        force_skip_feature_engineering: bool = False
    ) -> DataScienceState:

        """
        Execute the compiled LangGraph.

        Skip preferences are inserted into state before graph execution.
        """

        if force_skip_prep:

            state["skip_data_prep"] = True

        if force_skip_feature_engineering:

            state["skip_feature_engineering"] = True
            state["skip_feature_eng"] = True

        state["satisfaction_threshold"] = state.get(
            "satisfaction_threshold",
            self.satisfaction_threshold
        )

        state["max_optimization_loops"] = state.get(
            "max_optimization_loops",
            self.max_optimization_loops
        )

        if self.compiled_graph is not None:

            config = {
                "configurable": {
                    "thread_id": thread_id
                }
            }

            result = self.compiled_graph.invoke(
                state,
                config=config
            )

            self._persist_result(
                result,
                "langgraph_final_result",
                thread_id
            )

            return result

        return self.run_full_pipeline(
            state,
            force_skip_prep=force_skip_prep,
            force_skip_feature_engineering=force_skip_feature_engineering,
            thread_id=thread_id
        )

    # =========================================================
    # DETERMINISTIC FALLBACK RUNNER
    # =========================================================

    def run_full_pipeline(
        self,
        state: DataScienceState,
        force_skip_prep: bool = False,
        force_skip_fe: bool = False,
        force_skip_feature_engineering: bool = False,
        thread_id: Optional[str] = None,
        on_agent_complete: Optional[Callable] = None,
        **kwargs
    ) -> DataScienceState:

        """
        Deterministic pipeline runner.

        Feature Engineering skip:
            Data Preparation -> Experiment -> Explainability

        Normal execution:
            Data Preparation -> Feature Engineering -> Experiment
            -> optional Feature Engineering retry -> Explainability
        """

        if thread_id is None:
            thread_id = "default_session"

        # ----------------------------------------------------
        # NORMALIZE SKIP FLAGS
        # ----------------------------------------------------

        force_skip_fe = bool(
            force_skip_fe
            or force_skip_feature_engineering
            or kwargs.get(
                "force_skip_feature_engineering",
                False
            )
        )

        if force_skip_fe:

            state["skip_feature_engineering"] = True
            state["skip_feature_eng"] = True

        state["re_engineering_loops"] = state.get(
            "re_engineering_loops",
            0
        )

        state["satisfaction_threshold"] = state.get(
            "satisfaction_threshold",
            self.satisfaction_threshold
        )

        state["max_optimization_loops"] = state.get(
            "max_optimization_loops",
            self.max_optimization_loops
        )

        # ----------------------------------------------------
        # NODE 1: DATA PREPARATION
        # ----------------------------------------------------

        if (
            not force_skip_prep
            and not state.get("skip_data_prep", False)
        ):

            state = self.run_data_prep_node(
                state,
                force_skip=False
            )

            if on_agent_complete:

                on_agent_complete(
                    "Data Preparation Agent",
                    state
                )

        else:

            state["prepared_df"] = state.get(
                "prepared_df",
                state.get("raw_df")
            )

            state["skip_data_prep"] = True

            self._log_event(
                state,
                "Data Preparation Agent",
                "SKIPPED",
                "Data Preparation Agent bypassed."
            )

            self._persist_result(
                state,
                "data_preparation_skipped",
                thread_id
            )

        if state.get("prepared_df") is None:

            raise ValueError(
                "No prepared dataset is available for the pipeline."
            )

        # ----------------------------------------------------
        # FEATURE ENGINEERING / EXPERIMENT LOOP
        # ----------------------------------------------------

        while True:

            if self._feature_engineering_is_skipped(state):

                # Actual Feature Engineering bypass.
                state["skip_feature_engineering"] = True
                state["skip_feature_eng"] = True

                state.pop("engineered_df", None)

                state["experiment_input_df"] = (
                    self._prepare_dataset_for_experiment(
                        state["prepared_df"],
                        state.get("target_column")
                    )
                )

                self._log_event(
                    state,
                    "Feature Engineering Agent",
                    "SKIPPED",
                    "Feature Engineering Agent bypassed. "
                    "Prepared dataset passed directly to Experiment Agent."
                )

                self._persist_result(
                    state,
                    "feature_engineering_skipped",
                    thread_id
                )

            else:

                state = self.run_feature_engineering_node(
                    state
                )

                if on_agent_complete:

                    on_agent_complete(
                        "Feature Engineering Agent",
                        state
                    )

            # ------------------------------------------------
            # NODE 3: EXPERIMENT
            # ------------------------------------------------

            state = self.run_experiment_node(
                state
            )

            if on_agent_complete:

                on_agent_complete(
                    "Experiment Agent",
                    state
                )

            # ------------------------------------------------
            # CONDITIONAL FEEDBACK ROUTING
            # ------------------------------------------------

            next_step = self.route_after_experiment(
                state
            )

            if next_step == "feature_engineering":

                continue

            break

        # ----------------------------------------------------
        # NODE 4: EXPLAINABILITY
        # ----------------------------------------------------

        state = self.run_explainability_node(
            state
        )

        if on_agent_complete:

            on_agent_complete(
                "Explainability & Reporting Agent",
                state
            )

        self._persist_result(
            state,
            "pipeline_final_result",
            thread_id
        )

        return state

    # =========================================================
    # GET CHECKPOINT
    # =========================================================

    def get_checkpoint(
        self,
        thread_id: str = "default_session"
    ) -> Optional[Any]:

        if (
            self.checkpointer is not None
            and hasattr(
                self.checkpointer,
                "get"
            )
        ):

            return self.checkpointer.get(
                {
                    "configurable": {
                        "thread_id": thread_id
                    }
                }
            )

        return None

    # =========================================================
    # CLOSE DATABASE CONNECTIONS
    # =========================================================

    def close(self):

        if self.postgres_connection is not None:

            try:

                self.postgres_connection.close()

                print(
                    "PostgreSQL connection closed."
                )

            except Exception:
                pass

            self.postgres_connection = None