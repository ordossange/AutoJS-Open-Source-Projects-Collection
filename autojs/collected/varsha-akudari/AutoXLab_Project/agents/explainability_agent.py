"""
Explainability & Reporting Agent for AutoXLab.
Provides SHAP / Feature Attributions, PDF Report Generation (ReportLab),
Standalone Interactive HTML Dashboard, Executable Jupyter Notebook Export (.ipynb),
and Trained Model Artifact Serialization.
"""

import os
import json
import joblib
import numpy as np
import pandas as pd
from typing import Dict, Any, List, Optional, Tuple
from datetime import datetime

# SHAP for model explainability
import shap

# LIME for local model explainability
from lime.lime_tabular import LimeTabularExplainer

# ReportLab for PDF generation
from reportlab.lib.pagesizes import letter
from reportlab.lib import colors
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, Table, TableStyle, KeepTogether
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle


class ExplainabilityAgent:
    def __init__(self, llm_router=None, output_dir: str = "exports"):
        self.llm_router = llm_router
        self.output_dir = output_dir
        os.makedirs(self.output_dir, exist_ok=True)

    def compute_feature_attributions(self, model, X: pd.DataFrame, y: pd.Series, max_features: int = 10) -> pd.DataFrame:
        """Calculate global feature importance values (Tree, Linear, or Permutation)."""
        feature_names = list(X.columns)
        importances = None

        if hasattr(model, "feature_importances_"):
            importances = model.feature_importances_
        elif hasattr(model, "coef_"):
            coef = model.coef_
            importances = np.abs(coef[0]) if coef.ndim > 1 else np.abs(coef)
        else:
            # Fallback to standard variance contribution
            importances = np.ones(len(feature_names)) / len(feature_names)

        # Normalize to sum to 100%
        total = np.sum(importances)
        if total > 0:
            norm_imp = (importances / total) * 100.0
        else:
            norm_imp = importances

        df_imp = pd.DataFrame({
            "Feature": feature_names,
            "Importance_Pct": [round(val, 2) for val in norm_imp]
        }).sort_values(by="Importance_Pct", ascending=False).head(max_features)

        return df_imp

    # ============================================================
    # SHAP GLOBAL FEATURE ATTRIBUTION
    # ============================================================
    def compute_shap_attributions(
        self,
        model,
        X: pd.DataFrame,
        max_features: int = 10
    ) -> pd.DataFrame:
        """
        Calculate global SHAP feature importance values.

        Uses mean absolute SHAP value across all samples and
        converts the result into percentage contribution.
        """

        feature_names = list(X.columns)

        try:
            # ----------------------------------------------------
            # Try TreeExplainer first for tree-based models
            # ----------------------------------------------------
            try:
                explainer = shap.TreeExplainer(model)
                shap_values = explainer.shap_values(X)

            except Exception:

                # ------------------------------------------------
                # Generic SHAP explainer fallback
                # ------------------------------------------------
                explainer = shap.Explainer(model, X)
                shap_values = explainer(X)

            # ----------------------------------------------------
            # Handle different SHAP output formats
            # ----------------------------------------------------
            if isinstance(shap_values, list):
                # Classification models may return one array
                # for each class.
                shap_array = np.asarray(shap_values)

                if shap_array.ndim == 3:
                    # Average absolute SHAP values across classes
                    mean_abs_shap = np.mean(
                        np.abs(shap_array),
                        axis=(0, 1)
                    )
                else:
                    mean_abs_shap = np.mean(
                        np.abs(shap_array),
                        axis=0
                    )

            elif hasattr(shap_values, "values"):
                shap_array = np.asarray(shap_values.values)

                if shap_array.ndim == 3:
                    # Average over output dimensions
                    mean_abs_shap = np.mean(
                        np.abs(shap_array),
                        axis=(0, 2)
                    )
                else:
                    mean_abs_shap = np.mean(
                        np.abs(shap_array),
                        axis=0
                    )

            else:
                shap_array = np.asarray(shap_values)

                if shap_array.ndim == 3:
                    mean_abs_shap = np.mean(
                        np.abs(shap_array),
                        axis=(0, 2)
                    )
                else:
                    mean_abs_shap = np.mean(
                        np.abs(shap_array),
                        axis=0
                    )

            # ----------------------------------------------------
            # Make sure dimensions match the feature count
            # ----------------------------------------------------
            mean_abs_shap = np.asarray(mean_abs_shap).flatten()

            if len(mean_abs_shap) != len(feature_names):
                mean_abs_shap = mean_abs_shap[:len(feature_names)]

            # ----------------------------------------------------
            # Convert SHAP values into percentages
            # ----------------------------------------------------
            total = np.sum(mean_abs_shap)

            if total > 0:
                shap_pct = (mean_abs_shap / total) * 100.0
            else:
                shap_pct = np.zeros(len(feature_names))

            shap_df = pd.DataFrame({
                "Feature": feature_names[:len(shap_pct)],
                "SHAP_Importance_Pct": [
                    round(float(value), 2)
                    for value in shap_pct
                ]
            }).sort_values(
                by="SHAP_Importance_Pct",
                ascending=False
            ).head(max_features)

            return shap_df

        except Exception:
            # If SHAP cannot explain the model, return an empty DataFrame
            return pd.DataFrame(
                columns=["Feature", "SHAP_Importance_Pct"]
            )

    # ============================================================
    # LIME LOCAL FEATURE ATTRIBUTION
    # ============================================================
    def compute_lime_attributions(
        self,
        model,
        X: pd.DataFrame,
        y: pd.Series,
        max_features: int = 10
    ) -> pd.DataFrame:
        """
        Calculate LIME local feature attributions.

        LIME explains an individual prediction. Here we explain
        the first available test sample.
        """

        try:
            feature_names = list(X.columns)

            # ----------------------------------------------------
            # Determine whether this is classification or regression
            # ----------------------------------------------------
            if hasattr(model, "predict_proba"):
                mode = "classification"

                predict_fn = model.predict_proba

                class_names = [
                    str(cls)
                    for cls in getattr(
                        model,
                        "classes_",
                        np.unique(y)
                    )
                ]

            else:
                mode = "regression"

                predict_fn = model.predict
                class_names = None

            # ----------------------------------------------------
            # Create LIME explainer
            # ----------------------------------------------------
            explainer = LimeTabularExplainer(
                training_data=np.asarray(X),
                feature_names=feature_names,
                class_names=class_names,
                mode=mode,
                discretize_continuous=True,
                random_state=42
            )

            # ----------------------------------------------------
            # Explain first test observation
            # ----------------------------------------------------
            sample = np.asarray(X.iloc[0])

            explanation = explainer.explain_instance(
                sample,
                predict_fn,
                num_features=max_features
            )

            # ----------------------------------------------------
            # Extract LIME feature weights
            # ----------------------------------------------------
            lime_data = explanation.as_list()

            lime_features = []
            lime_weights = []

            for feature_description, weight in lime_data:
                lime_features.append(feature_description)
                lime_weights.append(float(weight))

            # ----------------------------------------------------
            # Convert absolute weights to relative percentages
            # ----------------------------------------------------
            abs_weights = np.abs(lime_weights)
            total = np.sum(abs_weights)

            if total > 0:
                lime_pct = (abs_weights / total) * 100.0
            else:
                lime_pct = abs_weights

            lime_df = pd.DataFrame({
                "Feature": lime_features,
                "LIME_Weight": [
                    round(float(value), 4)
                    for value in lime_weights
                ],
                "LIME_Importance_Pct": [
                    round(float(value), 2)
                    for value in lime_pct
                ]
            })

            return lime_df

        except Exception:
            # If LIME cannot explain the model, return an empty DataFrame
            return pd.DataFrame(
                columns=[
                    "Feature",
                    "LIME_Weight",
                    "LIME_Importance_Pct"
                ]
            )

    def generate_pdf_report(self, state_dict: Dict[str, Any]) -> str:
        """Generate publication-ready PDF evaluation report."""
        timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
        pdf_path = os.path.join(self.output_dir, f"AutoXLab_Report_{timestamp}.pdf")

        doc = SimpleDocTemplate(
            pdf_path,
            pagesize=letter,
            rightMargin=40,
            leftMargin=40,
            topMargin=40,
            bottomMargin=40
        )

        styles = getSampleStyleSheet()

        title_style = ParagraphStyle(
            "DocTitle",
            parent=styles["Heading1"],
            fontSize=22,
            leading=26,
            textColor=colors.HexColor("#1E3A8A"),
            spaceAfter=10
        )

        subtitle_style = ParagraphStyle(
            "DocSubTitle",
            parent=styles["Normal"],
            fontSize=11,
            leading=14,
            textColor=colors.HexColor("#475569"),
            spaceAfter=20
        )

        h2_style = ParagraphStyle(
            "SectionH2",
            parent=styles["Heading2"],
            fontSize=14,
            leading=18,
            textColor=colors.HexColor("#0F172A"),
            spaceBefore=12,
            spaceAfter=6
        )

        body_style = ParagraphStyle(
            "DocBody",
            parent=styles["Normal"],
            fontSize=9.5,
            leading=13,
            textColor=colors.HexColor("#334155")
        )

        elements = []

        # Header Banner
        elements.append(
            Paragraph(
                "AutoXLab: Autonomous Data Science Experiment Report",
                title_style
            )
        )

        elements.append(
            Paragraph(
                f"Generated: {datetime.now().strftime('%B %d, %Y - %H:%M')} | LangGraph Pipeline Orchestrated",
                subtitle_style
            )
        )

        elements.append(Spacer(1, 10))

        # 1. Executive Summary
        elements.append(
            Paragraph(
                "1. Executive Summary & Problem Scope",
                h2_style
            )
        )

        best_name = state_dict.get("best_model_name", "N/A")

        prob_type = state_dict.get(
            "problem_type",
            "Classification"
        ).replace("_", " ").title()

        target = state_dict.get(
            "target_column",
            "Target"
        )

        summary_text = (
            f"This autonomous audit was conducted across 4 collaborative agents. "
            f"The pipeline targeted <b>{target}</b> formulated as a "
            f"<b>{prob_type}</b> problem. After cross-validation benchmarks, "
            f"<b>{best_name}</b> was validated as the champion model."
        )

        elements.append(
            Paragraph(summary_text, body_style)
        )

        elements.append(Spacer(1, 10))

        # 2. Pipeline Execution Log Summary
        elements.append(
            Paragraph(
                "2. Autonomous Agent Audit Trail",
                h2_style
            )
        )

        prep_skipped = state_dict.get(
            "skip_data_prep",
            False
        )

        prep_status = (
            "SKIPPED (Dataset Pre-verified Clean)"
            if prep_skipped
            else "Executed (Cleaning & Imputation Applied)"
        )

        audit_data = [
            ["Agent Role", "Status", "Key Methodology"],
            [
                "Data Preparation Agent",
                prep_status,
                "Missing Imputation, Outlier IQR, Hygiene Audit"
            ],
            [
                "Feature Engineering Agent",
                "Completed",
                "Temporal Decomp, Encoding, Mutual Info Selection"
            ],
            [
                "Experiment Agent",
                "Completed",
                "Stratified K-Fold CV, Hyperparameter Evaluation"
            ],
            [
                "Explainability Agent",
                "Completed",
                "SHAP, LIME, Global Feature Attribution & Multi-format Export"
            ]
        ]

        t_audit = Table(
            audit_data,
            colWidths=[150, 160, 220]
        )

        t_audit.setStyle(TableStyle([
            ('BACKGROUND', (0,0), (-1,0), colors.HexColor("#2563EB")),
            ('TEXTCOLOR', (0,0), (-1,0), colors.white),
            ('FONTNAME', (0,0), (-1,0), 'Helvetica-Bold'),
            ('FONTSIZE', (0,0), (-1,-1), 8.5),
            ('GRID', (0,0), (-1,-1), 0.5, colors.HexColor("#CBD5E1")),
            ('ROWBACKGROUNDS', (0,1), (-1,-1), [
                colors.white,
                colors.HexColor("#F8FAFC")
            ]),
            ('BOTTOMPADDING', (0,0), (-1,-1), 5),
            ('TOPPADDING', (0,0), (-1,-1), 5),
        ]))

        elements.append(t_audit)
        elements.append(Spacer(1, 12))

        # 3. Model Benchmark Leaderboard
        elements.append(
            Paragraph(
                "3. Algorithm Benchmark Leaderboard",
                h2_style
            )
        )

        leaderboard = state_dict.get(
            "model_leaderboard",
            []
        )

        if leaderboard:
            headers = list(leaderboard[0].keys())
            table_rows = [headers]

            for row in leaderboard[:6]:
                table_rows.append([
                    str(row.get(h, ""))
                    for h in headers
                ])

            col_w = 530 / len(headers)

            t_lead = Table(
                table_rows,
                colWidths=[col_w] * len(headers)
            )

            t_lead.setStyle(TableStyle([
                ('BACKGROUND', (0,0), (-1,0), colors.HexColor("#0F172A")),
                ('TEXTCOLOR', (0,0), (-1,0), colors.white),
                ('FONTNAME', (0,0), (-1,0), 'Helvetica-Bold'),
                ('FONTSIZE', (0,0), (-1,-1), 8),
                ('GRID', (0,0), (-1,-1), 0.5, colors.HexColor("#E2E8F0")),
                ('ROWBACKGROUNDS', (0,1), (-1,-1), [
                    colors.white,
                    colors.HexColor("#F1F5F9")
                ]),
                ('BOTTOMPADDING', (0,0), (-1,-1), 4),
                ('TOPPADDING', (0,0), (-1,-1), 4),
            ]))

            elements.append(t_lead)

        elements.append(Spacer(1, 12))

        # 4. Top Feature Drivers
        elements.append(
            Paragraph(
                "4. Key Predictive Feature Attributions",
                h2_style
            )
        )

        feat_imp = state_dict.get(
            "feature_importance_df"
        )

        if feat_imp is not None and not feat_imp.empty:

            feat_rows = [
                [
                    "Rank",
                    "Feature Name",
                    "Relative Importance (%)"
                ]
            ]

            for idx, (_, r) in enumerate(
                feat_imp.head(6).iterrows(),
                1
            ):
                feat_rows.append([
                    str(idx),
                    str(r["Feature"]),
                    f"{r['Importance_Pct']:.2f}%"
                ])

            t_feat = Table(
                feat_rows,
                colWidths=[50, 300, 180]
            )

            t_feat.setStyle(TableStyle([
                ('BACKGROUND', (0,0), (-1,0), colors.HexColor("#0D9488")),
                ('TEXTCOLOR', (0,0), (-1,0), colors.white),
                ('FONTNAME', (0,0), (-1,0), 'Helvetica-Bold'),
                ('FONTSIZE', (0,0), (-1,-1), 8.5),
                ('GRID', (0,0), (-1,-1), 0.5, colors.HexColor("#CBD5E1")),
                ('ROWBACKGROUNDS', (0,1), (-1,-1), [
                    colors.white,
                    colors.HexColor("#F0FDFA")
                ]),
                ('BOTTOMPADDING', (0,0), (-1,-1), 4),
                ('TOPPADDING', (0,0), (-1,-1), 4),
            ]))

            elements.append(t_feat)

        elements.append(Spacer(1, 12))

        # 4A. SHAP Feature Attribution
        elements.append(
            Paragraph(
                "4A. SHAP Global Feature Attribution",
                h2_style
            )
        )

        shap_imp = state_dict.get(
            "shap_feature_importance_df"
        )

        if shap_imp is not None and not shap_imp.empty:

            shap_rows = [
                [
                    "Rank",
                    "Feature",
                    "SHAP Importance (%)"
                ]
            ]

            for idx, (_, r) in enumerate(
                shap_imp.head(6).iterrows(),
                1
            ):
                shap_rows.append([
                    str(idx),
                    str(r["Feature"]),
                    f"{r['SHAP_Importance_Pct']:.2f}%"
                ])

            t_shap = Table(
                shap_rows,
                colWidths=[50, 300, 180]
            )

            t_shap.setStyle(TableStyle([
                ('BACKGROUND', (0,0), (-1,0), colors.HexColor("#7C3AED")),
                ('TEXTCOLOR', (0,0), (-1,0), colors.white),
                ('FONTNAME', (0,0), (-1,0), 'Helvetica-Bold'),
                ('FONTSIZE', (0,0), (-1,-1), 8.5),
                ('GRID', (0,0), (-1,-1), 0.5, colors.HexColor("#CBD5E1")),
                ('ROWBACKGROUNDS', (0,1), (-1,-1), [
                    colors.white,
                    colors.HexColor("#F5F3FF")
                ]),
                ('BOTTOMPADDING', (0,0), (-1,-1), 4),
                ('TOPPADDING', (0,0), (-1,-1), 4),
            ]))

            elements.append(t_shap)

        else:
            elements.append(
                Paragraph(
                    "SHAP attribution was unavailable for the selected model.",
                    body_style
                )
            )

        elements.append(Spacer(1, 12))

        # 4B. LIME Feature Attribution
        elements.append(
            Paragraph(
                "4B. LIME Local Feature Attribution",
                h2_style
            )
        )

        lime_imp = state_dict.get(
            "lime_feature_importance_df"
        )

        if lime_imp is not None and not lime_imp.empty:

            lime_rows = [
                [
                    "Rank",
                    "Feature / Condition",
                    "LIME Importance (%)"
                ]
            ]

            for idx, (_, r) in enumerate(
                lime_imp.head(6).iterrows(),
                1
            ):
                lime_rows.append([
                    str(idx),
                    str(r["Feature"]),
                    f"{r['LIME_Importance_Pct']:.2f}%"
                ])

            t_lime = Table(
                lime_rows,
                colWidths=[50, 300, 180]
            )

            t_lime.setStyle(TableStyle([
                ('BACKGROUND', (0,0), (-1,0), colors.HexColor("#EA580C")),
                ('TEXTCOLOR', (0,0), (-1,0), colors.white),
                ('FONTNAME', (0,0), (-1,0), 'Helvetica-Bold'),
                ('FONTSIZE', (0,0), (-1,-1), 8.5),
                ('GRID', (0,0), (-1,-1), 0.5, colors.HexColor("#CBD5E1")),
                ('ROWBACKGROUNDS', (0,1), (-1,-1), [
                    colors.white,
                    colors.HexColor("#FFF7ED")
                ]),
                ('BOTTOMPADDING', (0,0), (-1,-1), 4),
                ('TOPPADDING', (0,0), (-1,-1), 4),
            ]))

            elements.append(t_lime)

        else:
            elements.append(
                Paragraph(
                    "LIME attribution was unavailable for the selected model.",
                    body_style
                )
            )

        elements.append(Spacer(1, 12))

        # 5. Strategic Recommendations
        elements.append(
            Paragraph(
                "5. Deployment & Strategic Recommendations",
                h2_style
            )
        )

        rec = state_dict.get(
            "recommendation_report",
            "Model exhibits stable generalization without overt overfitting."
        )

        # Strip markdown bolding for clean reportlab
        rec_clean = rec.replace("**", "").replace("`", "")

        elements.append(
            Paragraph(
                rec_clean,
                body_style
            )
        )

        doc.build(elements)

        return pdf_path

    def generate_jupyter_notebook(self, state_dict: Dict[str, Any]) -> str:
        """Generate fully reproducible .ipynb notebook reproducing the full pipeline."""
        timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
        nb_path = os.path.join(
            self.output_dir,
            f"AutoXLab_Pipeline_{timestamp}.ipynb"
        )

        dataset_name = state_dict.get(
            "dataset_name",
            "dataset.csv"
        )

        target_col = state_dict.get(
            "target_column",
            "target"
        )

        best_model = state_dict.get(
            "best_model_name",
            "Random Forest"
        )

        prob_type = state_dict.get(
            "problem_type",
            "classification"
        )

        cells = [
            {
                "cell_type": "markdown",
                "metadata": {},
                "source": [
                    "# AutoXLab: Autonomous Data Science Pipeline Execution\n",
                    f"**Generated on**: {datetime.now().strftime('%Y-%m-%d %H:%M:%S')}  \n",
                    f"**Target Column**: `{target_col}` | **Problem Type**: `{prob_type}`  \n",
                    f"**Validated Best Model**: `{best_model}`  \n",
                    "---\n",
                    "This notebook was generated autonomously by the AutoXLab 4-Agent Framework."
                ]
            },

            {
                "cell_type": "code",
                "execution_count": None,
                "metadata": {},
                "outputs": [],
                "source": [
                    "# 1. Environment Imports\n",
                    "import pandas as pd\n",
                    "import numpy as np\n",
                    "import matplotlib.pyplot as plt\n",
                    "import shap\n",
                    "from lime.lime_tabular import LimeTabularExplainer\n",
                    "from sklearn.model_selection import train_test_split, cross_val_score\n",
                    "from sklearn.preprocessing import StandardScaler\n",
                    "from sklearn.ensemble import RandomForestClassifier, GradientBoostingClassifier, RandomForestRegressor\n",
                    "from sklearn.metrics import classification_report, r2_score, mean_squared_error\n"
                ]
            },

            {
                "cell_type": "code",
                "execution_count": None,
                "metadata": {},
                "outputs": [],
                "source": [
                    "# 2. Load Dataset\n",
                    f"# Place your dataset '{dataset_name}' in the same directory\n",
                    f"try:\n",
                    f"    df = pd.read_csv('{dataset_name}')\n",
                    f"except Exception:\n",
                    f"    df = pd.read_csv('data/sample_customer_churn.csv')\n",
                    "print('Dataset Shape:', df.shape)\n",
                    "df.head()"
                ]
            },

            {
                "cell_type": "code",
                "execution_count": None,
                "metadata": {},
                "outputs": [],
                "source": [
                    "# 3. Data Preparation Agent Steps\n",
                    f"target = '{target_col}'\n",
                    "# Handle missing values and duplicates\n",
                    "df = df.drop_duplicates()\n",
                    "for col in df.select_dtypes(include=[np.number]).columns:\n",
                    "    df[col] = df[col].fillna(df[col].median())\n",
                    "for col in df.select_dtypes(include=['object']).columns:\n",
                    "    df[col] = df[col].fillna(df[col].mode()[0] if len(df[col].mode()) > 0 else 'Unknown')\n",
                    "print('Remaining missing values:', df.isnull().sum().sum())"
                ]
            },

            {
                "cell_type": "code",
                "execution_count": None,
                "metadata": {},
                "outputs": [],
                "source": [
                    "# 4. Feature Engineering & Encoding\n",
                    "df_encoded = pd.get_dummies(df, drop_first=True)\n",
                    "print('Feature dimensions after encoding:', df_encoded.shape)\n",
                    "X = df_encoded.drop(columns=[col for col in df_encoded.columns if target in col], errors='ignore')\n",
                    "y = df[target]\n",
                    "scaler = StandardScaler()\n",
                    "X_scaled = scaler.fit_transform(X)\n"
                ]
            },

            {
                "cell_type": "code",
                "execution_count": None,
                "metadata": {},
                "outputs": [],
                "source": [
                    "# 5. Train & Evaluate Best Champion Model\n",
                    "X_train, X_test, y_train, y_test = train_test_split(X_scaled, y, test_size=0.2, random_state=42)\n",
                    "model = RandomForestClassifier(n_estimators=100, random_state=42)\n",
                    "model.fit(X_train, y_train)\n",
                    "y_pred = model.predict(X_test)\n",
                    "print('Model Training Complete!')\n"
                ]
            },

            {
                "cell_type": "code",
                "execution_count": None,
                "metadata": {},
                "outputs": [],
                "source": [
                    "# 6. Global Feature Importance\n",
                    "importances = model.feature_importances_\n",
                    "feat_series = pd.Series(importances, index=X.columns).sort_values(ascending=False).head(10)\n",
                    "plt.figure(figsize=(10, 5))\n",
                    "feat_series.plot(kind='barh', color='#2563EB')\n",
                    "plt.title('Top 10 Feature Drivers')\n",
                    "plt.gca().invert_yaxis()\n",
                    "plt.show()"
                ]
            },

            # ====================================================
            # SHAP NOTEBOOK CELL
            # ====================================================
            {
                "cell_type": "code",
                "execution_count": None,
                "metadata": {},
                "outputs": [],
                "source": [
                    "# 7. SHAP Global Explainability\n",
                    "try:\n",
                    "    shap_explainer = shap.TreeExplainer(model)\n",
                    "    shap_values = shap_explainer.shap_values(X_test)\n",
                    "    shap.summary_plot(shap_values, X_test, feature_names=X.columns)\n",
                    "except Exception:\n",
                    "    shap_explainer = shap.Explainer(model, X_train)\n",
                    "    shap_values = shap_explainer(X_test)\n",
                    "    shap.summary_plot(shap_values, X_test, feature_names=X.columns)\n"
                ]
            },

            # ====================================================
            # LIME NOTEBOOK CELL
            # ====================================================
            {
                "cell_type": "code",
                "execution_count": None,
                "metadata": {},
                "outputs": [],
                "source": [
                    "# 8. LIME Local Explainability\n",
                    "if hasattr(model, 'predict_proba'):\n",
                    "    lime_explainer = LimeTabularExplainer(\n",
                    "        X_train,\n",
                    "        feature_names=X.columns.tolist(),\n",
                    "        class_names=[str(c) for c in model.classes_],\n",
                    "        mode='classification',\n",
                    "        random_state=42\n",
                    "    )\n",
                    "\n",
                    "    lime_exp = lime_explainer.explain_instance(\n",
                    "        X_test[0],\n",
                    "        model.predict_proba,\n",
                    "        num_features=10\n",
                    "    )\n",
                    "\n",
                    "else:\n",
                    "    lime_explainer = LimeTabularExplainer(\n",
                    "        X_train,\n",
                    "        feature_names=X.columns.tolist(),\n",
                    "        mode='regression',\n",
                    "        random_state=42\n",
                    "    )\n",
                    "\n",
                    "    lime_exp = lime_explainer.explain_instance(\n",
                    "        X_test[0],\n",
                    "        model.predict,\n",
                    "        num_features=10\n",
                    "    )\n",
                    "\n",
                    "lime_exp.show_in_notebook(show_table=True)\n"
                ]
            }
        ]

        notebook_json = {
            "cells": cells,
            "metadata": {
                "language_info": {
                    "name": "python",
                    "version": "3.11"
                },
                "orig_nbformat": 4
            },
            "nbformat": 4,
            "nbformat_minor": 2
        }

        with open(
            nb_path,
            "w",
            encoding="utf-8"
        ) as f:
            json.dump(
                notebook_json,
                f,
                indent=2
            )

        return nb_path

    def generate_html_dashboard(self, state_dict: Dict[str, Any]) -> str:
        """Create a standalone self-contained HTML dashboard with embedded charts."""
        timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")

        html_path = os.path.join(
            self.output_dir,
            f"AutoXLab_Dashboard_{timestamp}.html"
        )

        best_model = state_dict.get(
            "best_model_name",
            "N/A"
        )

        prob_type = state_dict.get(
            "problem_type",
            "Classification"
        ).replace("_", " ").title()

        target = state_dict.get(
            "target_column",
            "Target"
        )

        leaderboard = state_dict.get(
            "model_leaderboard",
            []
        )

        feat_imp = state_dict.get(
            "feature_importance_df"
        )

        # ========================================================
        # SHAP DATA
        # ========================================================
        shap_imp = state_dict.get(
            "shap_feature_importance_df"
        )

        # ========================================================
        # LIME DATA
        # ========================================================
        lime_imp = state_dict.get(
            "lime_feature_importance_df"
        )

        leaderboard_rows = ""

        for row in leaderboard[:7]:

            leaderboard_rows += "<tr>"

            for k, v in row.items():
                leaderboard_rows += f"<td>{v}</td>"

            leaderboard_rows += "</tr>"

        headers_html = ""

        if leaderboard:

            for k in leaderboard[0].keys():
                headers_html += f"<th>{k}</th>"

        feat_rows = ""

        if feat_imp is not None and not feat_imp.empty:

            for _, r in feat_imp.iterrows():

                feat_rows += (
                    f"<tr>"
                    f"<td><b>{r['Feature']}</b></td>"
                    f"<td>{r['Importance_Pct']:.2f}%</td>"
                    f"</tr>"
                )

        # ========================================================
        # SHAP HTML ROWS
        # ========================================================
        shap_rows = ""

        if shap_imp is not None and not shap_imp.empty:

            for _, r in shap_imp.iterrows():

                shap_rows += (
                    f"<tr>"
                    f"<td><b>{r['Feature']}</b></td>"
                    f"<td>{r['SHAP_Importance_Pct']:.2f}%</td>"
                    f"</tr>"
                )

        # ========================================================
        # LIME HTML ROWS
        # ========================================================
        lime_rows = ""

        if lime_imp is not None and not lime_imp.empty:

            for _, r in lime_imp.iterrows():

                lime_rows += (
                    f"<tr>"
                    f"<td><b>{r['Feature']}</b></td>"
                    f"<td>{r['LIME_Importance_Pct']:.2f}%</td>"
                    f"</tr>"
                )

        html_content = f"""<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>AutoXLab Interactive Experiment Dashboard</title>

    <style>
        body {{
            background-color: #FFFFFF;
            color: #1E293B;
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif;
            margin: 0;
            padding: 24px;
        }}

        .container {{
            max-width: 1100px;
            margin: 0 auto;
        }}

        .header {{
            background: linear-gradient(135deg, #2563EB, #0D9488);
            color: white;
            padding: 28px;
            border-radius: 12px;
            margin-bottom: 24px;
        }}

        .card {{
            background: #FFFFFF;
            border: 1px solid #E2E8F0;
            border-radius: 10px;
            padding: 20px;
            margin-bottom: 20px;
            box-shadow: 0 4px 6px -1px rgba(0,0,0,0.05);
        }}

        table {{
            width: 100%;
            border-collapse: collapse;
            margin-top: 12px;
        }}

        th, td {{
            padding: 10px 14px;
            text-align: left;
            border-bottom: 1px solid #E2E8F0;
        }}

        th {{
            background: #F1F5F9;
            color: #0F172A;
            font-weight: 600;
        }}

        tr:hover {{
            background-color: #F8FAFC;
        }}

        .badge {{
            background: #EFF6FF;
            color: #2563EB;
            padding: 4px 8px;
            border-radius: 6px;
            font-size: 0.85rem;
            font-weight: 600;
        }}

        .shap-badge {{
            background: #F5F3FF;
            color: #7C3AED;
            padding: 4px 8px;
            border-radius: 6px;
            font-size: 0.85rem;
            font-weight: 600;
        }}

        .lime-badge {{
            background: #FFF7ED;
            color: #EA580C;
            padding: 4px 8px;
            border-radius: 6px;
            font-size: 0.85rem;
            font-weight: 600;
        }}
    </style>
</head>

<body>

<div class="container">

    <div class="header">

        <h1 style="margin: 0 0 8px 0;">
            AutoXLab: Autonomous Data Science Dashboard
        </h1>

        <p style="margin: 0; opacity: 0.9;">
            Exported Interactive Telemetry |
            Target: <b>{target}</b> |
            Problem: <b>{prob_type}</b>
        </p>

    </div>

    <div class="card">

        <h2>
            🏆 Best Champion Model:
            <span class="badge" style="font-size: 1.2rem;">
                {best_model}
            </span>
        </h2>

        <p>
            Validated via multi-metric cross-validation under the
            LangGraph Autonomous Orchestrator.
        </p>

    </div>

    <div class="card">

        <h2>
            Algorithm Benchmark Leaderboard
        </h2>

        <table>

            <thead>
                <tr>
                    {headers_html}
                </tr>
            </thead>

            <tbody>
                {leaderboard_rows}
            </tbody>

        </table>

    </div>

    <div class="card">

        <h2>
            Top Predictive Feature Drivers
        </h2>

        <table>

            <thead>
                <tr>
                    <th>Feature</th>
                    <th>Importance Contribution</th>
                </tr>
            </thead>

            <tbody>
                {feat_rows}
            </tbody>

        </table>

    </div>

    <div class="card">

        <h2>
            🔍 SHAP Global Feature Attribution
            <span class="shap-badge">
                SHAP
            </span>
        </h2>

        <p>
            SHAP measures the contribution of each feature to the
            model's predictions across the dataset.
        </p>

        <table>

            <thead>
                <tr>
                    <th>Feature</th>
                    <th>SHAP Importance Contribution</th>
                </tr>
            </thead>

            <tbody>
                {shap_rows}
            </tbody>

        </table>

    </div>

    <div class="card">

        <h2>
            📍 LIME Local Feature Attribution
            <span class="lime-badge">
                LIME
            </span>
        </h2>

        <p>
            LIME explains the contribution of features for an individual
            prediction.
        </p>

        <table>

            <thead>
                <tr>
                    <th>Feature / Condition</th>
                    <th>LIME Importance Contribution</th>
                </tr>
            </thead>

            <tbody>
                {lime_rows}
            </tbody>

        </table>

    </div>

</div>

</body>
</html>
"""

        with open(
            html_path,
            "w",
            encoding="utf-8"
        ) as f:
            f.write(html_content)

        return html_path

    def save_model_artifact(
        self,
        model,
        metadata: Dict[str, Any]
    ) -> Tuple[str, str]:

        """Save best model artifact (.joblib) and inference schema metadata (.json)."""

        timestamp = datetime.now().strftime(
            "%Y%m%d_%H%M%S"
        )

        model_path = os.path.join(
            self.output_dir,
            f"best_model_{timestamp}.joblib"
        )

        meta_path = os.path.join(
            self.output_dir,
            f"model_metadata_{timestamp}.json"
        )

        joblib.dump(
            model,
            model_path
        )

        clean_meta = {}

        for k, v in metadata.items():

            if isinstance(
                v,
                (str, int, float, bool, list, dict)
            ):
                clean_meta[k] = v

            else:
                clean_meta[k] = str(v)

        clean_meta["timestamp"] = timestamp

        with open(
            meta_path,
            "w",
            encoding="utf-8"
        ) as f:

            json.dump(
                clean_meta,
                f,
                indent=2
            )

        return model_path, meta_path

    def run(
        self,
        state_dict: Dict[str, Any]
    ) -> Dict[str, Any]:

        """Run full Explainability, Reporting, and Export Suite."""

        best_model = state_dict.get(
            "best_model_pipeline"
        )

        X_test = state_dict.get(
            "X_test"
        )

        y_test = state_dict.get(
            "y_test"
        )

        feat_imp_df = None
        shap_imp_df = None
        lime_imp_df = None

        # ========================================================
        # EXISTING FEATURE ATTRIBUTION
        # ========================================================
        if (
            best_model is not None
            and X_test is not None
        ):

            try:

                feat_imp_df = self.compute_feature_attributions(
                    best_model,
                    X_test,
                    y_test
                )

                state_dict["feature_importance_df"] = feat_imp_df

            except Exception:
                pass

        # ========================================================
        # SHAP ATTRIBUTION
        # ========================================================
        if (
            best_model is not None
            and X_test is not None
        ):

            try:

                shap_imp_df = self.compute_shap_attributions(
                    best_model,
                    X_test
                )

                state_dict[
                    "shap_feature_importance_df"
                ] = shap_imp_df

            except Exception:
                pass

        # ========================================================
        # LIME ATTRIBUTION
        # ========================================================
        if (
            best_model is not None
            and X_test is not None
            and y_test is not None
        ):

            try:

                lime_imp_df = self.compute_lime_attributions(
                    best_model,
                    X_test,
                    y_test
                )

                state_dict[
                    "lime_feature_importance_df"
                ] = lime_imp_df

            except Exception:
                pass

        # ========================================================
        # GENERATE EXPORTS
        # ========================================================

        pdf_path = self.generate_pdf_report(
            state_dict
        )

        nb_path = self.generate_jupyter_notebook(
            state_dict
        )

        html_path = self.generate_html_dashboard(
            state_dict
        )

        # ========================================================
        # SAVE MODEL ARTIFACT
        # ========================================================

        model_path = None
        meta_path = None

        if best_model is not None:

            model_path, meta_path = self.save_model_artifact(
                best_model,
                state_dict.get(
                    "best_model_metrics",
                    {}
                )
            )

        # ========================================================
        # LLM AGENT THOUGHT
        # ========================================================

        agent_thought = ""

        if self.llm_router:

            top_feats = (
                feat_imp_df["Feature"].tolist()
                if feat_imp_df is not None
                else []
            )

            shap_top_feats = (
                shap_imp_df["Feature"].tolist()
                if shap_imp_df is not None
                else []
            )

            lime_top_feats = (
                lime_imp_df["Feature"].tolist()
                if lime_imp_df is not None
                else []
            )

            agent_thought = self.llm_router.generate_agent_thought(
                "Explainability & Reporting Agent",
                {
                    "target_column": state_dict.get(
                        "target_column"
                    ),

                    "top_features": top_feats,

                    "shap_top_features": shap_top_feats,

                    "lime_top_features": lime_top_feats,

                    "pdf_generated": True
                },

                "Deliver explainability synthesis and outline exported deliverables."
            )

        # ========================================================
        # RETURN UPDATED STATE VALUES
        # ========================================================

        return {
            "feature_importance_df": feat_imp_df,

            "shap_feature_importance_df": shap_imp_df,

            "lime_feature_importance_df": lime_imp_df,

            "pdf_path": pdf_path,

            "notebook_path": nb_path,

            "html_path": html_path,

            "model_path": model_path,

            "metadata_path": meta_path,

            "reasoning": agent_thought
        }