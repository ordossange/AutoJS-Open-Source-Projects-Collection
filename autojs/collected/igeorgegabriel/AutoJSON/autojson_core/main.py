"""FastAPI application for AutoJSON error aggregation."""

import logging
import os
from pathlib import Path
from fastapi import FastAPI, HTTPException, status, Query
from fastapi.responses import JSONResponse

from .models import FrontendErrorInput, BackendErrorInput
from .config import FilterConfig
from .filters import ErrorFilter
from .store import ErrorStore

# Configure logging
logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s - %(name)s - %(levelname)s - %(message)s"
)
logger = logging.getLogger(__name__)

# Initialize components
app = FastAPI(
    title="AutoJSON Error Aggregator",
    description="Local error aggregation system for LLM debugging context",
    version="0.1.0"
)

# Global instances (initialized on startup)
config: FilterConfig
error_filter: ErrorFilter
error_store: ErrorStore


@app.on_event("startup")
async def startup_event():
    """Initialize components on startup."""
    global config, error_filter, error_store

    logger.info("Starting AutoJSON aggregator...")

    # Load filter configuration
    config = FilterConfig()

    # Initialize error filter
    error_filter = ErrorFilter(
        frontend_config=config.get_frontend_config(),
        backend_config=config.get_backend_config()
    )

    # Initialize error store with custom path if provided
    project_path = os.environ.get('AUTOJSON_PROJECT_PATH')
    if project_path:
        store_path = Path(project_path) / ".autojson_debug_context.json"
        logger.info(f"Using project path: {project_path}")
        error_store = ErrorStore(store_path=store_path)
    else:
        logger.info("No project path specified, using current directory")
        error_store = ErrorStore()

    logger.info("AutoJSON aggregator ready on http://localhost:9000")


@app.on_event("shutdown")
async def shutdown_event():
    """Flush any pending changes on shutdown."""
    global error_store

    logger.info("Shutting down AutoJSON aggregator...")

    # Force flush any pending changes
    if error_store:
        error_store.flush_if_needed(force=True)
        logger.info("Flushed pending changes to disk")

    logger.info("AutoJSON aggregator shutdown complete")


@app.get("/")
async def root():
    """Health check endpoint."""
    return {
        "service": "AutoJSON Error Aggregator",
        "status": "running",
        "version": "0.1.0"
    }


@app.post("/ingest/frontend", status_code=status.HTTP_202_ACCEPTED)
async def ingest_frontend_error(error: FrontendErrorInput):
    """Ingest a frontend error.

    Args:
        error: Frontend error payload

    Returns:
        Acceptance status
    """
    try:
        # Apply filters
        if error_filter.should_keep_frontend_error(error):
            error_store.add_frontend_error(error)
            logger.info(f"Accepted frontend error: {error.message[:50]}...")
            return {"status": "accepted", "action": "stored"}
        else:
            logger.debug(f"Filtered frontend error: {error.message[:50]}...")
            return {"status": "accepted", "action": "filtered"}

    except Exception as e:
        logger.error(f"Error processing frontend error: {e}")
        raise HTTPException(
            status_code=status.HTTP_500_INTERNAL_SERVER_ERROR,
            detail="Failed to process error"
        )


@app.post("/ingest/backend", status_code=status.HTTP_202_ACCEPTED)
async def ingest_backend_error(error: BackendErrorInput):
    """Ingest a backend error.

    Args:
        error: Backend error payload

    Returns:
        Acceptance status
    """
    try:
        # Apply filters
        if error_filter.should_keep_backend_error(error):
            error_store.add_backend_error(error)
            logger.info(f"Accepted backend error: {error.message[:50]}... on {error.endpoint}")
            return {"status": "accepted", "action": "stored"}
        else:
            logger.debug(f"Filtered backend error: {error.message[:50]}...")
            return {"status": "accepted", "action": "filtered"}

    except Exception as e:
        logger.error(f"Error processing backend error: {e}")
        raise HTTPException(
            status_code=status.HTTP_500_INTERNAL_SERVER_ERROR,
            detail="Failed to process error"
        )


@app.get("/context")
async def get_debug_context(include_resolved: bool = Query(default=False, description="Include resolved/stale errors")):
    """Retrieve current debug context (for debugging aggregator itself).

    Returns:
        Current debug context
    """
    try:
        return error_store.get_context_view(include_resolved=include_resolved)
    except Exception as e:
        logger.error(f"Error retrieving debug context: {e}")
        raise HTTPException(
            status_code=status.HTTP_500_INTERNAL_SERVER_ERROR,
            detail="Failed to retrieve context"
        )


@app.post("/reload-config")
async def reload_config():
    """Reload filter configuration from disk.

    Returns:
        Reload status
    """
    try:
        global error_filter
        config.reload()
        error_filter = ErrorFilter(
            frontend_config=config.get_frontend_config(),
            backend_config=config.get_backend_config()
        )
        logger.info("Configuration reloaded")
        return {"status": "success", "message": "Configuration reloaded"}
    except Exception as e:
        logger.error(f"Error reloading config: {e}")
        raise HTTPException(
            status_code=status.HTTP_500_INTERNAL_SERVER_ERROR,
            detail="Failed to reload configuration"
        )


if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="localhost", port=9000, log_level="info")
