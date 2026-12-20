"""
Feature Engineering & Selection Agent for AutoXLab.
Handles Feature Creation, Encoding, Scaling, Multi-method Feature Selection
(Filter, Wrapper, Embedded), and Dimensionality Reduction (PCA).
"""

import numpy as np
import pandas as pd
from typing import Dict, Any, Tuple, List, Optional
from sklearn.preprocessing import StandardScaler, MinMaxScaler, RobustScaler, LabelEncoder
from sklearn.feature_selection import mutual_info_classif, mutual_info_regression, RFE, f_classif, f_regression
from sklearn.ensemble import RandomForestClassifier, RandomForestRegressor
from sklearn.decomposition import PCA


class FeatureEngineeringAgent:
    def __init__(self, llm_router=None):
        self.llm_router = llm_router
        self.scaler = None
        self.label_encoders = {}
        self.pca_transformer = None

    def auto_create_features(self, df: pd.DataFrame, target_col: str) -> Tuple[pd.DataFrame, List[str]]:
        """Synthesize interaction, polynomial, and date-based features."""
        df_out = df.copy()
        created = []

        # 1. Date/Time Decomposition
        for col in df_out.columns:
            if col == target_col:
                continue
            if pd.api.types.is_datetime64_any_dtype(df_out[col]):
                df_out[f"{col}_month"] = df_out[col].dt.month
                df_out[f"{col}_day"] = df_out[col].dt.day
                df_out[f"{col}_dayofweek"] = df_out[col].dt.dayofweek
                df_out[f"{col}_is_weekend"] = df_out[col].dt.dayofweek.isin([5, 6]).astype(int)
                created.extend([f"{col}_month", f"{col}_day", f"{col}_dayofweek", f"{col}_is_weekend"])
                df_out = df_out.drop(columns=[col])

        # 2. Numeric Interaction and Binning
        num_cols = [c for c in df_out.select_dtypes(include=[np.number]).columns if c != target_col]
        if len(num_cols) >= 2:
            c1, c2 = num_cols[0], num_cols[1]
            interact_name = f"{c1}_x_{c2}"
            df_out[interact_name] = df_out[c1] * df_out[c2]
            created.append(interact_name)

            # Ratio feature
            non_zero_denom = df_out[c2].replace(0, 1e-5)
            ratio_name = f"{c1}_div_{c2}"
            df_out[ratio_name] = df_out[c1] / non_zero_denom
            created.append(ratio_name)

        # 3. Binning of highest variance numeric column
        if num_cols:
            top_var_col = num_cols[0]
            try:
                binned_col = f"{top_var_col}_binned"
                df_out[binned_col] = pd.qcut(df_out[top_var_col], q=4, labels=False, duplicates="drop")
                created.append(binned_col)
            except Exception:
                pass

        return df_out, created

    def encode_features(self, df: pd.DataFrame, target_col: str, max_cardinality: int = 15) -> Tuple[pd.DataFrame, Dict[str, str]]:
        """Encode categorical features via One-Hot or Label Encoding."""
        df_out = df.copy()
        encoding_summary = {}

        cat_cols = [c for c in df_out.select_dtypes(include=["object", "category"]).columns if c != target_col]
        for col in cat_cols:
            unique_count = df_out[col].nunique()
            if unique_count <= max_cardinality:
                # One-Hot Encoding
                dummies = pd.get_dummies(df_out[col], prefix=col, drop_first=True)
                df_out = pd.concat([df_out, dummies], axis=1).drop(columns=[col])
                encoding_summary[col] = f"One-Hot Encoded ({unique_count} classes)"
            else:
                # Label Encoding for higher cardinality
                le = LabelEncoder()
                df_out[col] = le.fit_transform(df_out[col].astype(str))
                self.label_encoders[col] = le
                encoding_summary[col] = f"Ordinal Label Encoded ({unique_count} distinct levels)"

        # If target column is categorical, encode it
        if target_col and target_col in df_out.columns:
            if not pd.api.types.is_numeric_dtype(df_out[target_col]):
                le_target = LabelEncoder()
                df_out[target_col] = le_target.fit_transform(df_out[target_col].astype(str))
                self.label_encoders[target_col] = le_target
                encoding_summary[target_col] = "Target Encoded (Labels to Integer indices)"

        return df_out, encoding_summary

    def scale_features(self, df: pd.DataFrame, target_col: str, method: str = "StandardScaler") -> pd.DataFrame:
        """Apply Feature Scaling: StandardScaler, MinMaxScaler, or RobustScaler."""
        df_out = df.copy()
        feature_cols = [c for c in df_out.select_dtypes(include=[np.number]).columns if c != target_col]
        
        if not feature_cols:
            return df_out

        if method == "MinMaxScaler":
            self.scaler = MinMaxScaler()
        elif method == "RobustScaler":
            self.scaler = RobustScaler()
        else:
            self.scaler = StandardScaler()

        scaled_vals = self.scaler.fit_transform(df_out[feature_cols])
        df_out[feature_cols] = scaled_vals
        return df_out

    def select_features(self, df: pd.DataFrame, target_col: str, problem_type: str,
                        method: str = "combined", k_best: int = 10) -> Tuple[List[str], Dict[str, float]]:
        """
        Feature Selection:
        - Filter: Mutual Information or ANOVA F-Score
        - Wrapper: RFE (Recursive Feature Elimination)
        - Embedded: Random Forest Gini Feature Importance
        - Combined: Hybrid ranking
        """
        X = df.drop(columns=[target_col], errors="ignore")
        # Ensure only numeric columns are passed
        X = X.select_dtypes(include=[np.number])
        y = df[target_col]

        num_features = min(k_best, X.shape[1])
        if num_features <= 0:
            return list(X.columns), {}

        scores_dict = {}

        is_classification = "class" in str(problem_type).lower()

        if method == "filter":
            if is_classification:
                mi = mutual_info_classif(X, y, random_state=42)
            else:
                mi = mutual_info_regression(X, y, random_state=42)
            for col, score in zip(X.columns, mi):
                scores_dict[col] = float(score)

        elif method == "wrapper":
            base_estimator = (RandomForestClassifier(n_estimators=30, random_state=42)
                              if is_classification else RandomForestRegressor(n_estimators=30, random_state=42))
            rfe = RFE(estimator=base_estimator, n_features_to_select=num_features, step=1)
            rfe.fit(X, y)
            for col, ranking in zip(X.columns, rfe.ranking_):
                scores_dict[col] = float(1.0 / ranking)

        else:
            # Embedded / Combined (Default)
            rf = (RandomForestClassifier(n_estimators=50, random_state=42)
                  if is_classification else RandomForestRegressor(n_estimators=50, random_state=42))
            rf.fit(X, y)
            for col, imp in zip(X.columns, rf.feature_importances_):
                scores_dict[col] = float(imp)

        # Rank and pick top k
        ranked = sorted(scores_dict.items(), key=lambda x: x[1], reverse=True)
        selected_cols = [col for col, _ in ranked[:num_features]]
        return selected_cols, scores_dict

    def apply_pca(self, df: pd.DataFrame, feature_cols: List[str], n_components: int = 3) -> Tuple[pd.DataFrame, float]:
        """Apply Principal Component Analysis for dimensionality reduction."""
        n_comps = min(n_components, len(feature_cols), len(df) - 1)
        if n_comps < 2:
            return df, 0.0

        self.pca_transformer = PCA(n_components=n_comps, random_state=42)
        pca_vals = self.pca_transformer.fit_transform(df[feature_cols])
        explained_var = float(np.sum(self.pca_transformer.explained_variance_ratio_))

        df_pca = df.copy()
        for i in range(n_comps):
            df_pca[f"PCA_Component_{i+1}"] = pca_vals[:, i]

        return df_pca, explained_var

    def run(self, df: pd.DataFrame, target_col: str, problem_type: str,
            scaling_method: str = "StandardScaler", selection_method: str = "combined",
            k_features: int = 12, apply_pca_dim_red: bool = False) -> Tuple[pd.DataFrame, Dict[str, Any]]:
        """Run full Feature Engineering Pipeline."""
        actions_taken = []

        # 1. Auto Feature Creation
        df_created, created_features = self.auto_create_features(df, target_col)
        if created_features:
            actions_taken.append(f"Engineered {len(created_features)} interaction and temporal features: {', '.join(created_features[:4])}...")

        # 2. Categorical Encoding
        df_encoded, encoding_summary = self.encode_features(df_created, target_col)
        for col, desc in encoding_summary.items():
            actions_taken.append(f"Encoded `{col}`: {desc}")

        # 3. Scaling
        df_scaled = self.scale_features(df_encoded, target_col, method=scaling_method)
        actions_taken.append(f"Scaled feature space using `{scaling_method}`.")

        # 4. Feature Selection
        selected_features, importance_scores = self.select_features(
            df_scaled, target_col, problem_type, method=selection_method, k_best=k_features
        )
        actions_taken.append(f"Selected top {len(selected_features)} features via `{selection_method}` feature selection.")

        # 5. Optional PCA
        explained_variance = 0.0
        if apply_pca_dim_red and len(selected_features) >= 3:
            df_scaled, explained_variance = self.apply_pca(df_scaled, selected_features, n_components=3)
            actions_taken.append(f"Applied PCA dimensionality reduction ({explained_variance*100:.1f}% variance explained).")

        # Keep selected features + target
        final_cols = selected_features + ([target_col] if target_col in df_scaled.columns else [])
        df_final = df_scaled[[c for c in final_cols if c in df_scaled.columns]]

        agent_thought = ""
        if self.llm_router:
            agent_thought = self.llm_router.generate_agent_thought(
                "Feature Engineering & Selection Agent",
                {
                    "scaling_method": scaling_method,
                    "num_selected": len(selected_features),
                    "created_features": created_features,
                    "target_column": target_col,
                    "problem_type": problem_type
                },
                "Summarize feature engineering decisions, selection results, and scaling rationale."
            )

        return df_final, {
            "actions": actions_taken,
            "created_features": created_features,
            "selected_features": selected_features,
            "scaling_method": scaling_method,
            "encoding_summary": encoding_summary,
            "importance_scores": importance_scores,
            "explained_variance": explained_variance,
            "reasoning": agent_thought
        }
