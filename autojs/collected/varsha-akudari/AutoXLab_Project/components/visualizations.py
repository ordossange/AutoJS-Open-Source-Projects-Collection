"""
Interactive Visualization Suite for AutoXLab.
Provides:
1. Synchronized Multi-view Drill-down Dashboard (inspired by Image 2 incident dashboard)
2. Automated Exploratory Data Analysis (EDA) Charts for ANY Tabular Dataset
3. Dynamic Custom Chart Builder with user-selectable X-Axis, Y-Axis, Color, and Chart Types.
"""

import numpy as np
import pandas as pd
import plotly.express as px
import plotly.graph_objects as go
from typing import Optional, Dict, Any, List


# Clean White Theme Configuration for Plotly
CHART_THEME = {
    "paper_bgcolor": "#FFFFFF",
    "plot_bgcolor": "#FFFFFF",
    "font": {"family": "Inter, -apple-system, sans-serif", "color": "#1E293B", "size": 12},
    "xaxis": {"gridcolor": "#F1F5F9", "zerolinecolor": "#E2E8F0"},
    "yaxis": {"gridcolor": "#F1F5F9", "zerolinecolor": "#E2E8F0"},
    "margin": {"l": 40, "r": 20, "t": 40, "b": 40}
}


def apply_white_theme(fig):
    """Ensure consistent crisp white background with modern aesthetics."""
    fig.update_layout(
        paper_bgcolor=CHART_THEME["paper_bgcolor"],
        plot_bgcolor=CHART_THEME["plot_bgcolor"],
        font=CHART_THEME["font"],
        xaxis=dict(gridcolor="#E2E8F0", zerolinecolor="#CBD5E1"),
        yaxis=dict(gridcolor="#E2E8F0", zerolinecolor="#CBD5E1"),
        margin=CHART_THEME["margin"],
        hoverlabel=dict(bgcolor="#0F172A", font_color="#FFFFFF", font_size=12)
    )
    return fig


# ==============================================================================
# 1. SYNCHRONIZED MULTI-VIEW DRILL-DOWN DASHBOARD (Image 2 Replica & Enhancement)
# ==============================================================================

def create_incident_multiview_dashboard(df: pd.DataFrame) -> Dict[str, go.Figure]:
    """
    Creates the synchronized multi-view charts modeled directly from Image 2:
    - Incidents by Category & Severity (Stacked Bar)
    - Contributing Cause (Pie/Donut)
    - Root Cause Distribution (Pie/Donut)
    - Trends over Time & Status (Time series bar)
    - Severity Distribution (Bar chart)
    - Incidents by Facility (Horizontal Bar)
    """
    figs = {}
    palette = ["#2563EB", "#0D9488", "#F59E0B", "#EF4444", "#8B5CF6", "#EC4899", "#10B981"]

    # 1. Incidents by Category & Severity
    if "Category" in df.columns and "Severity" in df.columns:
        cat_sev = df.groupby(["Category", "Severity"]).size().reset_index(name="Count")
        fig1 = px.bar(
            cat_sev, x="Category", y="Count", color="Severity",
            title="Incidents by Category & Severity",
            color_discrete_sequence=["#10B981", "#3B82F6", "#F59E0B", "#EF4444"],
            barmode="stack"
        )
        figs["category_severity"] = apply_white_theme(fig1)

    # 2. Contributing Cause (Donut)
    if "Contributing_Cause" in df.columns:
        cause_counts = df["Contributing_Cause"].value_counts().reset_index()
        cause_counts.columns = ["Cause", "Count"]
        fig2 = px.pie(
            cause_counts, values="Count", names="Cause",
            title="Contributing Cause Distribution",
            hole=0.4,
            color_discrete_sequence=px.colors.qualitative.Prism
        )
        fig2.update_traces(textposition="inside", textinfo="percent")
        figs["contributing_cause"] = apply_white_theme(fig2)

    # 3. Root Cause (Pie)
    if "Root_Cause" in df.columns:
        rc_counts = df["Root_Cause"].value_counts().reset_index()
        rc_counts.columns = ["Root_Cause", "Count"]
        fig3 = px.pie(
            rc_counts, values="Count", names="Root_Cause",
            title="Root Cause Breakdown",
            color_discrete_sequence=["#2563EB", "#0D9488", "#F59E0B", "#8B5CF6", "#EF4444", "#06B6D4", "#84CC16"]
        )
        fig3.update_traces(textposition="inside", textinfo="percent+label")
        figs["root_cause"] = apply_white_theme(fig3)

    # 4. Incident Trends and their Status
    date_col = next((c for c in df.columns if "date" in c.lower()), None)
    if date_col and "Status" in df.columns:
        df_copy = df.copy()
        df_copy[date_col] = pd.to_datetime(df_copy[date_col], errors="coerce")
        df_copy["Month_Year"] = df_copy[date_col].dt.strftime("%Y-%m")
        trend_df = df_copy.groupby(["Month_Year", "Status"]).size().reset_index(name="Count").sort_values("Month_Year")
        fig4 = px.bar(
            trend_df, x="Month_Year", y="Count", color="Status",
            title="Incident Trends and Status Timeline",
            color_discrete_map={"Closed": "#2563EB", "Open": "#EF4444"},
            barmode="group"
        )
        figs["incident_trends"] = apply_white_theme(fig4)

    # 5. Severity Distribution
    if "Severity" in df.columns:
        sev_counts = df["Severity"].value_counts().reset_index()
        sev_counts.columns = ["Severity", "Count"]
        sev_counts = sev_counts.sort_values("Severity")
        fig5 = px.bar(
            sev_counts, x="Severity", y="Count",
            title="Incidents Severity Count",
            color="Severity",
            color_discrete_sequence=["#10B981", "#3B82F6", "#F59E0B", "#EF4444"],
            text="Count"
        )
        fig5.update_traces(textposition="outside")
        figs["severity_counts"] = apply_white_theme(fig5)

    # 6. Incidents by Facility / Site
    site_col = next((c for c in df.columns if c.lower() in ["facility", "site", "location", "department"]), None)
    if site_col:
        fac_counts = df.groupby([site_col, "Severity"]).size().reset_index(name="Count") if "Severity" in df.columns else df[site_col].value_counts().reset_index()
        if "Severity" in df.columns:
            fig6 = px.bar(
                fac_counts, y=site_col, x="Count", color="Severity",
                orientation="h",
                title=f"Incidents by {site_col}",
                color_discrete_sequence=["#10B981", "#3B82F6", "#F59E0B", "#EF4444"]
            )
        else:
            fac_counts.columns = [site_col, "Count"]
            fig6 = px.bar(
                fac_counts, y=site_col, x="Count",
                orientation="h",
                title=f"Incidents by {site_col}",
                color_discrete_sequence=["#2563EB"]
            )
        figs["facility_breakdown"] = apply_white_theme(fig6)

    return figs


# ==============================================================================
# 2. GENERALIZED EDA CHARTS (Suitable for ANY dataset)
# ==============================================================================

def create_correlation_heatmap(df: pd.DataFrame) -> Optional[go.Figure]:
    """Generate Pearson Correlation Matrix Heatmap for numeric attributes."""
    num_df = df.select_dtypes(include=[np.number])
    if num_df.shape[1] < 2:
        return None

    corr = num_df.corr().round(2)
    fig = px.imshow(
        corr,
        text_auto=True,
        aspect="auto",
        color_continuous_scale="Blues",
        title="Feature Correlation Matrix"
    )
    return apply_white_theme(fig)


def create_distribution_plot(df: pd.DataFrame, column: str, color_col: Optional[str] = None) -> go.Figure:
    """Generate clean histogram / KDE distribution plot."""
    if pd.api.types.is_numeric_dtype(df[column]):
        fig = px.histogram(
            df, x=column, color=color_col,
            marginal="box",
            title=f"Distribution of {column}",
            color_discrete_sequence=px.colors.qualitative.Safe
        )
    else:
        counts = df[column].value_counts().reset_index()
        counts.columns = [column, "Count"]
        fig = px.bar(
            counts.head(15), x=column, y="Count",
            title=f"Frequency Breakdown of {column}",
            color_discrete_sequence=["#2563EB"]
        )
    return apply_white_theme(fig)


def create_box_plot(df: pd.DataFrame, y_col: str, x_col: Optional[str] = None) -> go.Figure:
    """Generate box plot for outlier analysis."""
    fig = px.box(
        df, x=x_col, y=y_col,
        color=x_col if x_col else None,
        points="outliers",
        title=f"Box Plot: {y_col}" + (f" grouped by {x_col}" if x_col else ""),
        color_discrete_sequence=px.colors.qualitative.Bold
    )
    return apply_white_theme(fig)


# ==============================================================================
# 3. DYNAMIC CUSTOM CHART BUILDER (Select X-Axis, Y-Axis, Color & Chart Type)
# ==============================================================================

def create_custom_chart(df: pd.DataFrame, chart_type: str, x_col: str, y_col: Optional[str] = None,
                        color_col: Optional[str] = None, agg_func: str = "None") -> go.Figure:
    """
    Build custom chart with full flexibility for X and Y axes across multiple chart types.
    """
    chart_type_lower = chart_type.lower()
    colors_seq = px.colors.qualitative.Vivid

    # Handle Aggregations if requested
    data_to_plot = df.copy()
    if agg_func != "None" and y_col and y_col in data_to_plot.columns and pd.api.types.is_numeric_dtype(data_to_plot[y_col]):
        group_cols = [x_col]
        if color_col and color_col != x_col and color_col in data_to_plot.columns:
            group_cols.append(color_col)
        
        if agg_func == "Sum":
            data_to_plot = data_to_plot.groupby(group_cols)[y_col].sum().reset_index()
        elif agg_func == "Mean":
            data_to_plot = data_to_plot.groupby(group_cols)[y_col].mean().reset_index()
        elif agg_func == "Count":
            data_to_plot = data_to_plot.groupby(group_cols)[y_col].count().reset_index()

    title_str = f"{chart_type}: {x_col}" + (f" vs {y_col}" if y_col else "")

    if "scatter" in chart_type_lower:
        fig = px.scatter(
            data_to_plot, x=x_col, y=y_col, color=color_col,
            trendline="ols" if (y_col and pd.api.types.is_numeric_dtype(data_to_plot[x_col]) and pd.api.types.is_numeric_dtype(data_to_plot[y_col])) else None,
            title=title_str,
            color_discrete_sequence=colors_seq
        )
    elif "bar" in chart_type_lower:
        fig = px.bar(
            data_to_plot, x=x_col, y=y_col, color=color_col,
            barmode="group",
            title=title_str,
            color_discrete_sequence=colors_seq
        )
    elif "line" in chart_type_lower:
        fig = px.line(
            data_to_plot, x=x_col, y=y_col, color=color_col,
            markers=True,
            title=title_str,
            color_discrete_sequence=colors_seq
        )
    elif "box" in chart_type_lower:
        fig = px.box(
            data_to_plot, x=x_col, y=y_col, color=color_col,
            points="all",
            title=title_str,
            color_discrete_sequence=colors_seq
        )
    elif "violin" in chart_type_lower:
        fig = px.violin(
            data_to_plot, x=x_col, y=y_col, color=color_col,
            box=True, points="all",
            title=title_str,
            color_discrete_sequence=colors_seq
        )
    elif "density" in chart_type_lower:
        fig = px.density_contour(
            data_to_plot, x=x_col, y=y_col, color=color_col,
            title=title_str
        )
    else:
        # Default Histogram
        fig = px.histogram(
            data_to_plot, x=x_col, y=y_col, color=color_col,
            marginal="rug",
            title=title_str,
            color_discrete_sequence=colors_seq
        )

    return apply_white_theme(fig)
