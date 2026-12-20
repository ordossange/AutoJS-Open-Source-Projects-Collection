"""
UI Styles and Custom CSS for AutoXLab Autonomous Data Science Agent
Provides clean white background theme with modern professional colored accents.
"""

import streamlit as st

def inject_custom_styles():
    """Inject modern CSS styles: White background, rich colored accents and badges."""
    custom_css = """
    <style>
    /* Main App Background - Pure White */
    .stApp {
        background-color: #FFFFFF !important;
        color: #1E293B !important;
        font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
    }

    /* Top Header & Navigation */
    header[data-testid="stHeader"] {
        background-color: #FFFFFF !important;
        border-bottom: 1px solid #E2E8F0;
    }

    /* Sidebar Styling */
    section[data-testid="stSidebar"] {
        background-color: #F8FAFC !important;
        border-right: 1px solid #E2E8F0;
    }
    
    section[data-testid="stSidebar"] .stMarkdown h1, 
    section[data-testid="stSidebar"] .stMarkdown h2,
    section[data-testid="stSidebar"] .stMarkdown h3 {
        color: #0F172A !important;
    }

    /* Headings */
    h1 {
        color: #0F172A !important;
        font-weight: 700 !important;
        letter-spacing: -0.02em;
    }
    h2 {
        color: #1E293B !important;
        font-weight: 600 !important;
        border-bottom: 2px solid #EEF2F6;
        padding-bottom: 6px;
        margin-top: 20px;
    }
    h3 {
        color: #334155 !important;
        font-weight: 600 !important;
    }

    /* Hero Banner */
    .hero-banner {
        background: linear-gradient(135deg, #2563EB 0%, #1D4ED8 50%, #0D9488 100%);
        color: #FFFFFF;
        padding: 24px 28px;
        border-radius: 14px;
        margin-bottom: 24px;
        box-shadow: 0 10px 25px -5px rgba(37, 99, 235, 0.2);
    }
    .hero-banner h1 {
        color: #FFFFFF !important;
        margin-bottom: 8px;
        font-size: 2.2rem;
    }
    .hero-banner p {
        color: #E2E8F0 !important;
        font-size: 1.05rem;
        margin: 0;
    }

    /* Metric Cards */
    .metric-card {
        background: #FFFFFF;
        border: 1px solid #E2E8F0;
        border-radius: 12px;
        padding: 16px 20px;
        box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.05);
        transition: transform 0.2s ease, box-shadow 0.2s ease;
    }
    .metric-card:hover {
        transform: translateY(-2px);
        box-shadow: 0 8px 15px -3px rgba(37, 99, 235, 0.12);
        border-color: #3B82F6;
    }
    .metric-title {
        font-size: 0.85rem;
        font-weight: 600;
        text-transform: uppercase;
        letter-spacing: 0.05em;
        color: #64748B;
        margin-bottom: 4px;
    }
    .metric-value {
        font-size: 1.8rem;
        font-weight: 700;
        color: #0F172A;
    }
    .metric-sub {
        font-size: 0.8rem;
        color: #059669;
        font-weight: 500;
    }

    /* Agent Architecture Card */
    .agent-card {
        background: #FFFFFF;
        border: 1px solid #CBD5E1;
        border-left: 5px solid #2563EB;
        border-radius: 10px;
        padding: 16px;
        margin-bottom: 14px;
        box-shadow: 0 2px 5px rgba(0,0,0,0.04);
    }
    .agent-card.prep { border-left-color: #3B82F6; }
    .agent-card.feat { border-left-color: #8B5CF6; }
    .agent-card.exp  { border-left-color: #F59E0B; }
    .agent-card.expl { border-left-color: #10B981; }

    /* Badges */
    .badge {
        display: inline-block;
        padding: 4px 10px;
        border-radius: 9999px;
        font-size: 0.75rem;
        font-weight: 600;
        margin-right: 6px;
        margin-bottom: 4px;
    }
    .badge-blue { background: #EFF6FF; color: #1D4ED8; border: 1px solid #BFDBFE; }
    .badge-purple { background: #FAF5FF; color: #6B21A8; border: 1px solid #E9D5FF; }
    .badge-amber { background: #FFFBEB; color: #B45309; border: 1px solid #FDE68A; }
    .badge-green { background: #ECFDF5; color: #047857; border: 1px solid #A7F3D0; }
    .badge-rose { background: #FFF1F2; color: #BE123C; border: 1px solid #FECDD3; }

    /* Custom Buttons */
    div.stButton > button {
        background: linear-gradient(180deg, #2563EB 0%, #1D4ED8 100%) !important;
        color: #FFFFFF !important;
        border: none !important;
        font-weight: 600 !important;
        border-radius: 8px !important;
        padding: 0.5rem 1.25rem !important;
        box-shadow: 0 2px 4px rgba(37, 99, 235, 0.25) !important;
        transition: all 0.2s ease-in-out !important;
    }
    div.stButton > button:hover {
        background: linear-gradient(180deg, #1D4ED8 0%, #1E40AF 100%) !important;
        box-shadow: 0 4px 10px rgba(37, 99, 235, 0.4) !important;
        transform: translateY(-1px) !important;
    }
    
    /* Secondary Action Buttons */
    div.stDownloadButton > button {
        background: linear-gradient(180deg, #0D9488 0%, #0F766E 100%) !important;
        color: #FFFFFF !important;
        border: none !important;
        font-weight: 600 !important;
        border-radius: 8px !important;
        box-shadow: 0 2px 4px rgba(13, 148, 136, 0.25) !important;
    }

    /* Tables */
    div[data-testid="stDataFrame"] {
        border: 1px solid #E2E8F0;
        border-radius: 10px;
        overflow: hidden;
        box-shadow: 0 1px 3px rgba(0,0,0,0.05);
    }
    
    /* Expander */
    .streamlit-expanderHeader {
        background-color: #F8FAFC !important;
        border: 1px solid #E2E8F0 !important;
        border-radius: 8px !important;
        color: #0F172A !important;
        font-weight: 600 !important;
    }
    
    /* Callout Boxes */
    .callout-info {
        background-color: #F0F9FF;
        border-left: 4px solid #0284C7;
        padding: 14px 18px;
        border-radius: 6px;
        color: #0C4A6E;
        margin: 12px 0;
    }
    .callout-success {
        background-color: #F0FDF4;
        border-left: 4px solid #16A34A;
        padding: 14px 18px;
        border-radius: 6px;
        color: #14532D;
        margin: 12px 0;
    }
    .callout-warning {
        background-color: #FFFBEB;
        border-left: 4px solid #F59E0B;
        padding: 14px 18px;
        border-radius: 6px;
        color: #78350F;
        margin: 12px 0;
    }
    </style>
    """
    st.markdown(custom_css, unsafe_allow_html=True)
