
"""
AutoXLab - Page 4: Explainability & Artifact Export Center.
Provides SHAP and LIME feature attribution visualizations and one-click
downloads for PDF Report, Jupyter Notebook, HTML Dashboard, and Model Artifacts.
"""

import os
import streamlit as st
import pandas as pd
import plotly.express as px

from components.ui_styles import inject_custom_styles
from components.visualizations import apply_white_theme
from components.export_helpers import get_file_bytes, get_file_size_str


st.set_page_config(
    page_title="Explainability & Export Center - AutoXLab",
    page_icon="🧠",
    layout="wide",
    initial_sidebar_state="expanded"
)

inject_custom_styles()

st.markdown("""
<div class="hero-banner">
    <h1>🧠 Explainability & Export Center</h1>
    <p>Interpretable ML using SHAP and LIME, with publication-ready
    multi-format artifact downloads.</p>
</div>
""", unsafe_allow_html=True)


# ============================================================
# 1. PIPELINE STATE
# ============================================================

pipe_state = st.session_state.get("pipeline_state", {})

pdf_path = pipe_state.get("exported_pdf_path")

feat_imp = pipe_state.get("feature_importance_df")
shap_imp = pipe_state.get("shap_feature_importance_df")
lime_imp = pipe_state.get("lime_feature_importance_df")


# ============================================================
# 1.1 SHAP DEBUGGING INFORMATION
# ============================================================

with st.expander("🔧 SHAP Debugging Information"):

    st.write("**Pipeline state keys:**")
    st.write(list(pipe_state.keys()))

    st.write("**SHAP data type:**")
    st.write(type(shap_imp).__name__)

    st.write("**SHAP data value:**")
    st.write(shap_imp)

    if isinstance(shap_imp, pd.DataFrame):

        st.write("**SHAP DataFrame shape:**")
        st.write(shap_imp.shape)

        st.write("**SHAP DataFrame columns:**")
        st.write(shap_imp.columns.tolist())

        st.write("**Is SHAP DataFrame empty?**")
        st.write(shap_imp.empty)

    elif shap_imp is None:

        st.warning(
            "shap_feature_importance_df is None. "
            "The SHAP result may not have been returned by "
            "the Explainability Agent or transferred through LangGraph."
        )

    else:

        st.warning(
            "SHAP data is not a pandas DataFrame. "
            "Check the Explainability Agent output format."
        )


# ============================================================
# 1.2 CHECK WHETHER RESULTS EXIST
# ============================================================

if (
    not pdf_path
    and feat_imp is None
    and shap_imp is None
    and lime_imp is None
):
    st.info(
        "ℹ️ Explainability artifacts have not been generated yet. "
        "Please run the Explainability Agent on "
        "**Page 2 (LangGraph Pipeline)**."
    )
    st.stop()


# ============================================================
# 2. SHAP GLOBAL FEATURE ATTRIBUTION
# ============================================================

st.markdown("### 🔍 SHAP Global Feature Attribution")

st.markdown("""
SHAP (SHapley Additive exPlanations) measures how much each feature
contributes to the model's predictions across the dataset.
""")

if (
    isinstance(shap_imp, pd.DataFrame)
    and not shap_imp.empty
    and {"Feature", "SHAP_Importance_Pct"}.issubset(shap_imp.columns)
):

    col_shap_plot, col_shap_table = st.columns([1.5, 1])

    with col_shap_plot:

        fig_shap = px.bar(
            shap_imp,
            x="SHAP_Importance_Pct",
            y="Feature",
            orientation="h",
            title="SHAP Feature Contribution (%)",
            color="SHAP_Importance_Pct",
            color_continuous_scale="Purples"
        )

        fig_shap.update_layout(
            yaxis=dict(autorange="reversed"),
            xaxis_title="Mean Absolute SHAP Contribution (%)",
            yaxis_title="Feature",
            template="plotly_white"
        )

        st.plotly_chart(
            apply_white_theme(fig_shap),
            use_container_width=True
        )

    with col_shap_table:

        st.markdown("#### SHAP Feature Ranking")

        st.dataframe(
            shap_imp,
            use_container_width=True,
            hide_index=True
        )

elif isinstance(shap_imp, pd.DataFrame) and shap_imp.empty:

    st.warning(
        "SHAP DataFrame exists, but it contains no rows. "
        "The Explainability Agent may have failed to calculate SHAP values."
    )

elif isinstance(shap_imp, pd.DataFrame):

    st.error(
        "SHAP DataFrame is available, but the expected columns "
        "'Feature' and 'SHAP_Importance_Pct' are missing."
    )

    st.write("Available columns:", shap_imp.columns.tolist())

else:

    st.info(
        "SHAP attribution is unavailable. "
        "Check the SHAP debugging information above."
    )


st.markdown(
    "<hr style='margin: 25px 0;'>",
    unsafe_allow_html=True
)


# ============================================================
# 3. LIME LOCAL FEATURE ATTRIBUTION
# ============================================================

st.markdown("### 📍 LIME Local Feature Attribution")

st.markdown("""
LIME (Local Interpretable Model-agnostic Explanations) explains
why the model produced a particular prediction for an individual
observation. The current agent explains the first available test sample.
""")

if (
    isinstance(lime_imp, pd.DataFrame)
    and not lime_imp.empty
    and {
        "Feature",
        "LIME_Weight",
        "LIME_Importance_Pct"
    }.issubset(lime_imp.columns)
):

    col_lime_plot, col_lime_table = st.columns([1.5, 1])

    with col_lime_plot:

        fig_lime = px.bar(
            lime_imp,
            x="LIME_Importance_Pct",
            y="Feature",
            orientation="h",
            title="LIME Local Feature Contribution (%)",
            color="LIME_Weight",
            color_continuous_scale="RdBu_r",
            hover_data={
                "LIME_Weight": ":.4f",
                "LIME_Importance_Pct": ":.2f"
            }
        )

        fig_lime.update_layout(
            yaxis=dict(autorange="reversed"),
            xaxis_title="Absolute Contribution (%)",
            yaxis_title="Feature / Condition",
            template="plotly_white"
        )

        st.plotly_chart(
            apply_white_theme(fig_lime),
            use_container_width=True
        )

    with col_lime_table:

        st.markdown("#### LIME Feature Ranking")

        st.dataframe(
            lime_imp,
            use_container_width=True,
            hide_index=True
        )

    st.caption(
        "Positive LIME weights support the explained prediction, "
        "while negative weights oppose it. Importance percentages "
        "represent absolute contribution magnitude."
    )

elif isinstance(lime_imp, pd.DataFrame) and lime_imp.empty:

    st.info(
        "LIME attribution is unavailable because the LIME DataFrame is empty."
    )

elif isinstance(lime_imp, pd.DataFrame):

    st.warning(
        "LIME data is available, but the expected columns are missing. "
        f"Available columns: {lime_imp.columns.tolist()}"
    )

else:

    st.info(
        "LIME attribution is unavailable. "
        "Check whether the Explainability Agent generated "
        "lime_feature_importance_df."
    )


st.markdown(
    "<hr style='margin: 25px 0;'>",
    unsafe_allow_html=True
)


# ============================================================
# 4. MULTI-FORMAT ARTIFACT DOWNLOAD CENTER
# ============================================================

st.markdown("### 📦 Artifact Download Center")

st.markdown(
    "Download autonomous outputs for stakeholder presentations, "
    "compliance audits, or production deployment."
)

c_card1, c_card2, c_card3, c_card4 = st.columns(4)


# ------------------------------------------------------------
# 4.1 PDF REPORT
# ------------------------------------------------------------

with c_card1:

    pdf_p = pipe_state.get("exported_pdf_path")

    pdf_bytes = get_file_bytes(pdf_p) if pdf_p else None

    pdf_size = (
        get_file_size_str(pdf_p)
        if pdf_p
        else "N/A"
    )

    st.markdown(f"""
    <div class="metric-card" style="border-top: 4px solid #2563EB;">
        <div class="metric-title">📄 PDF Executive Report</div>
        <div style="font-size: 1.1rem; font-weight: 700;
        margin: 8px 0; color: #1E293B;">Publication Ready</div>
        <div style="font-size: 0.8rem; color: #64748B;
        margin-bottom: 12px;">Size: {pdf_size}</div>
    </div>
    """, unsafe_allow_html=True)

    if pdf_bytes:

        st.download_button(
            label="⬇️ Download PDF",
            data=pdf_bytes,
            file_name=os.path.basename(pdf_p),
            mime="application/pdf",
            use_container_width=True
        )

    else:

        st.caption("PDF generating...")


# ------------------------------------------------------------
# 4.2 JUPYTER NOTEBOOK
# ------------------------------------------------------------

with c_card2:

    nb_p = pipe_state.get("exported_notebook_path")

    nb_bytes = get_file_bytes(nb_p) if nb_p else None

    nb_size = (
        get_file_size_str(nb_p)
        if nb_p
        else "N/A"
    )

    st.markdown(f"""
    <div class="metric-card" style="border-top: 4px solid #F59E0B;">
        <div class="metric-title">📓 Executable Notebook</div>
        <div style="font-size: 1.1rem; font-weight: 700;
        margin: 8px 0; color: #1E293B;">.ipynb Format</div>
        <div style="font-size: 0.8rem; color: #64748B;
        margin-bottom: 12px;">Size: {nb_size}</div>
    </div>
    """, unsafe_allow_html=True)

    if nb_bytes:

        st.download_button(
            label="⬇️ Download Notebook",
            data=nb_bytes,
            file_name=os.path.basename(nb_p),
            mime="application/x-ipynb+json",
            use_container_width=True
        )

    else:

        st.caption("Notebook generating...")


# ------------------------------------------------------------
# 4.3 INTERACTIVE HTML DASHBOARD
# ------------------------------------------------------------

with c_card3:

    html_p = pipe_state.get("exported_html_path")

    html_bytes = get_file_bytes(html_p) if html_p else None

    html_size = (
        get_file_size_str(html_p)
        if html_p
        else "N/A"
    )

    st.markdown(f"""
    <div class="metric-card" style="border-top: 4px solid #0D9488;">
        <div class="metric-title">🌐 Interactive Dashboard</div>
        <div style="font-size: 1.1rem; font-weight: 700;
        margin: 8px 0; color: #1E293B;">Self-Contained HTML</div>
        <div style="font-size: 0.8rem; color: #64748B;
        margin-bottom: 12px;">Size: {html_size}</div>
    </div>
    """, unsafe_allow_html=True)

    if html_bytes:

        st.download_button(
            label="⬇️ Download HTML",
            data=html_bytes,
            file_name=os.path.basename(html_p),
            mime="text/html",
            use_container_width=True
        )

    else:

        st.caption("Dashboard generating...")


# ------------------------------------------------------------
# 4.4 MODEL ARTIFACT
# ------------------------------------------------------------

with c_card4:

    model_p = pipe_state.get("exported_model_path")

    model_bytes = get_file_bytes(model_p) if model_p else None

    model_size = (
        get_file_size_str(model_p)
        if model_p
        else "N/A"
    )

    st.markdown(f"""
    <div class="metric-card" style="border-top: 4px solid #8B5CF6;">
        <div class="metric-title">💾 Champion Model Artifact</div>
        <div style="font-size: 1.1rem; font-weight: 700;
        margin: 8px 0; color: #1E293B;">.joblib Weights</div>
        <div style="font-size: 0.8rem; color: #64748B;
        margin-bottom: 12px;">Size: {model_size}</div>
    </div>
    """, unsafe_allow_html=True)

    if model_bytes:

        st.download_button(
            label="⬇️ Download Model",
            data=model_bytes,
            file_name=os.path.basename(model_p),
            mime="application/octet-stream",
            use_container_width=True
        )

    else:

        st.caption("Model saving...")


# ============================================================
# 5. PREVIEW GENERATED NOTEBOOK
# ============================================================

st.markdown("<br>", unsafe_allow_html=True)

nb_path = pipe_state.get("exported_notebook_path")

if nb_path and os.path.exists(nb_path):

    with st.expander("👁️ Preview Generated Jupyter Notebook Code"):

        with open(
            nb_path,
            "r",
            encoding="utf-8"
        ) as f:

            st.code(
                f.read(),
                language="json"
            )

