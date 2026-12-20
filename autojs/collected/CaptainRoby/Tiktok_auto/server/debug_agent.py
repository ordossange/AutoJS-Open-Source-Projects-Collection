"""Legacy compatibility entrypoint.

All backend features are unified in `server.main`.
This module is kept only to avoid breaking existing commands/services
that still use `python -m server.debug_agent`.
"""

from .main import app

if __name__ == "__main__":
    import uvicorn

    uvicorn.run(app, host="0.0.0.0", port=8000)
