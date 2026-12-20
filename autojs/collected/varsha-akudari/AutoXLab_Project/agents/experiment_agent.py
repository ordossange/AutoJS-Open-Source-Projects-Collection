
"""
Experiment Agent for AutoXLab.
Handles Problem Type Detection, Experiment Design, Model Selection & Training
(Classification & Regression suites), Cross-Validation, Leaderboard Ranking,
and LLM Recommendation Generation.
"""

import numpy as np
import pandas as pd
from typing import Dict, Any, Tuple, List, Optional
from datetime import datetime

from sklearn.model_selection import train_test_split, cross_val_score, StratifiedKFold, KFold
from sklearn.metrics import (
    accuracy_score, precision_score, recall_score, f1_score, roc_auc_score,
    mean_squared_error, mean_absolute_error, r2_score, confusion_matrix, roc_curve, auc
)
from sklearn.preprocessing import label_binarize

import warnings
warnings.filterwarnings("ignore")

# Classification Models
from sklearn.linear_model import LogisticRegression, RidgeClassifier
from sklearn.ensemble import RandomForestClassifier, GradientBoostingClassifier, ExtraTreesClassifier
from sklearn.tree import DecisionTreeClassifier
from sklearn.svm import SVC
from sklearn.neighbors import KNeighborsClassifier

# Regression Models
from sklearn.linear_model import LinearRegression, Ridge, Lasso, ElasticNet
from sklearn.ensemble import RandomForestRegressor, GradientBoostingRegressor, ExtraTreesRegressor
from sklearn.tree import DecisionTreeRegressor
from sklearn.svm import SVR


class ExperimentAgent:
    def __init__(self, llm_router=None):
        self.llm_router = llm_router
        self.trained_models = {}

    def detect_problem_type(self, y: pd.Series) -> str:
        """Automatically identify classification vs regression."""
        if not pd.api.types.is_numeric_dtype(y):
            return "binary_classification" if y.nunique() == 2 else "multiclass_classification"
        
        n_unique = y.nunique()
        if n_unique == 2:
            return "binary_classification"
        elif n_unique <= 7 and np.all(np.mod(y.dropna(), 1) == 0):
            return "multiclass_classification"
        else:
            return "regression"

    def _get_classification_models(self) -> Dict[str, Any]:
        """Return full suite of classification algorithms."""
        return {
            "Random Forest": RandomForestClassifier(n_estimators=100, max_depth=8, random_state=42),
            "Gradient Boosting": GradientBoostingClassifier(n_estimators=100, learning_rate=0.1, random_state=42),
            "Extra Trees": ExtraTreesClassifier(n_estimators=100, max_depth=8, random_state=42),
            "Logistic Regression": LogisticRegression(max_iter=500, random_state=42),
            "Decision Tree": DecisionTreeClassifier(max_depth=6, random_state=42),
            "Support Vector Machine (SVC)": SVC(probability=True, random_state=42),
            "K-Nearest Neighbors": KNeighborsClassifier(n_neighbors=5)
        }

    def _get_regression_models(self) -> Dict[str, Any]:
        """Return full suite of regression algorithms."""
        return {
            "Random Forest Regressor": RandomForestRegressor(n_estimators=100, max_depth=8, random_state=42),
            "Gradient Boosting Regressor": GradientBoostingRegressor(n_estimators=100, learning_rate=0.1, random_state=42),
            "Extra Trees Regressor": ExtraTreesRegressor(n_estimators=100, max_depth=8, random_state=42),
            "Ridge Regression": Ridge(alpha=1.0, random_state=42),
            "Lasso Regression": Lasso(alpha=0.1, random_state=42),
            "ElasticNet": ElasticNet(alpha=0.1, l1_ratio=0.5, random_state=42),
            "Linear Regression": LinearRegression(),
            "Support Vector Regressor (SVR)": SVR(C=1.0)
        }

    def generate_roc_curve_data(self, model, X_test, y_test):
        """
        Generate ROC curve data for binary and multiclass classification.

        Returns:
            Binary:
                fpr, tpr, auc

            Multiclass:
                Overall macro ROC coordinates, individual class curves,
                micro-average curve, macro-average curve and AUC values.
        """
        try:
            if not hasattr(model, "predict_proba"):
                return {
                    "available": False,
                    "error": "The selected model does not support probability predictions."
                }

            y_prob = model.predict_proba(X_test)
            classes = np.asarray(model.classes_)
            y_test_array = np.asarray(y_test)

            # Ensure probability columns correspond to model classes.
            if y_prob.shape[1] != len(classes):
                raise ValueError("Probability columns do not match model classes.")

            # --------------------------------------------------
            # BINARY CLASSIFICATION ROC
            # --------------------------------------------------
            if len(classes) == 2:

                positive_class = classes[1]

                fpr, tpr, _ = roc_curve(
                    y_test_array,
                    y_prob[:, 1],
                    pos_label=positive_class
                )

                auc_value = float(
                    roc_auc_score(
                        y_test_array,
                        y_prob[:, 1]
                        if positive_class == 1
                        else y_prob[:, 1]
                    )
                )

                return {
                    "available": True,
                    "type": "binary",
                    "fpr": fpr.tolist(),
                    "tpr": tpr.tolist(),
                    "auc": auc_value,
                    "positive_class": str(positive_class)
                }

            # --------------------------------------------------
            # MULTICLASS CLASSIFICATION ROC
            # --------------------------------------------------

            y_bin = label_binarize(
                y_test_array,
                classes=classes
            )

            class_curves = {}
            valid_class_curves = []

            all_fpr = np.array([0.0, 1.0])

            for i, class_name in enumerate(classes):

                # ROC requires both positive and negative samples.
                if len(np.unique(y_bin[:, i])) < 2:
                    continue

                fpr, tpr, _ = roc_curve(
                    y_bin[:, i],
                    y_prob[:, i]
                )

                class_auc = float(auc(fpr, tpr))

                class_curves[str(class_name)] = {
                    "fpr": fpr.tolist(),
                    "tpr": tpr.tolist(),
                    "auc": class_auc
                }

                all_fpr = np.union1d(all_fpr, fpr)

                valid_class_curves.append((fpr, tpr))

            if not valid_class_curves:
                return {
                    "available": False,
                    "error": "ROC curves could not be generated because the test data does not contain sufficient samples for the classes."
                }

            # --------------------------------------------------
            # MACRO-AVERAGE ROC
            # --------------------------------------------------

            mean_tpr = np.zeros_like(all_fpr)

            for fpr, tpr in valid_class_curves:
                mean_tpr += np.interp(all_fpr, fpr, tpr)

            mean_tpr /= len(valid_class_curves)

            macro_auc = float(auc(all_fpr, mean_tpr))

            # --------------------------------------------------
            # MICRO-AVERAGE ROC
            # --------------------------------------------------

            micro_fpr, micro_tpr, _ = roc_curve(
                y_bin.ravel(),
                y_prob.ravel()
            )

            micro_auc = float(auc(micro_fpr, micro_tpr))

            # --------------------------------------------------
            # OVERALL MULTICLASS ROC-AUC
            # --------------------------------------------------

            try:
                overall_auc = float(
                    roc_auc_score(
                        y_test_array,
                        y_prob,
                        multi_class="ovr",
                        average="macro",
                        labels=classes
                    )
                )
            except Exception:
                overall_auc = macro_auc

            return {
                "available": True,
                "type": "multiclass",

                # Main curve uses macro-average coordinates.
                "fpr": all_fpr.tolist(),
                "tpr": mean_tpr.tolist(),
                "auc": overall_auc,

                # Individual class curves.
                "class_curves": class_curves,

                # Macro-average curve.
                "macro_curve": {
                    "fpr": all_fpr.tolist(),
                    "tpr": mean_tpr.tolist(),
                    "auc": macro_auc
                },

                # Micro-average curve.
                "micro_curve": {
                    "fpr": micro_fpr.tolist(),
                    "tpr": micro_tpr.tolist(),
                    "auc": micro_auc
                }
            }

        except Exception as e:
            return {
                "available": False,
                "error": str(e)
            }

    def evaluate_classification(self, model, X_train, X_test, y_train, y_test, cv) -> Dict[str, Any]:
        """Evaluate classification model across multiple metrics."""
        model.fit(X_train, y_train)
        y_pred = model.predict(X_test)
        
        # Accuracy, Precision, Recall, F1
        acc = float(accuracy_score(y_test, y_pred))
        prec = float(precision_score(y_test, y_pred, average="weighted", zero_division=0))
        rec = float(recall_score(y_test, y_pred, average="weighted", zero_division=0))
        f1 = float(f1_score(y_test, y_pred, average="weighted", zero_division=0))

        # Cross Validation Score
        cv_scores = cross_val_score(model, X_train, y_train, cv=cv, scoring="accuracy")
        cv_mean = float(cv_scores.mean())
        cv_std = float(cv_scores.std())

        # ROC AUC if probability available
        roc_auc = 0.0
        try:
            if hasattr(model, "predict_proba"):
                y_prob = model.predict_proba(X_test)
                if len(np.unique(y_test)) == 2:
                    roc_auc = float(roc_auc_score(y_test, y_prob[:, 1]))
                else:
                    roc_auc = float(roc_auc_score(y_test, y_prob, multi_class="ovr"))
        except Exception:
            pass

        return {
            "accuracy": acc,
            "precision": prec,
            "recall": rec,
            "f1_score": f1,
            "roc_auc": roc_auc,
            "cv_mean": cv_mean,
            "cv_std": cv_std,
            "y_pred": y_pred
        }

    def evaluate_regression(self, model, X_train, X_test, y_train, y_test, cv) -> Dict[str, Any]:
        """Evaluate regression model across multiple metrics."""
        model.fit(X_train, y_train)
        y_pred = model.predict(X_test)

        r2 = float(r2_score(y_test, y_pred))
        rmse = float(np.sqrt(mean_squared_error(y_test, y_pred)))
        mae = float(mean_absolute_error(y_test, y_pred))
        
        # Mean Absolute Percentage Error
        non_zero_mask = y_test != 0
        if np.any(non_zero_mask):
            mape = float(np.mean(np.abs((y_test[non_zero_mask] - y_pred[non_zero_mask]) / y_test[non_zero_mask])) * 100)
        else:
            mape = 0.0

        # Cross Validation
        cv_scores = cross_val_score(model, X_train, y_train, cv=cv, scoring="r2")
        cv_mean = float(cv_scores.mean())
        cv_std = float(cv_scores.std())

        return {
            "r2_score": r2,
            "rmse": rmse,
            "mae": mae,
            "mape": mape,
            "cv_mean": cv_mean,
            "cv_std": cv_std,
            "y_pred": y_pred
        }

    def run(self, df: pd.DataFrame, target_col: str, problem_type: Optional[str] = None,
            test_size: float = 0.2, cv_folds: int = 5,
            selected_models: Optional[List[str]] = None) -> Dict[str, Any]:
        """Execute entire model experimentation suite."""
        X = df.drop(columns=[target_col], errors="ignore").select_dtypes(include=[np.number])
        y = df[target_col]

        # Auto problem type detection if not passed
        if not problem_type:
            problem_type = self.detect_problem_type(y)

        is_classification = "class" in str(problem_type).lower()

        # Split data
        if is_classification:
            stratify = y if y.value_counts().min() >= 2 else None
            X_train, X_test, y_train, y_test = train_test_split(
                X, y, test_size=test_size, random_state=42, stratify=stratify
            )
            cv = StratifiedKFold(n_splits=min(cv_folds, max(2, y_train.value_counts().min())), shuffle=True, random_state=42)
            model_suite = self._get_classification_models()
        else:
            X_train, X_test, y_train, y_test = train_test_split(
                X, y, test_size=test_size, random_state=42
            )
            cv = KFold(n_splits=cv_folds, shuffle=True, random_state=42)
            model_suite = self._get_regression_models()

        if selected_models:
            model_suite = {name: model for name, model in model_suite.items() if name in selected_models}

        leaderboard = []
        best_model_name = None
        best_score = -float("inf")
        best_pipeline = None
        best_metrics = {}

        confusion_matrix_data = None
        residuals_data = None
        roc_curve_data = None

        for name, model in model_suite.items():
            try:
                if is_classification:
                    eval_res = self.evaluate_classification(model, X_train, X_test, y_train, y_test, cv)
                    score = eval_res["f1_score"] if eval_res["f1_score"] > 0 else eval_res["accuracy"]
                    entry = {
                        "Model": name,
                        "Accuracy": round(eval_res["accuracy"], 4),
                        "F1-Score": round(eval_res["f1_score"], 4),
                        "Precision": round(eval_res["precision"], 4),
                        "Recall": round(eval_res["recall"], 4),
                        "ROC-AUC": round(eval_res["roc_auc"], 4),
                        "CV Mean Acc": round(eval_res["cv_mean"], 4),
                        "CV Std": round(eval_res["cv_std"], 4),
                        "Primary Score": round(score, 4)
                    }
                else:
                    eval_res = self.evaluate_regression(model, X_train, X_test, y_train, y_test, cv)
                    score = eval_res["r2_score"]
                    entry = {
                        "Model": name,
                        "R² Score": round(eval_res["r2_score"], 4),
                        "RMSE": round(eval_res["rmse"], 2),
                        "MAE": round(eval_res["mae"], 2),
                        "MAPE (%)": round(eval_res["mape"], 2),
                        "CV Mean R²": round(eval_res["cv_mean"], 4),
                        "CV Std": round(eval_res["cv_std"], 4),
                        "Primary Score": round(score, 4)
                    }

                leaderboard.append(entry)
                self.trained_models[name] = model

                # Best model tracking
                if score > best_score:
                    best_score = score
                    best_model_name = name
                    best_pipeline = model
                    best_metrics = entry

                    # Diagnostic data for best model
                    if is_classification:
                        cm = confusion_matrix(y_test, eval_res["y_pred"]).tolist()
                        labels = [str(c) for c in np.unique(y_test)]
                        confusion_matrix_data = {"matrix": cm, "labels": labels}

                        # Generate binary or multiclass ROC data
                        roc_curve_data = self.generate_roc_curve_data(
                            model,
                            X_test,
                            y_test
                        )

                        if not roc_curve_data.get("available", False):
                            print(
                                "[Experiment Agent] ROC generation failed: "
                                + roc_curve_data.get("error", "Unknown error")
                            )

                    else:
                        residuals = (y_test - eval_res["y_pred"]).tolist()
                        residuals_data = {
                            "y_true": y_test.tolist(),
                            "y_pred": eval_res["y_pred"].tolist(),
                            "residuals": residuals
                        }

            except Exception as e:
                pass

        # Sort leaderboard descending
        leaderboard.sort(key=lambda x: x["Primary Score"], reverse=True)

        # Generate recommendation report
        rec_report = ""
        if self.llm_router:
            rec_report = self.llm_router.generate_agent_thought(
                "Experiment Agent",
                {
                    "problem_type": problem_type,
                    "target_column": target_col,
                    "best_model_name": best_model_name,
                    "best_score": best_score,
                    "total_models": len(leaderboard)
                },
                "Analyze algorithm performance across cross-validation and provide deployment recommendations."
            )

        return {
            "problem_type": problem_type,
            "leaderboard": leaderboard,
            "best_model_name": best_model_name,
            "best_model_metrics": best_metrics,
            "best_model_pipeline": best_pipeline,
            "trained_models_dict": self.trained_models,
            "confusion_matrix_data": confusion_matrix_data,
            "residuals_data": residuals_data,
            "roc_curve_data": roc_curve_data,
            "recommendation_report": rec_report,
            "X_train": X_train,
            "X_test": X_test,
            "y_train": y_train,
            "y_test": y_test
        }

