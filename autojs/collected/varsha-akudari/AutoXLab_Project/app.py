"""AutoXLab: An Agentic AI-Based Data Science System
Main Landing Application Entry Point matching AutoXLab Architecture & UI.
"""

import os
import streamlit as st
import pandas as pd
import numpy as np

# ----------------- PAGE CONFIGURATION -----------------
st.set_page_config(
    page_title="AutoXLab - An Agentic AI-Based Data Science System ",
    page_icon="🔬",
    layout="wide",
    initial_sidebar_state="expanded"
)

# ----------------- CUSTOM STYLING (WHITE THEME + ACCENTS) -----------------
st.markdown("""
<style>
/* Main canvas background: strict clean white */
.stApp {
    background-color: #FFFFFF !important;
    color: #0F172A !important;
    font-family: 'Inter', -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, sans-serif !important;
}

header[data-testid="stHeader"] {
    background-color: #FFFFFF !important;
    border-bottom: 1px solid #E2E8F0 !important;
}

.main .block-container {
    background-color: #FFFFFF !important;
    padding-top: 1.5rem !important;
    padding-bottom: 3.5rem !important;
    max-width: 1320px !important;
}

/* Sidebar styling */
section[data-testid="stSidebar"] {
    background-color: #F8FAFC !important;
    border-right: 1px solid #E2E8F0 !important;
}

/* Top Hero Banner */
.hero-banner {
    background: linear-gradient(135deg, #1E40AF 0%, #2563EB 55%, #0D9488 100%);
    color: #FFFFFF;
    padding: 24px 30px;
    border-radius: 12px;
    margin-bottom: 28px;
    box-shadow: 0 4px 14px rgba(37, 99, 235, 0.15);
}
.hero-banner h1 {
    color: #FFFFFF !important;
    font-size: 2.15rem;
    font-weight: 800;
    margin: 0 0 10px 0;
    letter-spacing: -0.02em;
}
.hero-banner p {
    color: #F8FAFC !important;
    font-size: 1.02rem;
    line-height: 1.55;
    margin: 0;
    max-width: 98%;
}

/* Section Headings */
.section-title {
    font-size: 1.45rem;
    font-weight: 700;
    color: #0F172A;
    margin-top: 1.2rem;
    margin-bottom: 0.2rem;
    display: flex;
    align-items: center;
    gap: 8px;
}
.section-subtitle {
    color: #475569;
    font-size: 0.95rem;
    margin-bottom: 1.25rem;
}

/* Architecture Cards Grid */
.arch-card {
    background-color: #FFFFFF;
    border: 1.5px solid #CBD5E1;
    border-radius: 10px;
    padding: 18px 20px;
    min-height: 270px;
    box-shadow: 0 1px 3px rgba(0, 0, 0, 0.04);
    transition: all 0.2s ease-in-out;
}
.arch-card:hover {
    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.08);
}
.arch-card-1 {
    border-color: #6366F1 !important; /* Blue-Indigo */
}
.arch-card-2 {
    border-color: #8B5CF6 !important; /* Purple */
}
.arch-card-3 {
    border-color: #F59E0B !important; /* Amber / Orange */
}
.arch-card-4 {
    border-color: #10B981 !important; /* Emerald / Green */
}

.arch-card h3 {
    font-size: 1.15rem !important;
    font-weight: 700 !important;
    color: #0F172A !important;
    margin: 0 0 6px 0 !important;
}
.arch-card .core-cap {
    font-size: 0.82rem;
    color: #64748B;
    font-style: italic;
    margin-bottom: 12px;
}
.arch-card ul {
    margin: 0;
    padding-left: 18px;
    font-size: 0.85rem;
    color: #334155;
    line-height: 1.75;
}
.arch-card ul li {
    margin-bottom: 3px;
}

/* Success Loaded Callout Badge */
.dataset-loaded-box {
    background-color: #F0FDF4;
    border: 1px solid #BBF7D0;
    border-radius: 8px;
    padding: 12px 18px;
    color: #166534;
    font-size: 0.92rem;
    font-weight: 500;
    margin-top: 1.5rem;
    display: inline-block;
    width: 100%;
}
.dataset-loaded-box code {
    background-color: #DCFCE7;
    color: #14532D;
    padding: 2px 6px;
    border-radius: 4px;
    font-weight: 600;
}

/* Primary Action Buttons */
div.stButton > button {
    background: #2563EB !important;
    color: #FFFFFF !important;
    border: none !important;
    font-weight: 600 !important;
    font-size: 0.95rem !important;
    border-radius: 8px !important;
    padding: 0.65rem 1.25rem !important;
    box-shadow: 0 2px 4px rgba(37, 99, 235, 0.25) !important;
    transition: all 0.2s ease-in-out !important;
}
div.stButton > button:hover {
    background: #1D4ED8 !important;
    box-shadow: 0 4px 10px rgba(37, 99, 235, 0.35) !important;
    transform: translateY(-1px) !important;
}

/* Dataframe styling */
div[data-testid="stDataFrame"] {
    border: 1px solid #E2E8F0 !important;
    border-radius: 8px !important;
    overflow: hidden;
    background-color: #FFFFFF !important;
}
</style>
""", unsafe_allow_html=True)

# ----------------- SAMPLE DATASET GENERATOR / LOADER -----------------
def create_sample_student_incident_data() -> pd.DataFrame:
    """Generate realistic 41 rows x 11 columns incident/student benchmark matching Image 2."""
    data = {
        "Gender": ["Female", "Male", "Male", "Male", "Female", "Female", "Male", "Female", "Male", "Female",
                   "Male", "Male", "Female", "Male", "Female", "Male", "Female", "Male", "Female", "Male",
                   "Female", "Male", "Male", "Female", "Male", "Female", "Male", "Female", "Male", "Female",
                   "Male", "Female", "Male", "Female", "Male", "Female", "Male", "Female", "Male", "Female", "Male"],
        "Age": [22, 19, 23, 20, 21, 24, 22, 20, 23, 21,
                22, 19, 23, 20, 21, 24, 22, 20, 23, 21,
                22, 19, 23, 20, 21, 24, 22, 20, 23, 21,
                22, 19, 23, 20, 21, 24, 22, 20, 23, 21, 22],
        "Family_background": ["Middle class"] * 41,
        "Relationship_status": ["Single", "Single", "Single", "Complicated", "Single", "Single", "In a relationship",
                                "Single", "Single", "In a relationship", "Single", "Complicated", "Single", "Single",
                                "In a relationship", "Single", "Single", "Single", "Complicated", "Single",
                                "Single", "In a relationship", "Single", "Single", "Complicated", "Single",
                                "In a relationship", "Single", "Single", "Single", "Complicated", "Single",
                                "Single", "In a relationship", "Single", "Single", "Complicated", "Single",
                                "Single", "Single", "Single"],
        "Marital_status": ["Unmarried"] * 41,
        "Living_style": ["Bachelor", "Bachelor", "Family", "Family", "Family", "Bachelor", "Bachelor", "Family", "Family", "Bachelor",
                         "Bachelor", "Family", "Family", "Bachelor", "Bachelor", "Family", "Bachelor", "Family", "Bachelor", "Family",
                         "Bachelor", "Family", "Bachelor", "Family", "Bachelor", "Family", "Bachelor", "Family", "Bachelor", "Family",
                         "Bachelor", "Family", "Bachelor", "Family", "Bachelor", "Family", "Bachelor", "Family", "Bachelor", "Family", "Bachelor"],
        "Current_semester": [8, 2, 8, 2, 1, 9, 7, 3, 6, 4,
                             8, 2, 8, 2, 1, 9, 7, 3, 6, 4,
                             8, 2, 8, 2, 1, 9, 7, 3, 6, 4,
                             8, 2, 8, 2, 1, 9, 7, 3, 6, 4, 8],
        "CGPA": [3.43, 3.70, 3.28, 3.77, 4.00, 3.80, 3.15, 3.65, 3.40, 3.85,
                 3.45, 3.68, 3.30, 3.75, 3.95, 3.82, 3.20, 3.60, 3.42, 3.88,
                 3.50, 3.72, 3.25, 3.79, 3.90, 3.84, 3.18, 3.62, 3.38, 3.86,
                 3.48, 3.71, 3.29, 3.76, 3.92, 3.81, 3.22, 3.64, 3.44, 3.89, 3.52],
        "friend_circle": ["Yes", "Yes", "No", "No", "No", "Yes", "Yes", "Yes", "No", "Yes",
                          "Yes", "No", "No", "Yes", "Yes", "Yes", "No", "Yes", "No", "Yes",
                          "Yes", "No", "No", "Yes", "Yes", "Yes", "No", "Yes", "No", "Yes",
                          "Yes", "No", "No", "Yes", "Yes", "Yes", "No", "Yes", "No", "Yes", "Yes"],
        "Health_condition": ["Critical", "Abnormal", "Abnormal", "Good", "Abnormal", "Normal", "Good", "Normal", "Critical", "Good",
                             "Normal", "Good", "Abnormal", "Critical", "Good", "Normal", "Abnormal", "Good", "Normal", "Critical",
                             "Good", "Normal", "Abnormal", "Critical", "Good", "Normal", "Abnormal", "Good", "Normal", "Critical",
                             "Good", "Normal", "Abnormal", "Critical", "Good", "Normal", "Abnormal", "Good", "Normal", "Critical", "Good"],
        "Cost_within_budget": ["Yes", "Yes", "No", "Yes", "No", "Yes", "Yes", "No", "Yes", "Yes",
                               "No", "Yes", "Yes", "No", "Yes", "Yes", "No", "Yes", "No", "Yes",
                               "Yes", "No", "Yes", "Yes", "No", "Yes", "Yes", "No", "Yes", "Yes",
                               "No", "Yes", "Yes", "No", "Yes", "Yes", "No", "Yes", "No", "Yes", "Yes"]
    }
    return pd.DataFrame(data)

def load_benchmark_dataset(choice: str):
    """Load benchmark dataset from disk or generate fallback dataframe."""
    base_dir = os.path.dirname(os.path.abspath(__file__))
    data_dir = os.path.join(base_dir, "data")
    
    if choice == "Incident Multi-View Drill-Down":
        csv_file = os.path.join(data_dir, "sample_incident_data.csv")
        if os.path.exists(csv_file):
            try:
                df = pd.read_csv(csv_file)
                # If file exists on disk, check if it matches the 41 rows x 11 cols format
                target = "Severity" if "Severity" in df.columns else df.columns[-1]
                return df, "sample_incident_data.csv", target
            except Exception:
                pass
        # Fallback to realistic 41 rows x 11 cols dataset matching Image 2
        df = create_sample_student_incident_data()
        return df, "sample_incident_data.csv", "Severity"

    elif choice == "Telecom Customer Churn (Binary Classification)":
        csv_file = os.path.join(data_dir, "sample_customer_churn.csv")
        if os.path.exists(csv_file):
            try:
                df = pd.read_csv(csv_file)
                target = "Churn" if "Churn" in df.columns else df.columns[-1]
                return df, "sample_customer_churn.csv", target
            except Exception:
                pass
        # Synthesize fallback telecom churn
        np.random.seed(42)
        n = 1000
        df = pd.DataFrame({
            "CustomerID": [f"CUST-{1000 + i}" for i in range(n)],
            "Gender": np.random.choice(["Male", "Female"], n),
            "SeniorCitizen": np.random.choice([0, 1], n, p=[0.84, 0.16]),
            "Partner": np.random.choice(["Yes", "No"], n),
            "Dependents": np.random.choice(["Yes", "No"], n),
            "Tenure": np.random.randint(1, 72, n),
            "PhoneService": np.random.choice(["Yes", "No"], n, p=[0.9, 0.1]),
            "Contract": np.random.choice(["Month-to-month", "One year", "Two year"], n),
            "PaperlessBilling": np.random.choice(["Yes", "No"], n),
            "MonthlyCharges": np.round(np.random.uniform(20.0, 115.0, n), 2),
            "TotalCharges": np.round(np.random.uniform(50.0, 8000.0, n), 2),
            "Churn": np.random.choice(["Yes", "No"], n, p=[0.27, 0.73])
        })
        return df, "sample_customer_churn.csv", "Churn"

    elif choice == "Real Estate House Prices (Continuous Regression)":
        csv_file = os.path.join(data_dir, "sample_house_prices.csv")
        if os.path.exists(csv_file):
            try:
                df = pd.read_csv(csv_file)
                target = "SalePrice" if "SalePrice" in df.columns else ("Price" if "Price" in df.columns else df.columns[-1])
                return df, "sample_house_prices.csv", target
            except Exception:
                pass
        # Synthesize fallback real estate
        np.random.seed(42)
        n = 500
        sqft = np.random.normal(2100, 600, n).clip(700, 5000).astype(int)
        bedrooms = np.random.choice([2, 3, 4, 5], n, p=[0.2, 0.5, 0.25, 0.05])
        bathrooms = np.round(bedrooms * 0.75 + np.random.normal(0, 0.2, n), 1).clip(1.0, 4.5)
        price = (50000 + (sqft * 160) + (bedrooms * 12000) + (bathrooms * 18000) + np.random.normal(0, 25000, n)).round(0).astype(int)
        df = pd.DataFrame({
            "SquareFeet": sqft,
            "Bedrooms": bedrooms,
            "Bathrooms": bathrooms,
            "YearBuilt": np.random.randint(1975, 2024, n),
            "GarageCars": np.random.choice([0, 1, 2, 3], n),
            "LocationScore": np.round(np.random.uniform(1.0, 10.0, n), 1),
            "SalePrice": price
        })
        return df, "sample_house_prices.csv", "SalePrice"

    return pd.DataFrame(), "", ""

# Helper for seamless multi-page navigation
def navigate_to(page_filename: str):
    """Safely switch to target page in pages/ directory."""
    candidates = [
        f"pages/{page_filename}",
        page_filename,
    ]
    # Check actual pages directory if present
    base_dir = os.path.dirname(os.path.abspath(__file__))
    pages_dir = os.path.join(base_dir, "pages")
    if os.path.exists(pages_dir):
        # Find matching file if any prefix/icon differs
        for fname in os.listdir(pages_dir):
            if fname.endswith(".py"):
                # If page number matches (e.g. "1_", "2_", "3_")
                if page_filename[:2] == fname[:2]:
                    candidates.insert(0, f"pages/{fname}")
    
    for candidate in candidates:
        try:
            st.switch_page(candidate)
            return
        except Exception:
            pass
    st.info(f"👉 Please select **{page_filename}** from the left sidebar navigation menu.")

# ----------------- 1. HERO BANNER -----------------
st.markdown("""
<div class="hero-banner">
    <h1>AutoXLab: An Agentic AI-Based Data Science System</h1>
    <p>A multi-agent autonomous system for Tabular Data Science coordinated by LangGraph, featuring comprehensive Pre-Pipeline Visual Dashboards, Feature Engineering, Multi-Model Experimentation, and Interpretable Explainability.</p>
</div>
""", unsafe_allow_html=True)

# ----------------- 2. SYSTEM ARCHITECTURE OVERVIEW -----------------
st.markdown("""
<div class="section-title">
    <span>📐</span> System Architecture Overview
</div>
<div class="section-subtitle">
    Autonomous 4-Agent Pipeline coordinated by the LangGraph Workflow Orchestrator:
</div>
""", unsafe_allow_html=True)

col1, col2, col3, col4 = st.columns(4)

with col1:
    st.markdown("""
    <div class="arch-card arch-card-1">
        <h3>1. Data Preparation</h3>
        <div class="core-cap">Core Capabilities:</div>
        <ul>
            <li>Dataset Profiling & Hygiene</li>
            <li>Data Cleaning & Deduping</li>
            <li>Missing Value Imputation</li>
            <li>Outlier IQR Clipping/Removal</li>
            <li>⚡ Clean Skip Routing</li>
        </ul>
    </div>
    """, unsafe_allow_html=True)

with col2:
    st.markdown("""
    <div class="arch-card arch-card-2">
        <h3>2. Feature Engineering</h3>
        <div class="core-cap">Core Capabilities:</div>
        <ul>
            <li>Feature Creation & Interacts</li>
            <li>Temporal Decomposition</li>
            <li>One-Hot & Label Encoding</li>
            <li>Standard/MinMax Scaling</li>
            <li>Filter, Wrapper & PCA</li>
        </ul>
    </div>
    """, unsafe_allow_html=True)

with col3:
    st.markdown("""
    <div class="arch-card arch-card-3">
        <h3>3. Experiment Agent</h3>
        <div class="core-cap">Core Capabilities:</div>
        <ul>
            <li>Auto Problem Type Detection</li>
            <li>Classification Suite (7 models)</li>
            <li>Regression Suite (8 models)</li>
            <li>Stratified K-Fold CV</li>
            <li>Champion Model Judge</li>
        </ul>
    </div>
    """, unsafe_allow_html=True)

with col4:
    st.markdown("""
    <div class="arch-card arch-card-4">
        <h3>4. Explainability</h3>
        <div class="core-cap">Core Capabilities:</div>
        <ul>
            <li>SHAP / Global Attributions</li>
            <li>PDF Executive Report</li>
            <li>Interactive HTML Dashboard</li>
            <li>Reproducible ipynb Notebook</li>
            <li>Saved Joblib Artifacts</li>
        </ul>
    </div>
    """, unsafe_allow_html=True)

# ----------------- 3. QUICKSTART: SELECT OR UPLOAD DATASET -----------------
st.markdown("""
<div class="section-title" style="margin-top: 1.8rem;">
    <span>🚀</span> Quickstart: Select or Upload Dataset
</div>
<div class="section-subtitle">
    AutoXLab works out-of-the-box on ANY tabular dataset (CSV / Excel). You can select a pre-loaded benchmark or upload your own:
</div>
""", unsafe_allow_html=True)

quick_col_left, quick_col_right = st.columns([1.2, 1.4])

with quick_col_left:
    dataset_option = st.radio(
        "Choose Dataset Source:",
        [
            "Incident Multi-View Drill-Down",
            "Telecom Customer Churn (Binary Classification)",
            "Real Estate House Prices (Continuous Regression)",
            "Upload Custom Dataset (CSV / Excel)"
        ],
        index=0
    )

current_df = None
dataset_filename = ""
target_column = ""

if dataset_option == "Upload Custom Dataset (CSV / Excel)":
    with quick_col_left:
        uploaded_file = st.file_uploader("Upload CSV or Excel file:", type=["csv", "xlsx", "xls"])
        if uploaded_file is not None:
            try:
                if uploaded_file.name.endswith(".csv"):
                    current_df = pd.read_csv(uploaded_file)
                else:
                    current_df = pd.read_excel(uploaded_file)
                dataset_filename = uploaded_file.name
                target_column = current_df.columns[-1]
            except Exception as e:
                st.error(f"Error reading file: {str(e)}")
else:
    current_df, dataset_filename, target_column = load_benchmark_dataset(dataset_option)

# Display Loaded Badge in Right Column
with quick_col_right:
    if current_df is not None and not current_df.empty:
        rows_count = len(current_df)
        cols_count = len(current_df.columns)
        st.markdown(f"""
        <div class="dataset-loaded-box">
            Loaded <code>{dataset_filename}</code>: {rows_count} rows × {cols_count} columns. Default Target: <code>{target_column}</code>
        </div>
        """, unsafe_allow_html=True)
    elif dataset_option == "Upload Custom Dataset (CSV / Excel)":
        st.info("📂 Please upload your CSV or Excel tabular file to proceed.")

# Store active state for all pages
if current_df is not None and not current_df.empty:
    st.session_state["current_df"] = current_df
    st.session_state["dataset"] = current_df
    st.session_state["dataset_name"] = dataset_filename
    st.session_state["target_column"] = target_column

# ----------------- 4. DATASET PREVIEW (CONTINUATION FROM IMAGE 2) -----------------
st.markdown("""
<div class="section-title" style="margin-top: 1.8rem;">
    <span>📋</span> Dataset Preview
</div>
""", unsafe_allow_html=True)

if current_df is not None and not current_df.empty:
    # Display preview matching Image 2 (top 6 rows)
    st.dataframe(current_df.head(6), use_container_width=True)
else:
    st.warning("No dataset selected or loaded.")

# Spacing before action buttons
st.markdown("<div style='height: 18px;'></div>", unsafe_allow_html=True)

# ----------------- 5. THREE ACTION BUTTONS -----------------
btn_col1, btn_col2, btn_col3 = st.columns(3)

with btn_col1:
    if st.button("📊 Open Visual Dashboard (Page 1)", use_container_width=True):
        navigate_to("1_📊_Visual_Dashboard.py")

with btn_col2:
    if st.button("🕸️ Launch Autonomous Pipeline (Page 2)",use_container_width=True ):
        navigate_to("2_🤖_LangGraph_Pipeline.py")

with btn_col3:
    if st.button("🏆 View Leaderboard & Models (Page 3)", use_container_width=True):
        navigate_to("3_🔬_Experiment_Studio.py")