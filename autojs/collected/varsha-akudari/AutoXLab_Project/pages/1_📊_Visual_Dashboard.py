# =============================================================================
# AUTOXLAB - PAGE 1: EXPLORATORY VISUAL DASHBOARD & FEATURE EXPLORER
# =============================================================================

from pathlib import Path

import numpy as np
import pandas as pd
import streamlit as st
import plotly.express as px

from components.ui_styles import inject_custom_styles
from components.visualizations import create_incident_multiview_dashboard


# =============================================================================
# PAGE CONFIGURATION
# =============================================================================

st.set_page_config(
    page_title="Visual Dashboard - AutoXLab",
    page_icon="📊",
    layout="wide",
    initial_sidebar_state="expanded",
)

inject_custom_styles()

BASE_DIR = Path(__file__).resolve().parent.parent
DATA_DIR = BASE_DIR / "data"

DASHBOARD_COLORS = [
    "#2563EB",
    "#F97316",
    "#10B981",
    "#8B5CF6",
    "#EC4899",
    "#06B6D4",
    "#EAB308",
    "#EF4444",
    "#14B8A6",
    "#A855F7",
]


# =============================================================================
# DATASET DEFINITIONS
# =============================================================================

DATASET_OPTIONS = [
    "Incident Drill-Down",
    "Customer Churn (Classification)",
    "House Prices (Regression)",
    "Upload Custom Dataset",
]

FILE_MAP = {
    "Incident Drill-Down": (
        "sample_incident_data.csv",
        "Severity",
    ),
    "Customer Churn (Classification)": (
        "sample_customer_churn.csv",
        "Churn",
    ),
    "House Prices (Regression)": (
        "sample_house_prices.csv",
        "SalePrice",
    ),
}


# =============================================================================
# SESSION STATE INITIALIZATION
# =============================================================================

if "current_df" not in st.session_state:

    default_file = DATA_DIR / "sample_incident_data.csv"

    if default_file.exists():

        default_df = pd.read_csv(default_file)

        st.session_state["current_df"] = default_df
        st.session_state["dataset_name"] = default_file.name

        st.session_state["target_column"] = (
            "Severity"
            if "Severity" in default_df.columns
            else default_df.columns[-1]
        )

    else:

        st.session_state["current_df"] = pd.DataFrame()
        st.session_state["dataset_name"] = "No Dataset Loaded"
        st.session_state["target_column"] = None


for key, default in {
    "dataset_name": "No Dataset Loaded",
    "target_column": None,
}.items():

    if key not in st.session_state:
        st.session_state[key] = default


# =============================================================================
# HELPER FUNCTIONS
# =============================================================================

def make_unique_columns(columns):
    """Rename duplicate column names."""

    counts = {}
    result = []

    for column in columns:

        name = str(column).strip()

        if name not in counts:
            counts[name] = 0
            result.append(name)
        else:
            counts[name] += 1
            result.append(f"{name}_{counts[name] + 1}")

    return result


def get_numeric_columns(dataframe):

    return dataframe.select_dtypes(
        include=[np.number]
    ).columns.tolist()


def get_categorical_columns(dataframe):

    return dataframe.select_dtypes(
        include=["object", "category", "bool", "string"]
    ).columns.tolist()


def get_datetime_columns(dataframe):

    return dataframe.select_dtypes(
        include=["datetime", "datetimetz"]
    ).columns.tolist()


def detect_date_columns(dataframe):

    detected = []

    keywords = [
        "date",
        "time",
        "timestamp",
        "datetime",
        "year",
        "month",
    ]

    for column in dataframe.columns:

        series = dataframe[column]

        if pd.api.types.is_datetime64_any_dtype(series):
            detected.append(column)
            continue

        name = str(column).lower()

        if any(word in name for word in keywords):

            converted = pd.to_datetime(
                series,
                errors="coerce",
            )

            if converted.notna().mean() >= 0.70:
                detected.append(column)

    return list(dict.fromkeys(detected))


def is_identifier(column):

    name = str(column).lower().strip()

    return (
        name == "id"
        or name.endswith("_id")
        or name.endswith("id")
        or name in ["index", "unnamed: 0"]
    )


def safe_key(prefix, value):

    text = str(value)

    for character in [" ", "-", "/", ".", ":", "(", ")"]:
        text = text.replace(character, "_")

    return f"{prefix}_{text}"


def load_csv(path):

    try:
        return pd.read_csv(path)

    except Exception as exc:

        st.error(f"Could not load {path.name}: {exc}")
        return pd.DataFrame()


def load_uploaded_file(uploaded_file):

    try:

        filename = uploaded_file.name.lower()

        if filename.endswith(".csv"):
            return pd.read_csv(uploaded_file)

        if filename.endswith((".xlsx", ".xls")):
            return pd.read_excel(uploaded_file)

        st.error("Unsupported file format.")
        return pd.DataFrame()

    except Exception as exc:

        st.error(f"Could not load uploaded dataset: {exc}")
        return pd.DataFrame()


def set_dataset(dataframe, dataset_name, target=None):

    dataframe = dataframe.copy()
    dataframe.columns = make_unique_columns(dataframe.columns)

    st.session_state["current_df"] = dataframe
    st.session_state["dataset_name"] = dataset_name

    if target in dataframe.columns:
        st.session_state["target_column"] = target

    elif len(dataframe.columns) > 0:
        st.session_state["target_column"] = dataframe.columns[-1]

    else:
        st.session_state["target_column"] = None


def get_low_cardinality_categories(dataframe, maximum=30):

    result = []

    for column in get_categorical_columns(dataframe):

        count = dataframe[column].nunique(dropna=True)

        if 2 <= count <= maximum:
            result.append(column)

    return result


# =============================================================================
# COMMON CHART STYLING
# =============================================================================


def style_figure(figure, height=420):

    if figure is None:
        return None

    # Detect pie and donut charts
    is_pie = any(
        getattr(trace, "type", None) == "pie"
        for trace in figure.data
    )

    figure.update_layout(
        template="plotly_white",
        colorway=DASHBOARD_COLORS,
        height=height,
        autosize=True,
        paper_bgcolor="white",
        plot_bgcolor="white",

        font=dict(
            family="Arial, sans-serif",
            size=12,
            color="#263238",
        ),

        title=dict(
            x=0.5,
            xanchor="center",
            y=0.98,
            yanchor="top",
            font=dict(
                size=15,
                color="#263238",
            ),
            automargin=True,
        ),

        margin=dict(
            l=55,
            r=160 if is_pie else 35,
            t=85,
            b=90,
        ),

        hoverlabel=dict(
            bgcolor="white",
            font_size=12,
            font_family="Arial",
        ),
    )

    # Pie/donut charts: keep the legend outside the chart.
    if is_pie:

        figure.update_layout(
            legend=dict(
                orientation="v",
                yanchor="middle",
                y=0.5,
                xanchor="left",
                x=1.02,
                font=dict(size=10),
                bgcolor="rgba(255,255,255,0)",
            ),
            margin=dict(
                l=25,
                r=155,
                t=85,
                b=35,
            ),
        )

    else:

        # Other charts: place legends below the plotting area.
        figure.update_layout(
            legend=dict(
                orientation="h",
                yanchor="top",
                y=-0.28,
                xanchor="center",
                x=0.5,
                font=dict(size=10),
                bgcolor="rgba(255,255,255,0)",
            ),
            margin=dict(
                l=55,
                r=35,
                t=85,
                b=110,
            ),
        )

    figure.update_xaxes(
        showgrid=True,
        gridcolor="#E9EEF5",
        zeroline=False,
        automargin=True,
        tickangle=-25,
    )

    figure.update_yaxes(
        showgrid=True,
        gridcolor="#E9EEF5",
        zeroline=False,
        automargin=True,
    )

    return figure



def render_chart(figure, key, height=420):

    if figure is None:
        return

    figure = style_figure(figure, height)

    st.plotly_chart(
        figure,
        width="stretch",
        key=key,
        config={
            "responsive": True,
            "displaylogo": False,
        },
    )


# =============================================================================
# SYNCHRONIZED DASHBOARD - GENERIC CHART BUILDER
# =============================================================================

def build_universal_dashboard(
    dataframe,
    target_column=None,
    max_charts=15,
):
    """
    Automatically generate suitable charts for:
    - Classification datasets
    - Regression datasets
    - Custom datasets
    """

    figures = []

    if dataframe.empty:
        return figures

    data = dataframe.copy()

    numeric_columns = get_numeric_columns(data)
    categorical_columns = get_categorical_columns(data)
    date_columns = detect_date_columns(data)

    numeric_features = [
        column for column in numeric_columns
        if not is_identifier(column)
        and column not in date_columns
    ]

    categorical_features = [
        column for column in categorical_columns
        if not is_identifier(column)
        and column not in date_columns
    ]

    def add_chart(figure):

        if figure is not None and len(figures) < max_charts:
            figures.append(figure)

    # -------------------------------------------------------------------------
    # 1. TARGET DISTRIBUTION
    # -------------------------------------------------------------------------

    if target_column in data.columns:

        target = data[target_column]

        unique_count = target.nunique(dropna=True)

        is_classification_target = (
            target_column in categorical_features
            or (
                target_column in numeric_features
                and unique_count <= 15
            )
        )

        if is_classification_target:

            counts = (
                target.fillna("Missing")
                .astype(str)
                .value_counts()
                .head(20)
                .rename_axis("Class")
                .reset_index(name="Count")
            )

            figure = px.bar(
                counts,
                x="Class",
                y="Count",
                color="Class",
                text="Count",
                title=f"Target Class Distribution — {target_column}",
                color_discrete_sequence=DASHBOARD_COLORS,
            )

            figure.update_layout(showlegend=False)
            add_chart(figure)

        elif target_column in numeric_features:

            figure = px.histogram(
                data,
                x=target_column,
                nbins=30,
                marginal="box",
                title=f"Target Distribution — {target_column}",
                color_discrete_sequence=["#2563EB"],
            )

            add_chart(figure)

    # -------------------------------------------------------------------------
    # 2. TARGET VS NUMERICAL FEATURES
    # -------------------------------------------------------------------------

    if target_column in numeric_features:

        other_numeric = [
            column for column in numeric_features
            if column != target_column
        ]

        for feature in other_numeric[:3]:

            if len(figures) >= max_charts:
                break

            figure = px.scatter(
                data,
                x=feature,
                y=target_column,
                opacity=0.70,
                title=f"{target_column} vs {feature}",
                color_discrete_sequence=["#10B981"],
            )

            add_chart(figure)

    # -------------------------------------------------------------------------
    # 3. CLASSIFICATION TARGET VS NUMERICAL FEATURES
    # -------------------------------------------------------------------------

    elif target_column in categorical_features:

        for feature in numeric_features[:3]:

            if len(figures) >= max_charts:
                break

            plot_data = data[
                [target_column, feature]
            ].dropna().copy()

            plot_data[target_column] = (
                plot_data[target_column].astype(str)
            )

            common_classes = (
                plot_data[target_column]
                .value_counts()
                .head(12)
                .index
            )

            plot_data = plot_data[
                plot_data[target_column].isin(common_classes)
            ]

            if not plot_data.empty:

                figure = px.box(
                    plot_data,
                    x=target_column,
                    y=feature,
                    color=target_column,
                    points="outliers",
                    title=f"{feature} by {target_column}",
                )

                add_chart(figure)

    # -------------------------------------------------------------------------
    # 4. CATEGORICAL FEATURE COMPOSITION
    # -------------------------------------------------------------------------

    for feature in categorical_features:

        if len(figures) >= max_charts:
            break

        unique_count = data[feature].nunique(dropna=True)

        if 2 <= unique_count <= 15:

            counts = (
                data[feature]
                .fillna("Missing")
                .astype(str)
                .value_counts()
                .head(15)
                .rename_axis("Category")
                .reset_index(name="Count")
            )

            figure = px.pie(
                counts,
                names="Category",
                values="Count",
                hole=0.42,
                title=f"{feature} Composition",
                color_discrete_sequence=DASHBOARD_COLORS,
            )

            # Pie legends are placed to the side to avoid covering slices.
            figure.update_layout(
                legend=dict(
                    orientation="v",
                    yanchor="middle",
                    y=0.5,
                    xanchor="left",
                    x=1.02,
                    font=dict(size=9),
                ),
                margin=dict(l=25, r=120, t=65, b=35),
            )

            add_chart(figure)

    # -------------------------------------------------------------------------
    # 5. NUMERICAL FEATURE DISTRIBUTIONS
    # -------------------------------------------------------------------------

    for feature in numeric_features:

        if len(figures) >= max_charts:
            break

        figure = px.histogram(
            data,
            x=feature,
            nbins=30,
            marginal="box",
            title=f"Distribution of {feature}",
            color_discrete_sequence=["#6366F1"],
        )

        add_chart(figure)

    # -------------------------------------------------------------------------
    # 6. CORRELATION HEATMAP
    # -------------------------------------------------------------------------

    if len(numeric_features) >= 2 and len(figures) < max_charts:

        correlation = data[numeric_features].corr()

        figure = px.imshow(
            correlation,
            text_auto=".2f",
            aspect="auto",
            color_continuous_scale="RdBu_r",
            zmin=-1,
            zmax=1,
            title="Numerical Feature Correlation",
        )

        figure.update_layout(height=500)
        add_chart(figure)

    # -------------------------------------------------------------------------
    # 7. CATEGORICAL VS NUMERICAL
    # -------------------------------------------------------------------------

    for category in categorical_features[:2]:

        if len(figures) >= max_charts:
            break

        unique_count = data[category].nunique(dropna=True)

        if not 2 <= unique_count <= 20:
            continue

        if target_column in numeric_features:
            value_feature = target_column
        elif numeric_features:
            value_feature = numeric_features[0]
        else:
            break

        grouped = (
            data.groupby(category, dropna=False)[value_feature]
            .mean()
            .reset_index()
        )

        grouped[category] = (
            grouped[category]
            .fillna("Missing")
            .astype(str)
        )

        grouped = (
            grouped.sort_values(value_feature, ascending=False)
            .head(15)
        )

        figure = px.bar(
            grouped,
            x=category,
            y=value_feature,
            color=value_feature,
            color_continuous_scale="Viridis",
            title=f"Average {value_feature} by {category}",
        )

        add_chart(figure)

    # NOTE: The date-based trend (line chart) was removed from this
    # dashboard. Line charts are shown only in the Custom Dashboard tab.

    return figures[:max_charts]


# =============================================================================
# INCIDENT DASHBOARD FIGURE ORDER
# =============================================================================

def is_line_figure(figure):
    """True when the figure contains a line trace (line charts are
    shown only in the Custom Dashboard tab)."""

    for trace in figure.data:

        if (
            getattr(trace, "type", None) == "scatter"
            and "lines" in str(getattr(trace, "mode", "") or "")
        ):
            return True

    return False


def get_incident_figures(dataframe):

    try:

        result = create_incident_multiview_dashboard(dataframe)

        if not isinstance(result, dict):
            return []

        preferred_order = [
            "category_severity",
            "contributing_cause",
            "root_cause",
            "incident_trends",
            "severity_counts",
            "facility_breakdown",
        ]

        figures = []

        # First render known charts in a consistent order.
        for name in preferred_order:

            figure = result.get(name)

            if (
                figure is not None
                and hasattr(figure, "update_layout")
                and not is_line_figure(figure)
            ):
                figures.append(figure)

        # Include any additional valid figures without duplicates.
        for name, figure in result.items():

            if name in preferred_order:
                continue

            if (
                figure is not None
                and hasattr(figure, "update_layout")
                and not is_line_figure(figure)
            ):
                figures.append(figure)

        return figures[:15]

    except Exception as exc:

        st.warning(
            f"Specialized Incident Dashboard unavailable: {exc}"
        )

        return []


# =============================================================================
# TWO-COLUMN SYNCHRONIZED CHART LAYOUT
# =============================================================================

def render_synchronized_charts(figures):

    if not figures:
        st.info("No suitable visualizations are available.")
        return

    for index in range(0, len(figures), 2):

        left, right = st.columns(
            2,
            gap="large",
        )

        with left:

            render_chart(
                figures[index],
                key=f"sync_chart_{index + 1}",
                height=430,
            )

        if index + 1 < len(figures):

            with right:

                render_chart(
                    figures[index + 1],
                    key=f"sync_chart_{index + 2}",
                    height=430,
                )

        st.markdown(
            """
            <div style="
                margin: 12px 0 22px 0;
                border-bottom: 1px solid #E5E7EB;
            "></div>
            """,
            unsafe_allow_html=True,
        )




# =============================================================================
# HEADER
# =============================================================================

st.html(
    """
    <div class="hero-banner">
        <h1>📊 Pre-Pipeline Exploratory Dashboard</h1>
        <p>
            Comprehensive interactive visual inspection and
            multi-dimensional feature analytics before data preparation.
        </p>
    </div>
    """
)


# =============================================================================
# DATASET SELECTOR
# =============================================================================

source_col, upload_col, target_col = st.columns([1.5, 2, 1.5])

with source_col:

    selected_source = st.selectbox(
        "📂 Select Active Dataset:",
        DATASET_OPTIONS,
        key="active_dataset_selector",
    )


# =============================================================================
# DATASET LOADING
# =============================================================================

with upload_col:

    if selected_source == "Upload Custom Dataset":

        uploaded_file = st.file_uploader(
            "Upload CSV or Excel file",
            type=["csv", "xlsx", "xls"],
            key="dataset_uploader",
        )

        if uploaded_file is not None:

            identifier = (
                f"{uploaded_file.name}_{uploaded_file.size}"
            )

            if (
                st.session_state.get("last_uploaded_identifier")
                != identifier
            ):

                uploaded_df = load_uploaded_file(uploaded_file)

                if not uploaded_df.empty:

                    set_dataset(
                        uploaded_df,
                        uploaded_file.name,
                        uploaded_df.columns[-1],
                    )

                    st.session_state["last_uploaded_identifier"] = identifier

                    st.success(
                        f"Loaded {uploaded_file.name}: "
                        f"{len(uploaded_df):,} rows and "
                        f"{uploaded_df.shape[1]} columns."
                    )

    else:

        filename, default_target = FILE_MAP[selected_source]
        dataset_path = DATA_DIR / filename

        if dataset_path.exists():

            if st.session_state.get("dataset_name") != filename:

                loaded_df = load_csv(dataset_path)

                if not loaded_df.empty:

                    set_dataset(
                        loaded_df,
                        filename,
                        default_target,
                    )

        else:

            st.error(f"Dataset not found: {dataset_path}")

            st.info(
                "Place the required CSV file inside the project's data folder."
            )


# =============================================================================
# CURRENT DATAFRAME AND TARGET SELECTION
# =============================================================================

df = st.session_state.get(
    "current_df",
    pd.DataFrame(),
).copy()

if not df.empty:

    df.columns = make_unique_columns(df.columns)

    st.session_state["current_df"] = df

    current_target = st.session_state.get("target_column")

    if current_target not in df.columns:
        st.session_state["target_column"] = df.columns[-1]


with target_col:

    if not df.empty:

        target_columns = df.columns.tolist()

        current_target = st.session_state.get("target_column")

        target_index = (
            target_columns.index(current_target)
            if current_target in target_columns
            else len(target_columns) - 1
        )

        chosen_target = st.selectbox(
            "🎯 Target Column:",
            target_columns,
            index=target_index,
            key="target_column_selector",
        )

        st.session_state["target_column"] = chosen_target


if df.empty:

    st.warning(
        "Please select or upload a dataset to begin exploring."
    )

    st.stop()


# =============================================================================
# FEATURE TYPE DETECTION
# =============================================================================

numeric_columns = get_numeric_columns(df)
categorical_columns = get_categorical_columns(df)
date_columns = detect_date_columns(df)

categorical_columns = [
    column for column in categorical_columns
    if column not in date_columns
]

low_cardinality_categories = get_low_cardinality_categories(df)

target = st.session_state.get("target_column")



# =============================================================================
# METRIC CARDS
# =============================================================================

m1, m2, m3, m4, m5 = st.columns(5)

missing_values = int(df.isna().sum().sum())

with m1:

    st.html(
        f"""
        <div class="metric-card">
            <div class="metric-title">Total Records</div>
            <div class="metric-value">{len(df):,}</div>
            <div class="metric-sub">Rows in dataset</div>
        </div>
        """
    )

with m2:

    st.html(
        f"""
        <div class="metric-card">
            <div class="metric-title">Feature Dimensions</div>
            <div class="metric-value">{df.shape[1]}</div>
            <div class="metric-sub">Total attributes</div>
        </div>
        """
    )

with m3:

    missing_color = "#059669" if missing_values == 0 else "#DC2626"
    missing_status = "No missing values" if missing_values == 0 else "Requires attention"

    st.html(
        f"""
        <div class="metric-card">
            <div class="metric-title">Missing Values</div>
            <div class="metric-value" style="color:{missing_color};">
                {missing_values:,}
            </div>
            <div class="metric-sub">{missing_status}</div>
        </div>
        """
    )

with m4:

    st.html(
        f"""
        <div class="metric-card">
            <div class="metric-title">Numeric Features</div>
            <div class="metric-value">{len(numeric_columns)}</div>
            <div class="metric-sub">Quantitative features</div>
        </div>
        """
    )

with m5:

    st.html(
        f"""
        <div class="metric-card">
            <div class="metric-title">Categorical Features</div>
            <div class="metric-value">{len(categorical_columns)}</div>
            <div class="metric-sub">Discrete / text features</div>
        </div>
        """
    )


# =============================================================================
# MAIN TABS
# =============================================================================

tab_sync, tab_eda, tab_custom, tab_preview = st.tabs(
    [
        "🎛️ Synchronized Dashboard",
        "📈 Statistical EDA",
        "🎨 Custom Dashboard",
        "📋 Data Preview",
    ]
)


# =============================================================================
# TAB 1 - SYNCHRONIZED DASHBOARD
# =============================================================================

with tab_sync:

    st.markdown("### 🎛️ Synchronized Multi-View Dashboard")

    st.caption(
        "Automatically selected visualizations based on dataset structure "
        "and the selected target column. Maximum 15 charts."
    )

    incident_columns = {
        "Incident_ID",
        "Category",
        "Severity",
        "Contributing_Cause",
        "Root_Cause",
        "Status",
    }

    is_incident_dataset = (
        len(incident_columns.intersection(df.columns)) >= 4
    )

    with st.spinner("Preparing synchronized visualizations..."):

        if is_incident_dataset:

            incident_figures = get_incident_figures(df)

            if incident_figures:

                st.markdown("#### 🚨 Incident Analytics")

                render_synchronized_charts(
                    incident_figures[:15]
                )

            else:

                st.markdown("#### 📊 Automatic Dataset Analytics")

                figures = build_universal_dashboard(
                    df,
                    target,
                    max_charts=15,
                )

                if figures:
                    render_synchronized_charts(figures)
                else:
                    st.info("No suitable charts could be generated.")

        else:

            st.markdown("#### 📊 Automatic Dataset Analytics")

            figures = build_universal_dashboard(
                df,
                target,
                max_charts=15,
            )

            if figures:

                st.caption(
                    f"Displaying {len(figures)} automatically generated charts."
                )

                render_synchronized_charts(figures)

            else:

                st.info(
                    "Not enough suitable numerical or categorical features "
                    "were found to generate visualizations."
                )


# =============================================================================
# TAB 2 - STATISTICAL EDA
# =============================================================================

with tab_eda:

    st.markdown("### 📈 Statistical EDA")

    st.caption(
        "Explore missing values, feature distributions, relationships, "
        "correlations and descriptive statistics."
    )

    # 1. Missing values

    st.markdown("#### 🧹 Missing Value Analysis")

    missing_by_column = (
        df.isna().sum().sort_values(ascending=False)
    )

    missing_by_column = missing_by_column[missing_by_column > 0]

    if not missing_by_column.empty:

        missing_df = (
            missing_by_column
            .rename_axis("Feature")
            .reset_index(name="Missing Values")
        )

        fig = px.bar(
            missing_df,
            x="Feature",
            y="Missing Values",
            color="Missing Values",
            title="Missing Values by Feature",
        )

        render_chart(fig, "eda_missing_values")

    else:

        st.success("✅ No missing values detected.")

    # 2. Numeric distribution

    st.markdown("#### 📊 Numerical Distribution Analysis")

    if numeric_columns:

        distribution_feature = st.selectbox(
            "Select numerical feature:",
            numeric_columns,
            key="eda_distribution_feature",
        )

        fig = px.histogram(
            df,
            x=distribution_feature,
            nbins=30,
            marginal="box",
            title=f"Distribution of {distribution_feature}",
        )

        render_chart(fig, "eda_distribution")

    else:

        st.info("No numerical features are available.")

    # 3. Box plot

    st.markdown("#### 📦 Numerical Spread and Outlier Analysis")

    if numeric_columns:

        box_feature = st.selectbox(
            "Select feature for box plot:",
            numeric_columns,
            key="eda_box_feature",
        )

        fig = px.box(
            df,
            y=box_feature,
            points="outliers",
            title=f"Box Plot — {box_feature}",
        )

        render_chart(fig, "eda_box_plot")

    # 4. Numerical bivariate

    st.markdown("#### 🔢 Numerical Bivariate Analysis")

    if len(numeric_columns) >= 2:

        x_column = st.selectbox(
            "Numerical X-axis:",
            numeric_columns,
            key="eda_numeric_x",
        )

        y_options = [
            column for column in numeric_columns
            if column != x_column
        ]

        y_column = st.selectbox(
            "Numerical Y-axis:",
            y_options,
            key="eda_numeric_y",
        )

        fig = px.scatter(
            df,
            x=x_column,
            y=y_column,
            opacity=0.7,
            title=f"{y_column} vs {x_column}",
        )

        render_chart(fig, "eda_numeric_scatter")

    else:

        st.info("At least two numerical features are required.")

    # 5. Categorical bivariate

    st.markdown("#### 🔤 Categorical Bivariate Analysis")

    if len(categorical_columns) >= 2:

        category_x = st.selectbox(
            "Categorical X-axis:",
            categorical_columns,
            key="eda_category_x",
        )

        category_y_options = [
            column for column in categorical_columns
            if column != category_x
        ]

        category_y = st.selectbox(
            "Categorical Y-axis:",
            category_y_options,
            key="eda_category_y",
        )

        cross_tab = pd.crosstab(
            df[category_x],
            df[category_y],
        ).head(20)

        cross_tab = cross_tab.iloc[:, :20]

        melted = (
            cross_tab.reset_index()
            .melt(
                id_vars=category_x,
                var_name=category_y,
                value_name="Count",
            )
        )

        fig = px.bar(
            melted,
            x=category_x,
            y="Count",
            color=category_y,
            barmode="group",
            title=f"{category_y} by {category_x}",
        )

        render_chart(fig, "eda_categorical_bivariate")

    else:

        st.info("At least two categorical features are required.")

    # 6. Category vs numerical

    st.markdown("#### 📊 Categorical vs Numerical Analysis")

    if categorical_columns and numeric_columns:

        mixed_category = st.selectbox(
            "Categorical feature:",
            categorical_columns,
            key="eda_mixed_category",
        )

        mixed_numeric = st.selectbox(
            "Numerical feature:",
            numeric_columns,
            key="eda_mixed_numeric",
        )

        top_values = (
            df[mixed_category]
            .value_counts()
            .head(20)
            .index
        )

        filtered = df[
            df[mixed_category].isin(top_values)
        ]

        fig = px.box(
            filtered,
            x=mixed_category,
            y=mixed_numeric,
            points="outliers",
            title=f"{mixed_numeric} by {mixed_category}",
        )

        render_chart(fig, "eda_category_numeric")

    # 7. Category frequency

    st.markdown("#### 🔤 Categorical Frequency Analysis")

    if categorical_columns:

        frequency_feature = st.selectbox(
            "Select categorical feature:",
            categorical_columns,
            key="eda_frequency_feature",
        )

        counts = (
            df[frequency_feature]
            .fillna("Missing")
            .astype(str)
            .value_counts()
            .head(30)
            .rename_axis(frequency_feature)
            .reset_index(name="Count")
        )

        fig = px.bar(
            counts,
            x=frequency_feature,
            y="Count",
            color="Count",
            title=f"Frequency Distribution — {frequency_feature}",
        )

        render_chart(fig, "eda_frequency")

    # 8. Correlation

    st.markdown("#### 🔥 Numerical Correlation Analysis")

    if len(numeric_columns) >= 2:

        correlation = df[numeric_columns].corr()

        fig = px.imshow(
            correlation,
            text_auto=".2f",
            aspect="auto",
            color_continuous_scale="RdBu_r",
            zmin=-1,
            zmax=1,
            title="Correlation Matrix",
        )

        render_chart(
            fig,
            "eda_correlation",
            height=600,
        )

    # 9. Numeric summary

    st.markdown("#### 📐 Statistical Summary")

    if numeric_columns:

        summary = df[numeric_columns].describe().T

        st.dataframe(
            summary,
            width="stretch",
        )


# =============================================================================
# TAB 3 - CUSTOM DASHBOARD
# =============================================================================

with tab_custom:

    st.markdown("### 🎨 Custom Visualization Dashboard")

    st.caption(
        "Choose the features used in each visualization. "
        "No chart-type selector is required."
    )

    custom_chart_count = 0
    MAX_CUSTOM_CHARTS = 15

    # Chart 1 - Histogram

    if numeric_columns and custom_chart_count < MAX_CUSTOM_CHARTS:

        st.markdown("#### 1. 📊 Numerical Histogram")

        feature = st.selectbox(
            "Select numerical feature:",
            numeric_columns,
            key="custom_hist_feature",
        )

        fig = px.histogram(
            df,
            x=feature,
            nbins=30,
            marginal="box",
            title=f"Histogram — {feature}",
        )

        render_chart(fig, "custom_histogram")
        custom_chart_count += 1

    # Chart 2 - Box plot

    if numeric_columns and custom_chart_count < MAX_CUSTOM_CHARTS:

        st.markdown("#### 2. 📦 Numerical Box Plot")

        feature = st.selectbox(
            "Select numerical feature:",
            numeric_columns,
            key="custom_box_feature",
        )

        fig = px.box(
            df,
            y=feature,
            points="outliers",
            title=f"Box Plot — {feature}",
        )

        render_chart(fig, "custom_box")
        custom_chart_count += 1

    # Chart 3 - Violin

    if numeric_columns and custom_chart_count < MAX_CUSTOM_CHARTS:

        st.markdown("#### 3. 🎻 Numerical Violin Plot")

        feature = st.selectbox(
            "Select numerical feature:",
            numeric_columns,
            key="custom_violin_feature",
        )

        fig = px.violin(
            df,
            y=feature,
            box=True,
            points="outliers",
            title=f"Violin Plot — {feature}",
        )

        render_chart(fig, "custom_violin")
        custom_chart_count += 1

    # Chart 4 - Category bar

    if categorical_columns and custom_chart_count < MAX_CUSTOM_CHARTS:

        st.markdown("#### 4. 📊 Categorical Bar Chart")

        feature = st.selectbox(
            "Select categorical feature:",
            categorical_columns,
            key="custom_bar_feature",
        )

        counts = (
            df[feature]
            .fillna("Missing")
            .astype(str)
            .value_counts()
            .head(30)
            .rename_axis(feature)
            .reset_index(name="Count")
        )

        fig = px.bar(
            counts,
            x=feature,
            y="Count",
            color="Count",
            title=f"Category Counts — {feature}",
        )

        render_chart(fig, "custom_category_bar")
        custom_chart_count += 1

    # Chart 5 - Pie

    if categorical_columns and custom_chart_count < MAX_CUSTOM_CHARTS:

        st.markdown("#### 5. 🥧 Categorical Proportion")

        feature = st.selectbox(
            "Select categorical feature:",
            categorical_columns,
            key="custom_pie_feature",
        )

        counts = (
            df[feature]
            .fillna("Missing")
            .astype(str)
            .value_counts()
            .head(15)
            .rename_axis("Category")
            .reset_index(name="Count")
        )

        fig = px.pie(
            counts,
            names="Category",
            values="Count",
            hole=0.4,
            title=f"Category Proportion — {feature}",
        )

        render_chart(fig, "custom_pie")
        custom_chart_count += 1

    # Chart 6 - Scatter

    if len(numeric_columns) >= 2 and custom_chart_count < MAX_CUSTOM_CHARTS:

        st.markdown("#### 6. 🔵 Numerical Scatter Plot")

        col1, col2 = st.columns(2)

        with col1:

            scatter_x = st.selectbox(
                "Numeric X-axis:",
                numeric_columns,
                key="custom_scatter_x",
            )

        with col2:

            y_options = [
                column for column in numeric_columns
                if column != scatter_x
            ]

            scatter_y = st.selectbox(
                "Numeric Y-axis:",
                y_options,
                key="custom_scatter_y",
            )

        color_options = ["None"] + categorical_columns

        color_feature = st.selectbox(
            "Optional categorical grouping:",
            color_options,
            key="custom_scatter_color",
        )

        color_value = (
            None if color_feature == "None"
            else color_feature
        )

        fig = px.scatter(
            df,
            x=scatter_x,
            y=scatter_y,
            color=color_value,
            opacity=0.7,
            title=f"{scatter_y} vs {scatter_x}",
        )

        render_chart(fig, "custom_scatter")
        custom_chart_count += 1

    # Chart 7 - Density contour

    if len(numeric_columns) >= 2 and custom_chart_count < MAX_CUSTOM_CHARTS:

        st.markdown("#### 7. 🌊 Numerical Density Contour")

        col1, col2 = st.columns(2)

        with col1:

            density_x = st.selectbox(
                "Density X-axis:",
                numeric_columns,
                key="custom_density_x",
            )

        with col2:

            density_y_options = [
                column for column in numeric_columns
                if column != density_x
            ]

            density_y = st.selectbox(
                "Density Y-axis:",
                density_y_options,
                key="custom_density_y",
            )

        fig = px.density_contour(
            df,
            x=density_x,
            y=density_y,
            title=f"Density Contour — {density_x} vs {density_y}",
        )

        render_chart(fig, "custom_density")
        custom_chart_count += 1

    # Chart 8 - Aggregated bar

    if (
        categorical_columns
        and numeric_columns
        and custom_chart_count < MAX_CUSTOM_CHARTS
    ):

        st.markdown("#### 8. 📊 Categorical vs Numerical Aggregation")

        col1, col2 = st.columns(2)

        with col1:

            category_x = st.selectbox(
                "Categorical X-axis:",
                categorical_columns,
                key="custom_aggregate_x",
            )

        with col2:

            numeric_y = st.selectbox(
                "Numerical Y-axis:",
                numeric_columns,
                key="custom_aggregate_y",
            )

        aggregation = st.selectbox(
            "Aggregation method:",
            ["Mean", "Median", "Sum", "Count"],
            key="custom_aggregation",
        )

        grouped = df.groupby(
            category_x,
            dropna=False,
        )[numeric_y]

        if aggregation == "Mean":
            grouped = grouped.mean()
        elif aggregation == "Median":
            grouped = grouped.median()
        elif aggregation == "Sum":
            grouped = grouped.sum()
        else:
            grouped = grouped.count()

        grouped = grouped.reset_index()

        grouped[category_x] = (
            grouped[category_x]
            .fillna("Missing")
            .astype(str)
        )

        grouped = (
            grouped.sort_values(numeric_y, ascending=False)
            .head(30)
        )

        fig = px.bar(
            grouped,
            x=category_x,
            y=numeric_y,
            color=numeric_y,
            title=f"{aggregation} of {numeric_y} by {category_x}",
        )

        render_chart(fig, "custom_aggregate_bar")
        custom_chart_count += 1

    # Chart 9 - Category box plot

    if (
        categorical_columns
        and numeric_columns
        and custom_chart_count < MAX_CUSTOM_CHARTS
    ):

        st.markdown("#### 9. 📦 Categorical vs Numerical Box Plot")

        col1, col2 = st.columns(2)

        with col1:

            category_x = st.selectbox(
                "Categorical X-axis:",
                categorical_columns,
                key="custom_box_category",
            )

        with col2:

            numeric_y = st.selectbox(
                "Numerical Y-axis:",
                numeric_columns,
                key="custom_box_numeric",
            )

        common_values = (
            df[category_x]
            .value_counts()
            .head(20)
            .index
        )

        filtered = df[
            df[category_x].isin(common_values)
        ]

        fig = px.box(
            filtered,
            x=category_x,
            y=numeric_y,
            points="outliers",
            title=f"{numeric_y} by {category_x}",
        )

        render_chart(fig, "custom_category_box")
        custom_chart_count += 1

    
    # =============================================================================
    # 10. LINE CHART - SINGLE CONTINUOUS TREND LINE
    # =============================================================================

    if numeric_columns and custom_chart_count < MAX_CUSTOM_CHARTS:

        st.markdown("#### 10. 📈 Line Chart")

        x_type = st.radio(
            "Line chart X-axis type:",
            ["Numerical", "Categorical", "Date"],
            horizontal=True,
            key="custom_line_type",
        )

        if x_type == "Numerical":
            x_options = numeric_columns
        elif x_type == "Categorical":
            x_options = categorical_columns
        else:
            x_options = date_columns

        if x_options:

            col1, col2 = st.columns(2)

            with col1:
                line_x = st.selectbox(
                    "Line chart X-axis:",
                    x_options,
                    key="custom_line_x",
                )

            with col2:
                y_options = [
                    column for column in numeric_columns
                    if column != line_x
                ]

                if y_options:
                    line_y = st.selectbox(
                        "Line chart Y-axis:",
                        y_options,
                        key="custom_line_y",
                    )
                else:
                    line_y = None

            if line_y is not None:

                # Select required columns
                line_data = df[[line_x, line_y]].copy()

                # Convert date values
                if x_type == "Date":
                    line_data[line_x] = pd.to_datetime(
                        line_data[line_x],
                        errors="coerce"
                    )

                # Remove missing values
                line_data = line_data.dropna(
                    subset=[line_x, line_y]
                )

                # Aggregate duplicate X-axis values
                # One Y-axis mean for each X-axis value
                line_data = (
                    line_data.groupby(
                        line_x,
                        as_index=False,
                        sort=True
                    )[line_y]
                    .mean()
                )

                # Sort X-axis in ascending order
                line_data = line_data.sort_values(
                    by=line_x
                )

                if len(line_data) >= 2:

                    fig = px.line(
                        line_data,
                        x=line_x,
                        y=line_y,
                        markers=True,
                        title=f"Average {line_y} by {line_x}",
                    )

                    fig.update_traces(
                        mode="lines+markers",
                        line=dict(width=3),
                        connectgaps=False,
                    )

                    fig.update_layout(
                        template="plotly_white",
                        hovermode="x unified",
                        xaxis_title=line_x,
                        yaxis_title=f"Average {line_y}",
                        showlegend=False,
                    )

                    render_chart(fig, "custom_line")
                    custom_chart_count += 1

                else:
                    st.info(
                        "At least two distinct X-axis values "
                        "are required to generate a line chart."
                    )

            else:
                st.info(
                    "Select a numerical Y-axis feature "
                    "different from the X-axis."
                )

        else:
            st.info(
                "No suitable feature is available "
                "for the selected X-axis type."
            )

    st.caption(
        f"Custom visualizations displayed: {custom_chart_count} "
        f"/ {MAX_CUSTOM_CHARTS}"
    )



# =============================================================================
# TAB 4 - DATA PREVIEW
# =============================================================================
with tab_preview:

    st.markdown(
        f"### 📋 Dataset Records: {st.session_state.get('dataset_name', '')}"
    )

    # Display first 20 rows
    preview_df = df.head(10)

    st.dataframe(
        preview_df,
        width="stretch",
        height=500,
        hide_index=False,
    )

    # Column types
    with st.expander("🧬 Column Data Types", expanded=False):

        dtype_table = pd.DataFrame({
            "Column": df.columns,
            "Data Type": [str(dtype) for dtype in df.dtypes],
            "Non-Null": [
                int(df[column].notna().sum())
                for column in df.columns
            ],
            "Missing": [
                int(df[column].isna().sum())
                for column in df.columns
            ],
            "Unique": [
                int(df[column].nunique(dropna=True))
                for column in df.columns
            ],
        })

        st.dataframe(
            dtype_table,
            width="stretch",
            hide_index=True,
        )

    # Numeric summary
    if numeric_columns:

        with st.expander("📐 Numeric Statistical Summary"):

            st.dataframe(
                df[numeric_columns].describe().T,
                width="stretch",
            )

    # Categorical summary
    if categorical_columns:

        with st.expander("🔤 Categorical Feature Summary"):

            rows = []

            for column in categorical_columns:

                counts = df[column].value_counts(dropna=True)

                rows.append({
                    "Feature": column,
                    "Unique Values": int(df[column].nunique(dropna=True)),
                    "Missing Values": int(df[column].isna().sum()),
                    "Top Value": (
                        counts.index[0]
                        if not counts.empty
                        else None
                    ),
                    "Frequency": (
                        int(counts.iloc[0])
                        if not counts.empty
                        else 0
                    ),
                })

            st.dataframe(
                pd.DataFrame(rows),
                width="stretch",
                hide_index=True,
            )


# =============================================================================
# PIPELINE NAVIGATION
# =============================================================================

st.divider()

left, right = st.columns([3, 1])

with left:

    st.info(
        """
        💡 **Ready to run the Autonomous Pipeline?**

        Continue to the LangGraph Pipeline for data preparation,
        feature engineering, model training, evaluation and explainability.
        """
    )

with right:

    pipeline_path = (
        BASE_DIR
        / "pages"
        / "2_🤖_LangGraph_Pipeline.py"
    )

    if pipeline_path.exists():

        if st.button(
            "🚀 Proceed to Pipeline →",
            width="stretch",
            key="proceed_pipeline",
        ):

            st.switch_page(
                "pages/2_🤖_LangGraph_Pipeline.py"
            )

    else:

        st.warning("Pipeline page not found.")


# =============================================================================
# FOOTER
# =============================================================================

st.markdown("---")

st.caption(
    "AutoXLab • Exploratory Visual Dashboard & Feature Explorer"
)