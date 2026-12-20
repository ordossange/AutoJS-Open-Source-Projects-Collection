from typing import TypedDict, List, Dict, Any, Optional
import pandas as pd


class AgentLogEntry(TypedDict):
    timestamp: str
    agent: str
    status: str
    message: str
    details: Optional[Dict[str, Any]]


class DataScienceState(TypedDict, total=False):
    # Dataset information
    dataset_name: str
    raw_df: pd.DataFrame
    target_column: Optional[str]
    problem_type: str  # 'binary_classification', 'multiclass_classification', 'regression'
    
    # Data Preparation Agent outputs
    data_is_clean: bool
    skip_data_prep: bool
    data_prep_force_skipped: bool  # True when skipped via "Force Skip Data Preparation"
    data_profile: Dict[str, Any]
    prep_actions_taken: List[str]
    prepared_df: pd.DataFrame
    
    # Feature Engineering & Selection Agent outputs
    feature_actions_taken: List[str]
    created_features: List[str]
    selected_features: List[str]
    scaling_method_used: str
    encoding_summary: Dict[str, str]
    engineered_df: pd.DataFrame

    # Feature Engineering skip routing (Force Skip Feature Engineering)
    skip_feature_engineering: bool
    skip_feature_eng: bool  # backward-compatible alias of skip_feature_engineering
    force_skip_feature_engineering: bool
    experiment_input_df: pd.DataFrame  # dataset handed to the Experiment Agent
    
    # Experiment Agent outputs
    train_test_split_ratio: float
    model_leaderboard: List[Dict[str, Any]]
    best_model_name: str
    best_model_metrics: Dict[str, Any]
    best_model_pipeline: Any
    trained_models_dict: Dict[str, Any]
    confusion_matrix_data: Optional[Dict[str, Any]]
    residuals_data: Optional[Dict[str, Any]]
    roc_curve_data: Optional[Dict[str, Any]]
    recommendation_report: str
    X_train: Any
    X_test: Any
    y_train: Any
    y_test: Any

    # Experiment evaluation / optimization loop
    experiment_satisfactory: bool
    optimization_history: List[Dict[str, Any]]
    satisfaction_threshold: float
    max_optimization_loops: int
    re_engineering_loops: int
    feature_engineering_attempts: int
    awaiting_fe_retry: bool
    awaiting_exp_retry: bool
    
    # Explainability & Reporting Agent outputs
    feature_importance_df: Optional[pd.DataFrame]
    shap_feature_importance_df: Optional[pd.DataFrame]
    lime_feature_importance_df: Optional[pd.DataFrame]
    shap_values_summary: Optional[Dict[str, Any]]
    exported_pdf_path: Optional[str]
    exported_notebook_path: Optional[str]
    exported_html_path: Optional[str]
    exported_model_path: Optional[str]
    
    # Orchestration & Human in the loop
    current_step: str
    human_approved_steps: Dict[str, bool]
    agent_logs: List[AgentLogEntry]
    llm_provider: str
    checkpoints: Dict[str, Any]

