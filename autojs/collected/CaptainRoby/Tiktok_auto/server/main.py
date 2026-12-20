from __future__ import annotations

import logging
import os

from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware

from .api import analyze, auth, control, crm, device, leads, live_feed
from .core.config import env_bool
from .core.logging import configure_app_logging, install_access_log_filter
from .core.runtime import agent

import uvicorn

app = FastAPI(title="Mobile Agent Brain")
logger = logging.getLogger("server.main")

# Enable CORS for the local dashboard and Android command center.
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

app.include_router(device.router)
app.include_router(analyze.router)
app.include_router(live_feed.router)
app.include_router(auth.router)
app.include_router(control.router)
app.include_router(leads.router)
app.include_router(crm.router)


@app.on_event("startup")
async def on_startup():
    # Apply logger levels after uvicorn config is ready, so app logs remain visible.
    configure_app_logging()
    install_access_log_filter()
    logger.info(
        "Logging configured. APP_LOG_LEVEL=%s UVICORN_ACCESS_LOG=%s",
        os.getenv("APP_LOG_LEVEL", "INFO"),
        "1" if env_bool("UVICORN_ACCESS_LOG", False) else "0",
    )
    # Re-run startup check once with final logging config to make diagnostics visible.
    if getattr(agent.vision, "startup_check_enabled", True):
        agent.vision.run_startup_health_check()


if __name__ == "__main__":
    uvicorn.run(
        app,
        host="0.0.0.0",
        port=8000,
        log_level=os.getenv("APP_LOG_LEVEL", "info").lower(),
        access_log=env_bool("UVICORN_ACCESS_LOG", False),
    )
