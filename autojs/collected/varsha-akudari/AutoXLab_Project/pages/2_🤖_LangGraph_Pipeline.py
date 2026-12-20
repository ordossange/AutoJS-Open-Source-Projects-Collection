"""
AutoXLab - Page 2: Autonomous Agent Pipeline Orchestrated by LangGraph.
Executes the 4-Agent lifecycle with conditional skip routing and Human-in-the-Loop review gates.
"""

import os
import uuid

import streamlit as st
import pandas as pd
from dotenv import load_dotenv

from components.ui_styles import inject_custom_styles
from core.llm_router import LLMRouter
from core.orchestrator import AutonomousPipelineOrchestrator


load_dotenv()


st.set_page_config(
    page_title="Autonomous Pipeline - AutoXLab",
    page_icon="🤖",
    layout="wide",
    initial_sidebar_state="expanded",
)


inject_custom_styles()


# ============================================================================
# HERO
# ============================================================================

st.markdown(
    """
    <div class="hero-banner">
        <h1>🤖 LangGraph Autonomous Agent Pipeline</h1>
        <p>Orchestrating 4 collaborative agents with state transitions, conditional skipping, retry routing, and Human-in-the-Loop review gates.</p>
    </div>
    """,
    unsafe_allow_html=True,
)


# ============================================================================
# CHECK ACTIVE DATASET
# ============================================================================

if "current_df" not in st.session_state or st.session_state["current_df"].empty:

    sample_path = os.path.join(
        os.path.dirname(__file__),
        "..",
        "data",
        "sample_incident_data.csv"
    )

    if os.path.exists(sample_path):

        st.session_state["current_df"] = pd.read_csv(sample_path)
        st.session_state["dataset_name"] = "sample_incident_data.csv"
        st.session_state["target_column"] = "Severity"

    else:

        st.warning(
            "⚠️ No dataset loaded. Please navigate to Page 1 "
            "(Visual Dashboard) to load or upload data."
        )

        st.stop()


df = st.session_state["current_df"]

dataset_name = st.session_state.get(
    "dataset_name",
    "Dataset"
)

target_col = st.session_state.get("target_column")


# ============================================================================
# SIDEBAR CONFIGURATION
# ============================================================================

with st.sidebar:

    st.markdown("### ⚙️ Orchestration Controls")

    st.markdown("### 🧠 Cognitive Agent Provider")

    llm_choice = st.selectbox(
        "Select LLM Brain:",
        ["OpenAI", "Google Gemini", "Anthropic Claude"],
        index=0,
        key="llm_provider_selector",
    )

    if llm_choice == "OpenAI":

        router_provider = "openai"
        api_key = os.getenv("OPENAI_API_KEY")

    elif llm_choice == "Google Gemini":

        router_provider = "gemini"
        api_key = os.getenv("GEMINI_API_KEY")

    else:

        router_provider = "claude"
        api_key = os.getenv("ANTHROPIC_API_KEY")


    if not api_key:

        st.warning(
            f"⚠️ API key for {llm_choice} is not configured."
        )


    st.markdown("---")

    st.markdown("#### 🚦 Execution Mode")

    exec_mode = st.radio(
        "Pipeline Mode:",
        [
            "Human-in-the-Loop (Approval Gates)",
            "Fully Autonomous End-to-End"
        ],
        index=0,
        key="execution_mode_selector",
    )


    st.markdown("---")

    # ========================================================================
    # DATA PREPARATION SKIP OVERRIDE
    # ========================================================================

    st.markdown("#### ⚡ Data Prep Skip Override")

    force_skip_prep = st.checkbox(
        "Force Skip Data Preparation Agent",
        value=False,
        key="force_skip_prep",
        help=(
            "If the dataset is already verified clean, the pipeline "
            "auto-skips data preparation. Check this to force skip."
        ),
    )


    # ========================================================================
    # FEATURE ENGINEERING SKIP OVERRIDE
    # ========================================================================

    st.markdown("---")

    st.markdown("#### ⚡ Feature Engineering Skip Override")

    force_skip_feature_engineering = st.checkbox(
        "Force Skip Feature Engineering Agent",
        value=False,
        key="force_skip_feature_engineering",
        help=(
            "Check this to force bypass the Feature Engineering Agent "
            "and pass the prepared dataset directly to the Experiment Agent."
        ),
    )


    st.markdown("---")

    st.markdown("#### 🎯 Dataset Configuration")

    all_cols = list(df.columns)

    t_idx = (
        all_cols.index(target_col)
        if target_col in all_cols
        else len(all_cols) - 1
    )

    new_target = st.selectbox(
        "Target Variable:",
        all_cols,
        index=t_idx,
        key="target_column_selector",
    )

    st.session_state["target_column"] = new_target

    target_col = new_target


# ============================================================================
# INITIALIZE PIPELINE STATE
# ============================================================================

def detect_problem_type(dataframe, target):

    unique_count = dataframe[target].nunique()

    if unique_count == 2:
        return "binary_classification"

    elif unique_count <= 8:
        return "multiclass_classification"

    return "regression"


if "pipeline_state" not in st.session_state:

    st.session_state["pipeline_state"] = {

        "dataset_name": dataset_name,

        "raw_df": df,

        "target_column": target_col,

        "problem_type": detect_problem_type(df, target_col),

        "current_step": "idle",

        "human_approved_steps": {},

        "agent_logs": [],
    }


pipe_state = st.session_state["pipeline_state"]

pipe_state["raw_df"] = df

pipe_state["dataset_name"] = dataset_name

pipe_state["target_column"] = target_col

pipe_state["problem_type"] = detect_problem_type(df, target_col)


# ----------------------------------------------------------------------------
# Sync the "Force Skip Feature Engineering" checkbox into the pipeline state,
# so it also applies when agents are executed one by one.
# (Not changed once Feature Engineering has really run or the experiment is done.)
# ----------------------------------------------------------------------------

if (
    "model_leaderboard" not in pipe_state
    and "engineered_df" not in pipe_state
):

    pipe_state["skip_feature_engineering"] = bool(
        force_skip_feature_engineering
    )

    pipe_state["skip_feature_eng"] = bool(
        force_skip_feature_engineering
    )


# ============================================================================
# SETUP ROUTER AND ORCHESTRATOR
# ============================================================================

router = LLMRouter(
    provider=router_provider,
    api_key=api_key
)

orchestrator = AutonomousPipelineOrchestrator(
    llm_router=router
)


# ============================================================================
# INTERNAL LANGGRAPH THREAD ID
# Checkpointing remains enabled in the backend.
# Thread ID is not displayed to users.
# ============================================================================

if "pipeline_thread_id" not in st.session_state:

    st.session_state["pipeline_thread_id"] = (
        f"autoxlab_{uuid.uuid4().hex[:12]}"
    )

thread_id = st.session_state["pipeline_thread_id"]


# ----------------------------------------------------------------------------
# "Force Skip Data Preparation Agent": apply the checkbox when agents are
# executed one by one. The raw dataset is passed on as the prepared dataset.
# (Runs once; ignored when Data Preparation has already run.)
# ----------------------------------------------------------------------------

if (
    force_skip_prep
    and "prepared_df" not in pipe_state
):

    try:

        pipe_state = orchestrator.run_data_prep_node(
            pipe_state,
            force_skip=True,
        )

        pipe_state["data_prep_force_skipped"] = True

        st.session_state["pipeline_state"] = pipe_state

    except Exception as e:

        st.error(f"Skipping Data Preparation failed: {e}")


# ============================================================================
# HELPERS: RUN THE NEXT AGENT AFTER DATA PREPARATION
# ============================================================================

def run_next_after_prep(state):

    """
    Run the agent that follows Data Preparation.

    - Feature Engineering skipped: skip it and run the Experiment Agent directly.
    - Otherwise: run the Feature Engineering Agent.
    """

    if state.get("skip_feature_engineering", False):

        state = orchestrator.run_feature_engineering_node(
            state,
            force_skip=True,
        )

        state = orchestrator.run_experiment_node(
            state,
            cv_folds=st.session_state.get("cv_slider", 5),
        )

    else:

        state = orchestrator.run_feature_engineering_node(
            state,
            scaling_method=st.session_state.get("scale_select", "StandardScaler"),
            selection_method=st.session_state.get("select_method", "combined"),
            k_features=st.session_state.get("k_slider", 10),
        )

    return state


# ============================================================================
# ARCHITECTURE FLOW VISUALIZER
# ============================================================================

st.markdown("### 🗺️ LangGraph Workflow Architecture")

architecture_html = """
<div style="background:#F8FAFC;border:1px solid #E2E8F0;border-radius:10px;padding:16px;margin-bottom:24px;">

<div style="display:flex;justify-content:space-between;align-items:center;text-align:center;flex-wrap:wrap;gap:12px;">

<div style="flex:1;min-width:180px;background:#FFFFFF;border:2px solid #3B82F6;border-radius:8px;padding:12px;">
<div style="font-weight:700;color:#1D4ED8;font-size:0.95rem;">1. Data Prep Agent</div>
<div style="font-size:0.8rem;color:#64748B;">Profiling &amp; Cleaning</div>
<div style="font-size:0.75rem;color:#059669;margin-top:4px;">⚡ Conditional Skip Edge</div>
</div>

<div style="font-size:1.5rem;color:#94A3B8;">➔</div>

<div style="flex:1;min-width:180px;background:#FFFFFF;border:2px solid #8B5CF6;border-radius:8px;padding:12px;">
<div style="font-weight:700;color:#6B21A8;font-size:0.95rem;">2. Feature Eng Agent</div>
<div style="font-size:0.8rem;color:#64748B;">Creation, Scale &amp; Select</div>
<div style="font-size:0.75rem;color:#64748B;margin-top:4px;">Filter &amp; Wrapper</div>
<div style="font-size:0.72rem;color:#059669;margin-top:5px;">⚡ Force Skip Available</div>
</div>

<div style="font-size:1.5rem;color:#94A3B8;">➔</div>

<div style="flex:1;min-width:180px;background:#FFFFFF;border:2px solid #F59E0B;border-radius:8px;padding:12px;">
<div style="font-weight:700;color:#B45309;font-size:0.95rem;">3. Experiment Agent</div>
<div style="font-size:0.8rem;color:#64748B;">Multi-Model CV Benchmark</div>
<div style="font-size:0.75rem;color:#64748B;margin-top:4px;">Class / Regression Suite</div>
<div style="font-size:0.72rem;color:#DC2626;margin-top:5px;">↩ Unsatisfactory → Feature Engineering</div>
</div>

<div style="font-size:1.5rem;color:#94A3B8;">➔</div>

<div style="flex:1;min-width:180px;background:#FFFFFF;border:2px solid #10B981;border-radius:8px;padding:12px;">
<div style="font-weight:700;color:#047857;font-size:0.95rem;">4. Explainability Agent</div>
<div style="font-size:0.8rem;color:#64748B;">SHAP, PDF &amp; Notebook</div>
<div style="font-size:0.75rem;color:#059669;margin-top:4px;">HTML &amp; Model Export</div>
</div>

</div>
</div>
"""

st.markdown(
    architecture_html,
    unsafe_allow_html=True
)


# ============================================================================
# ACTION TRIGGER TOOLBAR
# ============================================================================

col_act1, col_act2, col_act3 = st.columns(
    [1.5, 1.5, 3]
)


with col_act1:

    if st.button(
        "▶️ Run Entire Pipeline",
        width="stretch",
        type="primary"
    ):

        with st.spinner(
            "Executing Autonomous LangGraph Agent Network..."
        ):

            try:

                pipe_state = orchestrator.run_full_pipeline(
                    pipe_state,
                    force_skip_prep=force_skip_prep,
                    force_skip_feature_engineering=force_skip_feature_engineering,
                    thread_id=thread_id,
                )

                st.session_state["pipeline_state"] = pipe_state

                st.success(
                    "✅ Complete LangGraph Pipeline Executed Successfully!"
                )

                st.rerun()

            except Exception as e:

                st.error(
                    f"❌ Pipeline execution failed: {str(e)}"
                )


with col_act2:

    if st.button(
        "🔄 Reset Agent State",
        width="stretch"
    ):

        st.session_state["pipeline_state"] = {

            "dataset_name": dataset_name,

            "raw_df": df,

            "target_column": target_col,

            "problem_type": detect_problem_type(df, target_col),

            "current_step": "idle",

            "human_approved_steps": {},

            "agent_logs": [],
        }

        st.session_state["pipeline_thread_id"] = (
            f"autoxlab_{uuid.uuid4().hex[:12]}"
        )

        st.rerun()


with col_act3:

    st.caption(
        "🔁 Experiment Agent uses conditional routing: unsatisfactory "
        "results return to Feature Engineering; satisfactory results "
        "proceed to Explainability."
    )


# ============================================================================
# AGENT STAGES
# ============================================================================

st.markdown(
    "<hr style='margin:20px 0;'>",
    unsafe_allow_html=True
)


# ============================================================================
# AGENT 1: DATA PREPARATION
# ============================================================================

with st.container():

    prep_done = "prepared_df" in pipe_state

    if prep_done and pipe_state.get("data_prep_force_skipped", False):
        status_badge = '<span class="badge badge-green">SKIPPED</span>'
    elif prep_done:
        status_badge = '<span class="badge badge-green">COMPLETED</span>'
    else:
        status_badge = '<span class="badge badge-blue">READY</span>'

    st.markdown(
        f"""
        <div class="agent-card prep">
            <div style="display:flex;justify-content:space-between;align-items:center;">
                <h3 style="margin:0;color:#1D4ED8;">1. 🧹 Data Preparation Agent</h3>
                {status_badge}
            </div>
            <p style="margin:6px 0 0 0;color:#64748B;font-size:0.9rem;">
                Responsible for Dataset Profiling, Missing Imputation, Outlier IQR Bounds, and Cleanliness Quality Audit.
            </p>
        </div>
        """,
        unsafe_allow_html=True,
    )

    if not prep_done:

        c_p1, c_p2 = st.columns([1, 4])

        with c_p1:

            if st.button(
                "⚡ Execute Agent 1",
                key="btn_prep"
            ):

                with st.spinner(
                    "Data Preparation Agent auditing and cleaning data..."
                ):

                    try:

                        pipe_state = orchestrator.run_data_prep_node(
                            pipe_state,
                            force_skip=force_skip_prep,
                        )

                        st.session_state["pipeline_state"] = pipe_state

                        st.rerun()

                    except Exception as e:

                        st.error(f"Data Preparation failed: {e}")

        with c_p2:

            st.caption(
                "Agent will inspect missing values and duplicates. "
                "If already clean, it automatically passes through."
            )

    else:

        actions = pipe_state.get(
            "prep_actions_taken",
            []
        )

        skipped = pipe_state.get(
            "skip_data_prep",
            False
        )

        if skipped and pipe_state.get("data_prep_force_skipped", False):

            st.info(
                "⚡ **Data Preparation Agent Skipped**: "
                "Force Skip Data Preparation is enabled. "
                "The raw dataset is passed directly to the next agent."
            )

        elif skipped:

            st.info(
                "⚡ **Conditional Edge Triggered**: Data Preparation "
                "was skipped because the dataset met all cleanliness "
                "verification thresholds (0 missing cells, 0 duplicates)."
            )

        else:

            st.success(
                f"🧹 Cleaned dataset successfully! "
                f"Rows: {len(pipe_state['prepared_df'])}, "
                f"Features: {pipe_state['prepared_df'].shape[1]}"
            )

            with st.expander(
                "View Data Preparation Action Details"
            ):

                for act in actions:

                    st.markdown(f"- {act}")


# ============================================================================
# AGENT 2: FEATURE ENGINEERING & SELECTION
# ============================================================================

st.markdown("<br>", unsafe_allow_html=True)

with st.container():

    # UPDATED: skipped feature engineering is considered completed
    feat_done = (
        "engineered_df" in pipe_state
        or pipe_state.get("skip_feature_engineering", False)
    )

    awaiting_fe_retry = pipe_state.get("awaiting_fe_retry", False)
    retry_count = pipe_state.get("feature_engineering_attempts", 0)
    max_retries = getattr(orchestrator, "max_feature_retries", 3)

    if pipe_state.get("skip_feature_engineering", False):
        status_badge = '<span class="badge badge-green">SKIPPED</span>'
    elif awaiting_fe_retry:
        status_badge = f'<span class="badge badge-amber">RE-ENGINEERING (LOOP {retry_count + 1}/{max_retries})</span>'
    elif feat_done:
        status_badge = '<span class="badge badge-green">COMPLETED</span>'
    else:
        status_badge = '<span class="badge badge-purple">PENDING</span>'

    st.markdown(
        f"""
        <div class="agent-card feat">
            <div style="display:flex;justify-content:space-between;align-items:center;">
                <h3 style="margin:0;color:#6B21A8;">2. ⚙️ Feature Engineering & Selection Agent</h3>
                {status_badge}
            </div>
            <p style="margin:6px 0 0 0;color:#64748B;font-size:0.9rem;">
                Synthesizes polynomial & temporal interactions, handles categorical encoding, applies scaling, and performs multi-method selection (Filter, Wrapper, Embedded).
            </p>
        </div>
        """,
        unsafe_allow_html=True,
    )


    # ========================================================================
    # CONDITIONAL RETRY: SHOW "excute again " ONLY AFTER UNSATISFACTORY EXPERIMENT
    # ========================================================================

    if awaiting_fe_retry and retry_count < max_retries:

        st.info(
            f"🔁 **Iterative Optimization Loop {retry_count + 1}/{max_retries} Active**: "
            "The Experiment Agent benchmark score was below threshold. "
            "Configure new feature engineering parameters below and click **excute again ** to re-optimize."
        )

        c_rf1, c_rf2, c_rf3 = st.columns([1.5, 1.5, 2])

        with c_rf1:
            scale_opt_retry = st.selectbox(
                "Scaling Method:",
                [
                    "StandardScaler",
                    "MinMaxScaler",
                    "RobustScaler"
                ],
                index=0,
                key=f"scale_select_retry_{retry_count}",
            )

        with c_rf2:
            select_opt_retry = st.selectbox(
                "Feature Selection:",
                [
                    "combined",
                    "filter",
                    "wrapper"
                ],
                index=0,
                key=f"select_method_retry_{retry_count}",
            )

        with c_rf3:
            k_feats_retry = st.slider(
                "Top Features to Retain:",
                min_value=3,
                max_value=25,
                value=10,
                key=f"k_slider_retry_{retry_count}",
            )

        if st.button("excute again ", key=f"btn_feat_again_{retry_count}"):

            with st.spinner(
                f"Re-executing Feature Engineering (Loop {retry_count + 1}/{max_retries}) with selected methods..."
            ):

                try:

                    # 1. Re-run Feature Engineering with user selected methods
                    pipe_state = orchestrator.run_feature_engineering_node(
                        pipe_state,
                        scaling_method=scale_opt_retry,
                        selection_method=select_opt_retry,
                        k_features=k_feats_retry,
                    )

                    # 2. Increment retry counter
                    new_retry = retry_count + 1
                    pipe_state["feature_engineering_attempts"] = new_retry
                    pipe_state["re_engineering_loops"] = new_retry

                    # 3. Transition to Experiment Agent for its retry execution
                    pipe_state["awaiting_fe_retry"] = False
                    pipe_state["awaiting_exp_retry"] = True
                    pipe_state["current_step"] = "experimentation"

                    st.session_state["pipeline_state"] = pipe_state
                    st.rerun()

                except Exception as e:

                    st.error(f"Feature Engineering re-execution failed: {e}")


    # ========================================================================
    # FEATURE ENGINEERING SKIPPED
    # ========================================================================

    elif pipe_state.get("skip_feature_engineering", False):

        st.info(
            "⚡ **Feature Engineering Agent Skipped**: "
            "Force Skip Feature Engineering is enabled. "
            "The prepared dataset is being passed directly to the Experiment Agent."
        )

        st.caption(
            "The Experiment Agent will use the dataset supplied by the "
            "orchestrator's skip-routing logic. Click Execute Agent 3 to run it."
        )


    # ========================================================================
    # NORMAL FIRST-TIME FEATURE ENGINEERING EXECUTION
    # ========================================================================

    elif not feat_done:

        c_f1, c_f2, c_f3 = st.columns(
            [1.5, 1.5, 2]
        )

        with c_f1:

            scale_opt = st.selectbox(
                "Scaling Method:",
                [
                    "StandardScaler",
                    "MinMaxScaler",
                    "RobustScaler"
                ],
                index=0,
                key="scale_select",
            )

        with c_f2:

            select_opt = st.selectbox(
                "Feature Selection:",
                [
                    "combined",
                    "filter",
                    "wrapper"
                ],
                index=0,
                key="select_method",
            )

        with c_f3:

            k_feats = st.slider(
                "Top Features to Retain:",
                min_value=3,
                max_value=25,
                value=10,
                key="k_slider",
            )

        # PCA preference control (UI only; backend execution is unchanged).
        enable_pca = st.toggle(
            "Enable PCA Dimensionality Reduction",
            value=False,
            key="enable_pca",
            help="Choose whether PCA should be preferred for dimensionality reduction.",
        )

        if enable_pca:
            st.info(
                "PCA selected. This UI-only preference is recorded in the page state; "
                "PCA is not applied by the current Feature Engineering backend."
            )
        else:
            st.caption("PCA is disabled. The existing feature engineering flow remains unchanged.")

        if st.button(
            "⚡ Execute Agent 2",
            key="btn_feat"
        ):

            with st.spinner(
                "Feature Engineering Agent transforming and selecting features..."
            ):

                try:

                    pipe_state = orchestrator.run_feature_engineering_node(
                        pipe_state,
                        scaling_method=scale_opt,
                        selection_method=select_opt,
                        k_features=k_feats,
                    )

                    st.session_state["pipeline_state"] = pipe_state

                    st.rerun()

                except Exception as e:

                    st.error(f"Feature Engineering failed: {e}")


    # ========================================================================
    # FEATURE ENGINEERING COMPLETED (Normal Display without 'excute again ')
    # ========================================================================

    else:

        created = pipe_state.get(
            "created_features",
            []
        )

        selected = pipe_state.get(
            "selected_features",
            []
        )

        selected_preview = ", ".join(selected[:6])

        if len(selected) > 6:
            selected_preview += "..."

        st.success(
            f"⚙️ Feature Engineering Complete! "
            f"Retained {len(selected)} optimal features: "
            f"{selected_preview}"
        )

        with st.expander(
            "View Feature Engineering Details"
        ):

            st.markdown(
                f"**Synthesized Features**: {len(created)}"
            )

            st.markdown(
                f"**Scaling Method Applied**: "
                f"`{pipe_state.get('scaling_method_used')}`"
            )

            st.markdown(
                f"**Final Selected Features**: "
                f"`{', '.join(selected)}`"
            )


# ============================================================================
# AGENT 3: EXPERIMENT
# ============================================================================

st.markdown("<br>", unsafe_allow_html=True)

with st.container():

    exp_done = "model_leaderboard" in pipe_state
    awaiting_exp_retry = pipe_state.get("awaiting_exp_retry", False)
    retry_count = pipe_state.get("feature_engineering_attempts", 0)
    max_retries = getattr(orchestrator, "max_feature_retries", 3)

    if awaiting_exp_retry:
        status_badge = f'<span class="badge badge-amber">RE-TRAINING (LOOP {retry_count}/{max_retries})</span>'
    elif exp_done:
        status_badge = '<span class="badge badge-green">COMPLETED</span>'
    else:
        status_badge = '<span class="badge badge-amber">PENDING</span>'

    st.markdown(
        f"""
        <div class="agent-card exp">
            <div style="display:flex;justify-content:space-between;align-items:center;">
                <h3 style="margin:0;color:#B45309;">3. 🔬 Experiment Agent</h3>
                {status_badge}
            </div>
            <p style="margin:6px 0 0 0;color:#64748B;font-size:0.9rem;">
                Auto-detects problem type (Classification vs Regression), trains full model suites under Stratified K-Fold CV, and judges the champion model.
            </p>
        </div>
        """,
        unsafe_allow_html=True,
    )


    # ========================================================================
    # SECOND / THIRD TIME LOOP: EXPERIMENT AGENT "excute again " BUTTON
    # ========================================================================

    if awaiting_exp_retry:

        st.info(
            f"🔁 **Feature Engineering Re-Executed (Loop {retry_count}/{max_retries})**: "
            "New feature subspace generated. Re-benchmark algorithms by clicking **excute again ** below."
        )

        c_e1, c_e2 = st.columns([1.5, 3])

        with c_e1:

            cv_folds_retry = st.slider(
                "Cross-Validation Folds:",
                min_value=2,
                max_value=10,
                value=st.session_state.get("cv_slider", 5),
                key=f"cv_slider_retry_{retry_count}",
            )

        with c_e2:

            st.caption(
                "Re-benchmarks candidate algorithms across CV folds on newly engineered features."
            )

        if st.button("excute again ", key=f"btn_exp_again_{retry_count}"):

            with st.spinner(
                f"Experiment Agent re-benchmarking algorithms (Loop {retry_count}/{max_retries})..."
            ):

                try:

                    pipe_state = orchestrator.run_experiment_node(
                        pipe_state,
                        cv_folds=cv_folds_retry,
                    )

                    pipe_state["awaiting_exp_retry"] = False

                    st.session_state["pipeline_state"] = pipe_state

                    st.rerun()

                except Exception as e:

                    st.error(f"Experiment Agent failed: {e}")


    # ========================================================================
    # FIRST TIME EXECUTION OF EXPERIMENT AGENT
    # ========================================================================

    elif not exp_done:

        c_e1, c_e2 = st.columns(
            [1.5, 3]
        )

        with c_e1:

            cv_folds = st.slider(
                "Cross-Validation Folds:",
                min_value=2,
                max_value=10,
                value=5,
                key="cv_slider",
            )

        with c_e2:

            st.caption(
                "Trains Random Forest, Gradient Boosting, Extra Trees, "
                "Logistic/Ridge/Lasso, SVC/SVR, KNN, and Decision Trees."
            )

        if st.button(
            "⚡ Execute Agent 3",
            key="btn_exp"
        ):

            with st.spinner(
                "Experiment Agent benchmarking algorithms across CV folds..."
            ):

                try:

                    # If Feature Engineering is force-skipped, run its skip
                    # routing first (previously done by "Approve & Proceed").
                    if (
                        pipe_state.get("skip_feature_engineering", False)
                        and "engineered_df" not in pipe_state
                    ):

                        pipe_state = orchestrator.run_feature_engineering_node(
                            pipe_state,
                            force_skip=True,
                        )

                    pipe_state = orchestrator.run_experiment_node(
                        pipe_state,
                        cv_folds=cv_folds,
                    )

                    st.session_state["pipeline_state"] = pipe_state

                    st.rerun()

                except Exception as e:

                    st.error(f"Experiment Agent failed: {e}")


    # ========================================================================
    # EXPERIMENT AGENT COMPLETED: SHOW SCORES & "Go to Feature Engineering"
    # ========================================================================

    else:

        best_name = pipe_state.get(
            "best_model_name",
            "N/A"
        )

        best_metrics = pipe_state.get(
            "best_model_metrics",
            {}
        )

        primary_score = best_metrics.get(
            "Primary Score"
        )

        st.success(
            f"🏆 Champion Model Identified: **{best_name}** | "
            f"Primary Score: **{primary_score}**"
        )

        leaderboard_df = pd.DataFrame(
            pipe_state.get(
                "model_leaderboard",
                []
            )
        )

        st.dataframe(
            leaderboard_df,
            width="stretch"
        )

        # ====================================================================
        # CONDITIONAL EXPERIMENT ROUTING & "Go to Feature Engineering"
        # ====================================================================

        threshold = getattr(
            orchestrator,
            "satisfaction_threshold",
            0.80
        )

        score_numeric = None

        try:

            score_numeric = float(primary_score)

        except (TypeError, ValueError):

            pass

        if score_numeric is not None:

            if score_numeric >= threshold:

                st.success(
                    f"✅ **Experiment Result Satisfactory** — "
                    f"Primary Score `{score_numeric:.4f}` ≥ "
                    f"threshold `{threshold:.2f}`. "
                    f"Click **Execute Agent 4** below to go to Explainability."
                )

            elif pipe_state.get("skip_feature_engineering", False):

                # Feature Engineering is skipped, so there is no re-engineering loop.
                st.warning(
                    f"⚠️ **Experiment Result Below Threshold** — "
                    f"Primary Score `{score_numeric:.4f}` < "
                    f"threshold `{threshold:.2f}`. "
                    f"Feature Engineering is skipped, so there is no retry loop. "
                    f"Click **Execute Agent 4** to continue to Explainability."
                )

            elif retry_count < max_retries:

                st.warning(
                    f"🔁 **Experiment Result Unsatisfactory** — "
                    f"Primary Score `{score_numeric:.4f}` < "
                    f"threshold `{threshold:.2f}`. "
                    f"You can loop back to Feature Engineering for retry {retry_count + 1}/{max_retries}, "
                    f"or if you are satisfied, click **Execute Agent 4** to continue to Explainability."
                )

                # Show "Go to Feature Engineering" button when score is unsatisfactory
                if st.button("👉 Go to Feature Engineering", key=f"btn_goto_fe_{retry_count}"):

                    pipe_state["awaiting_fe_retry"] = True
                    pipe_state["awaiting_exp_retry"] = False
                    pipe_state["current_step"] = "feature_engineering"

                    st.session_state["pipeline_state"] = pipe_state

                    st.rerun()

            else:

                st.warning(
                    f"⚠️ **Maximum Optimization Loops Reached ({max_retries}/{max_retries})** — "
                    f"Primary Score `{score_numeric:.4f}` remains below "
                    f"threshold `{threshold:.2f}`. "
                    f"Please proceed with the best model by clicking **Execute Agent 4**."
                )


# ============================================================================
# AGENT 4: EXPLAINABILITY & REPORTING
# ============================================================================

st.markdown("<br>", unsafe_allow_html=True)

with st.container():

    expl_done = "exported_pdf_path" in pipe_state

    status_badge = (
        '<span class="badge badge-green">COMPLETED</span>'
        if expl_done
        else '<span class="badge badge-green">PENDING</span>'
    )

    st.markdown(
        f"""
        <div class="agent-card expl">
            <div style="display:flex;justify-content:space-between;align-items:center;">
                <h3 style="margin:0;color:#047857;">4. 🔍 Explainability & Reporting Agent</h3>
                {status_badge}
            </div>
            <p style="margin:6px 0 0 0;color:#64748B;font-size:0.9rem;">
                Calculates SHAP feature importances, compiles publication-ready PDF reports, interactive HTML dashboards, and executable Jupyter Notebooks (.ipynb).
            </p>
        </div>
        """,
        unsafe_allow_html=True,
    )

    if not expl_done:

        if st.button(
            "⚡ Execute Agent 4",
            key="btn_expl"
        ):

            with st.spinner(
                "Explainability Agent generating SHAP attributions, "
                "PDF report, and Notebook artifact..."
            ):

                try:

                    pipe_state["awaiting_fe_retry"] = False
                    pipe_state["awaiting_exp_retry"] = False

                    pipe_state = orchestrator.run_explainability_node(
                        pipe_state
                    )

                    st.session_state["pipeline_state"] = pipe_state

                    st.rerun()

                except Exception as e:

                    st.error(f"Explainability Agent failed: {e}")

    else:

        st.success(
            "🎉 All Explainability & Reporting Artifacts Compiled Successfully!"
        )

        c_d1, c_d2 = st.columns([2, 1])

        with c_d1:

            st.markdown(
                f"**PDF Report**: "
                f"`{os.path.basename(pipe_state.get('exported_pdf_path', ''))}`"
            )

            st.markdown(
                f"**Jupyter Notebook**: "
                f"`{os.path.basename(pipe_state.get('exported_notebook_path', ''))}`"
            )

            st.markdown(
                f"**Interactive Dashboard**: "
                f"`{os.path.basename(pipe_state.get('exported_html_path', ''))}`"
            )

        with c_d2:

            if st.button(
                "🚀 View Explainability & Export Center →",
                width="stretch",
            ):

                st.switch_page(
                    "pages/4_🧠_Explainability_Export.py"
                )


# ============================================================================
# REAL-TIME AGENT TELEMETRY
# ============================================================================

st.markdown("<br>", unsafe_allow_html=True)

with st.expander(
    "📜 Live LangGraph Agent Telemetry Logs",
    expanded=False
):

    logs = pipe_state.get(
        "agent_logs",
        []
    )

    if logs:

        log_df = pd.DataFrame(logs)

        st.dataframe(
            log_df,
            width="stretch"
        )

    else:

        st.caption(
            "No pipeline logs recorded yet."
        )


# ============================================================================
# CURRENT PIPELINE STATUS
# ============================================================================

st.markdown("<br>", unsafe_allow_html=True)

with st.expander(
    "📊 Current Pipeline State",
    expanded=False
):

    status_cols = st.columns(4)

    with status_cols[0]:

        st.metric(
            "Data Preparation",
            "Completed" if "prepared_df" in pipe_state else "Pending",
        )

    with status_cols[1]:

        # UPDATED: show Skipped when Feature Engineering was bypassed
        if pipe_state.get("skip_feature_engineering", False):
            feature_status = "Skipped"
        elif "engineered_df" in pipe_state:
            feature_status = "Completed"
        else:
            feature_status = "Pending"

        st.metric(
            "Feature Engineering",
            feature_status,
        )

    with status_cols[2]:

        st.metric(
            "Experimentation",
            "Completed" if "model_leaderboard" in pipe_state else "Pending",
        )

    with status_cols[3]:

        st.metric(
            "Explainability",
            "Completed" if "exported_pdf_path" in pipe_state else "Pending",
        )

    st.markdown("---")

    st.write({

        "Current Step": pipe_state.get(
            "current_step",
            "unknown"
        ),

        "Feature Engineering Attempts": pipe_state.get(
            "feature_engineering_attempts",
            0
        ),

        "Feature Engineering Skipped": pipe_state.get(
            "skip_feature_engineering",
            False
        ),

        "Dataset": dataset_name,

        "Target": target_col,

        "Execution Mode": exec_mode,

    })
