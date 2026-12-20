
"""
AutoXLab - Page 3: Experiment Studio & Model Benchmark Leaderboard.
Deep-dive diagnostics, comparative algorithm charts, confusion matrix, ROC curves,
and residual analysis for the champion model.
"""

import os
import streamlit as st
import pandas as pd
import numpy as np
import plotly.express as px
import plotly.graph_objects as go

from components.ui_styles import inject_custom_styles
from components.visualizations import apply_white_theme

st.set_page_config(
    page_title="Experiment Studio - AutoXLab",
    page_icon="🔬",
    layout="wide",
    initial_sidebar_state="expanded"
)

inject_custom_styles()

st.markdown("""
<div class="hero-banner">
    <h1>🔬 Experiment Studio & Model Leaderboard</h1>
    <p>Comprehensive benchmarking of candidate classification and regression models with diagnostic metrics and ROC curves.</p>
</div>
""", unsafe_allow_html=True)

pipe_state = st.session_state.get("pipeline_state", {})
leaderboard = pipe_state.get("model_leaderboard", [])

if not leaderboard:
    st.info("ℹ️ No model experiments have been executed yet. Run the Experiment Agent on **Page 2 (LangGraph Pipeline)** to generate benchmark models.")
    st.stop()

best_name = pipe_state.get("best_model_name", "N/A")
best_metrics = pipe_state.get("best_model_metrics", {})
prob_type = pipe_state.get("problem_type", "classification")
is_class = "class" in str(prob_type).lower()

# Champion Model Metric Cards
st.markdown(f"### 🏆 Champion Model: `{best_name}`")
m_cols = st.columns(4)

if is_class:
    with m_cols[0]:
        st.markdown(f"""
        <div class="metric-card">
            <div class="metric-title">F1-Score (Weighted)</div>
            <div class="metric-value">{best_metrics.get('F1-Score', 0.0):.4f}</div>
            <div class="metric-sub">Harmonic mean</div>
        </div>
        """, unsafe_allow_html=True)
    with m_cols[1]:
        st.markdown(f"""
        <div class="metric-card">
            <div class="metric-title">Accuracy</div>
            <div class="metric-value">{best_metrics.get('Accuracy', 0.0):.4f}</div>
            <div class="metric-sub">Test set holdout</div>
        </div>
        """, unsafe_allow_html=True)
    with m_cols[2]:
        st.markdown(f"""
        <div class="metric-card">
            <div class="metric-title">ROC-AUC</div>
            <div class="metric-value">{best_metrics.get('ROC-AUC', 0.0):.4f}</div>
            <div class="metric-sub">Separability curve</div>
        </div>
        """, unsafe_allow_html=True)
    with m_cols[3]:
        st.markdown(f"""
        <div class="metric-card">
            <div class="metric-title">CV Mean Accuracy</div>
            <div class="metric-value">{best_metrics.get('CV Mean Acc', 0.0):.4f}</div>
            <div class="metric-sub">± {best_metrics.get('CV Std', 0.0):.4f} standard dev</div>
        </div>
        """, unsafe_allow_html=True)
else:
    with m_cols[0]:
        st.markdown(f"""
        <div class="metric-card">
            <div class="metric-title">R² Score</div>
            <div class="metric-value">{best_metrics.get('R² Score', 0.0):.4f}</div>
            <div class="metric-sub">Variance explained</div>
        </div>
        """, unsafe_allow_html=True)
    with m_cols[1]:
        st.markdown(f"""
        <div class="metric-card">
            <div class="metric-title">RMSE</div>
            <div class="metric-value">{best_metrics.get('RMSE', 0.0):,.2f}</div>
            <div class="metric-sub">Root mean square error</div>
        </div>
        """, unsafe_allow_html=True)
    with m_cols[2]:
        st.markdown(f"""
        <div class="metric-card">
            <div class="metric-title">MAE</div>
            <div class="metric-value">{best_metrics.get('MAE', 0.0):,.2f}</div>
            <div class="metric-sub">Mean absolute deviation</div>
        </div>
        """, unsafe_allow_html=True)
    with m_cols[3]:
        st.markdown(f"""
        <div class="metric-card">
            <div class="metric-title">CV Mean R²</div>
            <div class="metric-value">{best_metrics.get('CV Mean R²', 0.0):.4f}</div>
            <div class="metric-sub">± {best_metrics.get('CV Std', 0.0):.4f} standard dev</div>
        </div>
        """, unsafe_allow_html=True)

st.markdown("<br>", unsafe_allow_html=True)

# Leaderboard Table
st.markdown("### 📊 Algorithm Benchmark Leaderboard")
df_lead = pd.DataFrame(leaderboard)
st.dataframe(df_lead, use_container_width=True)

st.markdown("<br>", unsafe_allow_html=True)

# Comparative Charts
col_ch1, col_ch2 = st.columns([1.2, 1])

with col_ch1:
    st.markdown("### 📈 Multi-Algorithm Metric Comparison")
    if is_class:
        fig_comp = px.bar(
            df_lead, x="Model", y=["Accuracy", "F1-Score", "Precision", "Recall"],
            barmode="group",
            title="Algorithm Comparison across Classification Metrics",
            color_discrete_sequence=["#2563EB", "#0D9488", "#F59E0B", "#8B5CF6"]
        )
    else:
        fig_comp = px.bar(
            df_lead, x="Model", y=["R² Score", "CV Mean R²"],
            barmode="group",
            title="Algorithm Comparison across R² Metrics",
            color_discrete_sequence=["#2563EB", "#0D9488"]
        )
    st.plotly_chart(apply_white_theme(fig_comp), use_container_width=True)

with col_ch2:
    st.markdown("### 🎯 Model Error / Stability")
    if is_class:
        fig_cv = px.bar(
            df_lead, x="Model", y="CV Mean Acc", error_y="CV Std",
            title="Cross-Validation Accuracy with Uncertainty Interval (± Std)",
            color_discrete_sequence=["#2563EB"]
        )
    else:
        fig_cv = px.bar(
            df_lead, x="Model", y="RMSE",
            title="Root Mean Squared Error (Lower is Better)",
            color_discrete_sequence=["#EF4444"]
        )
    st.plotly_chart(apply_white_theme(fig_cv), use_container_width=True)

st.markdown("<br>", unsafe_allow_html=True)

# Deep Dive Model Diagnostics
st.markdown("### 🔬 Champion Model Deep-Dive Diagnostics")
diag_col1, diag_col2 = st.columns(2)

if is_class:
    cm_data = pipe_state.get("confusion_matrix_data")
    if cm_data:
        with diag_col1:
            st.markdown("#### Confusion Matrix")
            cm_mat = np.array(cm_data["matrix"])
            labels = cm_data["labels"]
            fig_cm = px.imshow(
                cm_mat,
                x=labels, y=labels,
                text_auto=True,
                labels=dict(x="Predicted Class", y="Actual True Class", color="Count"),
                color_continuous_scale="Blues",
                title=f"Confusion Matrix: {best_name}"
            )
            st.plotly_chart(apply_white_theme(fig_cm), use_container_width=True)


    

# ROC Curve - Binary and Multiclass Classification
roc_data = pipe_state.get("roc_curve_data")

if roc_data and roc_data.get("available", True):

    with diag_col2:
        st.markdown("#### Receiver Operating Characteristic (ROC) Curve")

        fig_roc = go.Figure()

        if roc_data.get("type") == "binary":

            auc_value = roc_data.get(
                "auc",
                best_metrics.get("ROC-AUC", 0.0)
            )

            fig_roc.add_trace(go.Scatter(
                x=roc_data["fpr"],
                y=roc_data["tpr"],
                mode="lines",
                name=f"ROC Curve (AUC = {auc_value:.3f})",
                line=dict(color="#2563EB", width=2.5)
            ))

        else:
            # Individual class ROC curves
            class_colors = [
                "#EF4444",
                "#0D9488",
                "#8B5CF6",
                "#F59E0B",
                "#EC4899",
                "#0891B2"
            ]

            for i, (class_name, curve) in enumerate(
                roc_data.get("class_curves", {}).items()
            ):
                fig_roc.add_trace(go.Scatter(
                    x=curve["fpr"],
                    y=curve["tpr"],
                    mode="lines",
                    name=f"Class {class_name} (AUC = {curve['auc']:.3f})",
                    line=dict(
                        color=class_colors[i % len(class_colors)],
                        width=2
                    )
                ))

            # Micro-average ROC
            micro_curve = roc_data.get("micro_curve")

            if micro_curve:
                fig_roc.add_trace(go.Scatter(
                    x=micro_curve["fpr"],
                    y=micro_curve["tpr"],
                    mode="lines",
                    name=f"Micro-average (AUC = {micro_curve['auc']:.3f})",
                    line=dict(color="#111827", width=2.5)
                ))

            # Macro-average ROC
            macro_curve = roc_data.get("macro_curve")

            if macro_curve:
                fig_roc.add_trace(go.Scatter(
                    x=macro_curve["fpr"],
                    y=macro_curve["tpr"],
                    mode="lines",
                    name=f"Macro-average (AUC = {macro_curve['auc']:.3f})",
                    line=dict(color="#F59E0B", width=2.5)
                ))

        # Random classifier reference line
        fig_roc.add_trace(go.Scatter(
            x=[0, 1],
            y=[0, 1],
            mode="lines",
            name="Random Classifier (AUC = 0.500)",
            line=dict(color="#94A3B8", width=2, dash="dash")
        ))

        fig_roc.update_layout(
            title=f"ROC Curve - {best_name}",
            xaxis_title="False Positive Rate",
            yaxis_title="True Positive Rate",
            xaxis=dict(range=[0, 1], showgrid=True),
            yaxis=dict(range=[0, 1], showgrid=True),
            template="plotly_white",
            hovermode="closest",
            legend=dict(
                orientation="h",
                yanchor="top",
                y=-0.3,
                xanchor="center",
                x=0.5
            ),
            margin=dict(b=130)
        )

        st.plotly_chart(
            apply_white_theme(fig_roc),
            use_container_width=True
        )

        # AUC Summary
        st.markdown("#### 📊 ROC-AUC Summary")

        if roc_data.get("type") == "binary":

            st.metric(
                "Binary ROC-AUC",
                f"{roc_data.get('auc', 0.0):.4f}"
            )

        else:
            auc_col1, auc_col2 = st.columns(2)

            micro_curve = roc_data.get("micro_curve", {})
            macro_curve = roc_data.get("macro_curve", {})

            with auc_col1:
                st.metric(
                    "Micro-average AUC",
                    f"{micro_curve.get('auc', 0.0):.4f}"
                )

            with auc_col2:
                st.metric(
                    "Macro-average AUC",
                    f"{macro_curve.get('auc', 0.0):.4f}"
                )

else:
    with diag_col2:
        error_message = (
            roc_data.get("error", "ROC curve generation failed.")
            if roc_data else
            "ROC curve data is unavailable. Please check ROC generation in the Experiment Agent."
        )
        st.warning(error_message)


# Strategic Recommendation Section
st.markdown("### 💡 Autonomous Strategic Recommendation")
rec_text = pipe_state.get("recommendation_report", "")
if rec_text:
    st.markdown(f"""
    <div class="callout-info">
        {rec_text}
    </div>
    """, unsafe_allow_html=True)
else:
    st.info("Recommendations will be generated when the pipeline finishes running.")
