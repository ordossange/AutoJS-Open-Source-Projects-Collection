"""FastAPI integration for AutoJSON error aggregation.

This module provides a simple way to integrate AutoJSON error collection
into any FastAPI application.
"""

import logging
import traceback
from typing import Callable
from datetime import datetime, timezone

from fastapi import FastAPI, Request, Response
from starlette.middleware.base import BaseHTTPMiddleware
import httpx

logger = logging.getLogger(__name__)


def attach_autojson(
    app: FastAPI,
    aggregator_url: str = "http://localhost:9000",
    timeout: float = 1.0
) -> None:
    """Attach AutoJSON error collection to a FastAPI app.

    This function adds middleware and exception handlers to capture:
    - Unhandled exceptions (500 errors)
    - HTTP 5xx responses
    - Exception details with stack traces

    The integration is fail-safe: if the aggregator is unavailable,
    errors are logged but the app continues to function normally.

    Args:
        app: FastAPI application instance
        aggregator_url: URL of AutoJSON aggregator (default: http://localhost:9000)
        timeout: Request timeout in seconds (default: 1.0)

    Example:
        ```python
        from fastapi import FastAPI
        from integrations.fastapi_autojson import attach_autojson

        app = FastAPI()

        # Attach AutoJSON error collection
        attach_autojson(app)

        @app.get("/api/items")
        def get_items():
            # Any unhandled exceptions here will be sent to AutoJSON
            raise ValueError("Something went wrong!")
        ```
    """

    class AutoJSONMiddleware(BaseHTTPMiddleware):
        """Middleware to capture and send backend errors to AutoJSON."""

        async def dispatch(self, request: Request, call_next: Callable) -> Response:
            """Process request and capture any errors."""
            try:
                response = await call_next(request)

                # Check for 5xx status codes
                if response.status_code >= 500:
                    await self._send_error(
                        request=request,
                        status_code=response.status_code,
                        message=f"HTTP {response.status_code} response",
                        stack=None
                    )

                return response

            except Exception as exc:
                # Capture unhandled exception
                stack_trace = traceback.format_exc()
                await self._send_error(
                    request=request,
                    status_code=500,
                    message=f"{type(exc).__name__}: {str(exc)}",
                    stack=stack_trace
                )
                # Re-raise to let FastAPI handle it normally
                raise

        async def _send_error(
            self,
            request: Request,
            status_code: int,
            message: str,
            stack: str | None
        ) -> None:
            """Send error to AutoJSON aggregator.

            Args:
                request: FastAPI request object
                status_code: HTTP status code
                message: Error message
                stack: Stack trace (if available)
            """
            try:
                # Build error payload
                payload = {
                    "message": message,
                    "endpoint": request.url.path,
                    "method": request.method,
                    "status_code": status_code,
                    "stack": stack,
                    "severity": "error" if status_code >= 500 else "warning",
                    "timestamp": datetime.now(timezone.utc).isoformat()
                }

                # Send to aggregator (async, non-blocking)
                async with httpx.AsyncClient(timeout=timeout) as client:
                    await client.post(
                        f"{aggregator_url}/ingest/backend",
                        json=payload
                    )
                    logger.debug(f"Sent error to AutoJSON: {message[:50]}...")

            except Exception as e:
                # FAIL SAFE: Never crash the app due to aggregator issues
                logger.debug(f"Failed to send error to AutoJSON aggregator: {e}")

    # Add the middleware to the app
    app.add_middleware(AutoJSONMiddleware)
    logger.info(f"AutoJSON error collection enabled (aggregator: {aggregator_url})")


# Alternative: Exception handler approach (can be used instead of or with middleware)
def add_autojson_exception_handler(
    app: FastAPI,
    aggregator_url: str = "http://localhost:9000",
    timeout: float = 1.0
) -> None:
    """Add exception handler for AutoJSON (alternative to middleware).

    This approach only captures unhandled exceptions, not 5xx responses.
    Use this if you prefer more control or have existing middleware.

    Args:
        app: FastAPI application instance
        aggregator_url: URL of AutoJSON aggregator
        timeout: Request timeout in seconds

    Example:
        ```python
        from fastapi import FastAPI
        from integrations.fastapi_autojson import add_autojson_exception_handler

        app = FastAPI()

        # Add exception handler only
        add_autojson_exception_handler(app)
        ```
    """

    @app.exception_handler(Exception)
    async def autojson_exception_handler(request: Request, exc: Exception):
        """Capture exceptions and send to AutoJSON."""
        try:
            # Build error payload
            stack_trace = traceback.format_exc()
            payload = {
                "message": f"{type(exc).__name__}: {str(exc)}",
                "endpoint": request.url.path,
                "method": request.method,
                "status_code": 500,
                "stack": stack_trace,
                "severity": "error",
                "timestamp": datetime.now(timezone.utc).isoformat()
            }

            # Send to aggregator
            async with httpx.AsyncClient(timeout=timeout) as client:
                await client.post(
                    f"{aggregator_url}/ingest/backend",
                    json=payload
                )
                logger.debug(f"Sent exception to AutoJSON: {str(exc)[:50]}...")

        except Exception as e:
            # FAIL SAFE: Never crash due to aggregator issues
            logger.debug(f"Failed to send exception to AutoJSON: {e}")

        # Let FastAPI handle the exception normally
        from fastapi.responses import JSONResponse
        return JSONResponse(
            status_code=500,
            content={"detail": "Internal Server Error"}
        )

    logger.info(f"AutoJSON exception handler enabled (aggregator: {aggregator_url})")
