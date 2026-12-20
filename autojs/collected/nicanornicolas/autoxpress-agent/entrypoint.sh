#!/bin/bash
# =============================================================================
# MCP Server Entrypoint Script
# =============================================================================
# This script starts the MCP Server with SSE transport for AWS Fargate.
# The MCP Server exposes tools for the Foreman AI agent.
# =============================================================================

set -e

echo "=============================================="
echo "AutoXpress MCP Server - Starting..."
echo "=============================================="

# Check transport mode
TRANSPORT=${MCP_TRANSPORT:-stdio}
echo "Transport: $TRANSPORT"
echo "=============================================="

# Run MCP Server
case "$TRANSPORT" in
    "sse")
        echo "Starting MCP Server with SSE transport on port 8001..."
        # Import mcp from mcp_server.py and run with SSE
        # Also starts FastAPI health check on port 8001
        exec python -c "
            import uvicorn
            import sys
            sys.path.insert(0, '/app')
            from mcp_server import mcp, app
            
            # Run both MCP SSE server and FastAPI health endpoint
            # Using uvicorn to manage both
            config = uvicorn.Config(
                app=app,
                host='0.0.0.0',
                port=8001,
                log_level='info'
            )
            server = uvicorn.Server(config)
            
            # Run MCP in background thread and FastAPI in main
            import threading
            mcp_thread = threading.Thread(
                target=lambda: mcp.run(transport='sse', host='0.0.0.0', port=8001),
                daemon=True
            )
            mcp_thread.start()
            
            # Run FastAPI (health check)
            server.run()
        "
        ;;
    "stdio"|*)
        echo "Starting MCP Server with stdio transport (development mode)..."
        exec python mcp_server.py
        ;;
esac
