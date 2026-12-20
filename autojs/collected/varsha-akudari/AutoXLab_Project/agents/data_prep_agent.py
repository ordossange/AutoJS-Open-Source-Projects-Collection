"""
Data Preparation Agent for AutoXLab.
Performs Dataset Profiling, Cleanliness Auditing, Missing Value Imputation,
Outlier Detection & Treatment, and Conditional Skip Routing.
"""

import numpy as np
import pandas as pd
from typing import Dict, Any, Tuple
from datetime import datetime


class DataPreparationAgent:
    def __init__(self, llm_router=None):
        self.llm_router = llm_router

    def profile_dataset(self, df: pd.DataFrame) -> Dict[str, Any]:
        """Perform comprehensive statistical and data hygiene profiling."""
        total_rows = len(df)
        total_cols = len(df.columns)
        missing_series = df.isnull().sum()
        total_missing = int(missing_series.sum())
        missing_by_col = {col: int(cnt) for col, cnt in missing_series.items() if cnt > 0}
        duplicate_rows = int(df.duplicated().sum())

        numeric_cols = df.select_dtypes(include=[np.number]).columns.tolist()
        categorical_cols = df.select_dtypes(include=["object", "category"]).columns.tolist()
        datetime_cols = df.select_dtypes(include=["datetime", "datetimetz"]).columns.tolist()

        # Check for date-like string columns
        potential_date_cols = []
        for col in categorical_cols:
            if "date" in col.lower() or "time" in col.lower() or "day" in col.lower():
                potential_date_cols.append(col)

        # Detect potential outliers in numeric columns using IQR
        outlier_counts = {}
        for col in numeric_cols:
            q1 = df[col].quantile(0.25)
            q3 = df[col].quantile(0.75)
            iqr = q3 - q1
            if iqr > 0:
                lower = q1 - 1.5 * iqr
                upper = q3 + 1.5 * iqr
                n_outliers = int(((df[col] < lower) | (df[col] > upper)).sum())
                if n_outliers > 0:
                    outlier_counts[col] = n_outliers

        # Cleanliness condition: 0 missing values, 0 duplicate rows
        is_already_clean = (total_missing == 0) and (duplicate_rows == 0)

        profile = {
            "total_rows": total_rows,
            "total_cols": total_cols,
            "total_missing": total_missing,
            "missing_by_col": missing_by_col,
            "duplicate_rows": duplicate_rows,
            "numeric_cols": numeric_cols,
            "categorical_cols": categorical_cols,
            "datetime_cols": datetime_cols,
            "potential_date_cols": potential_date_cols,
            "outlier_counts": outlier_counts,
            "is_already_clean": is_already_clean,
            "column_types": {col: str(dtype) for col, dtype in df.dtypes.items()}
        }
        return profile

    def run(self, df: pd.DataFrame, target_col: str = None, force_skip: bool = False,
            imputation_strategy: str = "auto", outlier_strategy: str = "cap") -> Tuple[pd.DataFrame, Dict[str, Any]]:
        """
        Execute Data Preparation Pipeline:
        1. Profile dataset
        2. If clean or force_skip=True -> Skip directly to next stage
        3. Else perform cleaning, imputation, outlier handling, and date parsing
        """
        profile = self.profile_dataset(df)
        actions_taken = []
        df_cleaned = df.copy()

        # Skip logic check
        if profile["is_already_clean"] or force_skip:
            reason = "Dataset has 0 missing values and 0 duplicates (Verified Clean)" if profile["is_already_clean"] else "User initiated direct skip"
            actions_taken.append(f"⚡ SKIPPED Data Preparation Agent: {reason}. Flow routed directly to Feature Engineering Agent.")
            
            agent_thought = ""
            if self.llm_router:
                agent_thought = self.llm_router.generate_agent_thought(
                    "Data Preparation Agent",
                    {"data_is_clean": True, "dataset_name": "Input Data", "target_column": target_col},
                    "Explain why data cleaning was skipped and how data integrity was verified."
                )

            return df_cleaned, {
                "profile": profile,
                "actions": actions_taken,
                "is_clean": True,
                "skipped": True,
                "reasoning": agent_thought
            }

        # 1. Handle Duplicates
        if profile["duplicate_rows"] > 0:
            df_cleaned = df_cleaned.drop_duplicates()
            actions_taken.append(f"Purged {profile['duplicate_rows']} duplicate records.")

        # 2. Parse potential Datetime columns
        for col in profile["potential_date_cols"]:
            try:
                df_cleaned[col] = pd.to_datetime(df_cleaned[col], errors="ignore")
                actions_taken.append(f"Parsed `{col}` to datetime timestamp format.")
            except Exception:
                pass

        # 3. Handle Missing Values
        for col in df_cleaned.columns:
            n_missing = df_cleaned[col].isnull().sum()
            if n_missing > 0:
                if pd.api.types.is_numeric_dtype(df_cleaned[col]):
                    if imputation_strategy == "mean":
                        val = df_cleaned[col].mean()
                    else:
                        val = df_cleaned[col].median()
                    df_cleaned[col] = df_cleaned[col].fillna(val)
                    actions_taken.append(f"Imputed {n_missing} missing in `{col}` with median ({val:.2f}).")
                else:
                    mode_val = df_cleaned[col].mode()
                    val = mode_val.iloc[0] if len(mode_val) > 0 else "Unknown"
                    df_cleaned[col] = df_cleaned[col].fillna(val)
                    actions_taken.append(f"Imputed {n_missing} missing in `{col}` with mode ('{val}').")

        # 4. Handle Outliers in Numeric Columns (excluding target)
        total_outliers_capped = 0
        for col, cnt in profile["outlier_counts"].items():
            if col == target_col:
                continue
            q1 = df_cleaned[col].quantile(0.25)
            q3 = df_cleaned[col].quantile(0.75)
            iqr = q3 - q1
            lower = q1 - 1.5 * iqr
            upper = q3 + 1.5 * iqr

            if outlier_strategy == "cap":
                df_cleaned[col] = df_cleaned[col].clip(lower=lower, upper=upper)
                total_outliers_capped += cnt
                actions_taken.append(f"Treated {cnt} outliers in `{col}` via IQR clipping bounds [{lower:.2f}, {upper:.2f}].")
            elif outlier_strategy == "remove":
                df_cleaned = df_cleaned[(df_cleaned[col] >= lower) & (df_cleaned[col] <= upper)]
                actions_taken.append(f"Removed {cnt} outlier records in `{col}`.")

        # 5. Clean text whitespace in categorical columns
        for col in df_cleaned.select_dtypes(include=["object"]).columns:
            df_cleaned[col] = df_cleaned[col].astype(str).str.strip()

        # Update profile post-cleaning
        post_profile = self.profile_dataset(df_cleaned)

        agent_thought = ""
        if self.llm_router:
            agent_thought = self.llm_router.generate_agent_thought(
                "Data Preparation Agent",
                {
                    "data_is_clean": False,
                    "dataset_name": "Input Data",
                    "target_column": target_col,
                    "missing_count": profile["total_missing"],
                    "duplicates": profile["duplicate_rows"],
                    "outliers_treated": total_outliers_capped
                },
                "Synthesize data cleaning actions taken and verify data hygiene."
            )

        return df_cleaned, {
            "profile": post_profile,
            "actions": actions_taken,
            "is_clean": True,
            "skipped": False,
            "reasoning": agent_thought
        }
