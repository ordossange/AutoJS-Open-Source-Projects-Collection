# AutoXLab: Autonomous Data Science Experiment Agent

An end-to-end autonomous tabular data science framework orchestrated by **LangGraph**. Designed to automate the end-to-end responsibilities of a senior data scientist: exploratory multi-view dashboards, data hygiene auditing, feature engineering, multi-algorithm cross-validation benchmarking, and interpretability reporting.

---

## 🏛️ Architecture Overview

The system mirrors the **AutoXLab Autonomous Data Science Pipeline** architecture:

```mermaid
flowchart TD
    Dataset["User Dataset (CSV / Excel / API)"]
    Orch["LangGraph Workflow Orchestrator (Controls Execution & State Transfers)"]
    
    subgraph Pipeline ["AUTONOMOUS DATA SCIENCE PIPELINE"]
        Agent1["1. Data Preparation Agent
        • Dataset Profiling & Hygiene
        • Missing Value Imputation
        • Outlier IQR Bounds Treatment
        • ⚡ Clean Data Skip Logic"]
        
        Agent2["2. Feature Engineering & Selection Agent
        • Feature Creation & Interacts
        • Categorical Encoding (One-Hot / Label)
        • Feature Scaling (Standard / MinMax / Robust)
        • Selection (Filter / Wrapper / Embedded)
        • Dimensionality Reduction (PCA)"]
        
        Agent3["3. Experiment Agent
        • Problem Type Detection (Class / Reg)
        • Candidate Model Training Suite (7-8 models)
        • Stratified / K-Fold Cross-Validation
        • Benchmark Leaderboard & Best Model Judge
        • Autonomous LLM Recommendations"]
        
        Agent4["4. Explainability & Reporting Agent
        • SHAP / Global Feature Attributions
        • PDF Executive Report Generation
        • Standalone Interactive HTML Dashboard
        • Executable Jupyter Notebook Export (.ipynb)
        • Serialized Model Weights (.joblib)"]
    end
    
    HumanGate{"Human Approval Gates (Optional Review Step)"}
    
    Dataset --> Orch
    Orch --> Agent1
    Agent1 -- "If Clean (0 Nulls, 0 Dups)" --> Agent2
    Agent1 -- "If Dirty" --> HumanGate --> Agent2
    Agent2 --> HumanGate --> Agent3
    Agent3 --> HumanGate --> Agent4
```

---

## 🌟 Key Features

1. **Pre-Pipeline Exploratory Dashboard (Page 1)**:
   - **Synchronized Multi-View Incident Dashboard**: Directly replicates the drill-down views (*Incidents by Category & Severity, Contributing Cause Donut, Root Cause Pie, Trends over Time & Status, Severity Distribution, and Facilities*).
   - **Dynamic Custom Chart Studio**: Interactive feature selector providing full freedom to choose **X-Axis**, **Y-Axis**, **Color Dimension**, and **Chart Types** (*Scatter, Bar, Line, Box, Histogram, Violin, Density Contour*) for **ANY** dataset!
   - **Automated EDA**: Pearson correlation matrix heatmaps, boxplot outlier discovery, and frequency histograms.

2. **Autonomous Agent Pipeline (Page 2)**:
   - **Data Preparation Agent**: Auto-detects missing values, duplicates, and outliers. **Intelligent Skip Logic**: If dataset is already clean, it automatically bypasses data cleaning to preserve raw signals and routes execution straight to Feature Engineering!
   - **Feature Engineering Agent**: Synthesizes polynomial interactions, date/time decomposition, one-hot/label encoding, scaling, and multi-method selection (Filter, Wrapper, Embedded/Tree, PCA).
   - **Experiment Agent**: Auto-identifies Classification vs Regression, trains comprehensive algorithm suites (Random Forest, Gradient Boosting, Extra Trees, Logistic/Ridge/Lasso, SVC/SVR, KNN, Decision Trees), and computes multi-metric leaderboards.
   - **Explainability Agent**: Computes SHAP global feature importances, compiles publication-ready PDF reports, interactive HTML dashboards, and executable `.ipynb` Jupyter Notebooks.
   - **Human-in-the-Loop Review Gates**: Review intermediate agent proposals and approve transitions between agents, or run in fully autonomous mode!

3. **Experiment Studio & Leaderboard (Page 3)**:
   - Sortable multi-metric model leaderboards.
   - Interactive algorithm comparison bar charts.
   - Deep-dive diagnostics: Confusion Matrix heatmaps, ROC curves with AUC scores, and Residual error distributions.

4. **Multi-Format Artifact Export Center (Page 4)**:
   - 📄 **Download PDF Report**: Publication-ready PDF created with ReportLab.
   - 📓 **Download Jupyter Notebook**: Self-contained `.ipynb` file replicating the exact preprocessing, feature engineering, and model training ready to run in VS Code or JupyterLab.
   - 🌐 **Download HTML Dashboard**: Standalone interactive HTML dashboard viewable offline in any browser.
   - 💾 **Download Champion Model**: `.joblib` model artifact ready for deployment.

5. **Multi-LLM Cognitive Routing**:
   - Google Gemini (`gemini-1.5-flash`, `gemini-1.5-pro`)
   - OpenAI (`gpt-4o`, `gpt-4o-mini`)
   - Anthropic Claude (`claude-3-5-sonnet`)
   - **Autonomous Expert Engine**: High-grade built-in deterministic heuristic reasoning that functions completely offline without requiring paid API keys.

---

## 💻 How to Open and Run in VS Code

### Step 1: Open Folder in VS Code
Open VS Code, press `Ctrl+K Ctrl+O` (or `File -> Open Folder...`), and select the project directory:
```
C:\Users\91949\.gemini\antigravity\scratch\autoxlab_agent
```

### Step 2: Install Dependencies
Open the VS Code Terminal (`Ctrl + \``) and run:
```bash
pip install -r requirements.txt
```

### Step 3: Run the Streamlit Application
```bash
streamlit run app.py
```
The website will launch automatically in your browser at `http://localhost:8501`.

---

## 📁 Project Directory Structure

```
autoxlab_agent/
│
├── .streamlit/
│   └── config.toml                  # Custom white background theme & styling
│
├── data/
│   ├── sample_incident_data.csv     # Exact incident drill-down dataset
│   ├── sample_customer_churn.csv    # Telecom Churn (Classification)
│   └── sample_house_prices.csv      # Real Estate (Continuous Regression)
│
├── core/
│   ├── state.py                     # TypedDict state tracking agent telemetry
│   ├── orchestrator.py              # LangGraph pipeline runner & conditional skip router
│   └── llm_router.py                # Multi-LLM provider router (Gemini, OpenAI, Claude, Heuristic)
│
├── agents/
│   ├── data_prep_agent.py           # Profiling, cleaning, IQR outlier bounds & skip check
│   ├── feature_eng_agent.py         # Creation, encoding, scaling, filter/wrapper selection, PCA
│   ├── experiment_agent.py          # Problem type detector, CV training suite, leaderboard
│   └── explainability_agent.py      # SHAP, PDF, Notebook, HTML, and model serialization
│
├── components/
│   ├── visualizations.py            # Synchronized multi-view charts & custom X-Y builder
│   ├── export_helpers.py            # File byte readers and size formatters
│   └── ui_styles.py                 # Clean CSS with white background & colored accents
│
├── pages/
│   ├── 1_📊_Visual_Dashboard.py    # Pre-pipeline Exploratory Data Analysis & X-Y builder
│   ├── 2_🤖_LangGraph_Pipeline.py  # 4-Agent pipeline with human approval gates
│   ├── 3_🔬_Experiment_Studio.py   # Multi-model leaderboard & deep-dive diagnostics
│   └── 4_🧠_Explainability_Export.py # SHAP attributions & one-click download center
│
├── app.py                           # Application overview and dataset quickstart
├── requirements.txt                 # Project dependencies
└── README.md                        # Documentation & user manual
```

---

## 🎨 Theme & Styling Note
The website is styled with a crisp, pure white background (`#FFFFFF`) with soft neutral containers (`#F8FAFC`). Headings, metric cards, action buttons, status badges, and interactive Plotly figures feature elegant accent colors (Royal Blue `#2563EB`, Emerald Teal `#0D9488`, Amber `#F59E0B`, Purple `#8B5CF6`, Rose `#EF4444`) for high contrast readability and modern UI elegance.
