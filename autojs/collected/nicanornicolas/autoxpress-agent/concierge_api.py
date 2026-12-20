import asyncio
import os
import logging
from contextlib import asynccontextmanager
from typing import List, Dict, Any
from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from fastapi.responses import PlainTextResponse
from pydantic import BaseModel
from mcp.client.sse import sse_client
from mcp import ClientSession
from langchain_mcp_adapters.tools import load_mcp_tools

# Configure logging for CloudWatch integration
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(name)s - %(levelname)s - %(message)s'
)
logger = logging.getLogger(__name__)

# Import from our refactored foreman
from foreman import create_foreman_agent, run_foreman_task

# Global state to hold the active agent and session
app_state = {}

@asynccontextmanager
async def lifespan(app: FastAPI):
    # STARTUP: Connect to MCP Server via SSE
    logger.info("Connecting to MCP Sidecar via SSE...")
    
    # Get SSE URL from environment or use default
    # FastMCP SSE endpoint is typically at /sse
    sse_url = os.environ.get("MCP_SSE_URL", "http://localhost:8001/sse")
    logger.info(f"MCP SSE URL: {sse_url}")
    
    max_retries = 3
    retry_delay = 2
    last_error = None
    
    for attempt in range(max_retries):
        try:
            async with sse_client(sse_url) as (read, write):
                async with ClientSession(read, write) as session:
                    await session.initialize()
                    mcp_tools = await load_mcp_tools(session)
                    
                    # Create the agent with the live tools
                    app_state["agent"] = await create_foreman_agent(mcp_tools)
                    logger.info("Foreman Agent Initialized.")
                    
                    yield # The API runs while this block stays open
                    break
        except Exception as e:
            last_error = e
            logger.warning(f"MCP Connection attempt {attempt + 1}/{max_retries} failed: {e}")
            if attempt < max_retries - 1:
                await asyncio.sleep(retry_delay)
            continue
    else:
        # All retries exhausted
        logger.error(f"Failed to connect to MCP after {max_retries} attempts: {last_error}")
        raise RuntimeError(f"Failed to connect to MCP server: {last_error}")
    
    # SHUTDOWN: Connection closes automatically when block exits
    logger.info("MCP Sidecar Connection Closed.")

app = FastAPI(lifespan=lifespan)

# Configure CORS from environment variable (comma-separated list of origins)
# Validate origins to prevent security issues
cors_env = os.environ.get("CORS_ORIGINS", "http://localhost:3000")
cors_origins = [origin.strip() for origin in cors_env.split(",") if origin.strip()]

# Validate that origins are either localhost or properly formatted URLs
for origin in cors_origins:
    if not (origin.startswith("http://localhost") or origin.startswith("https://")):
        logger.warning(f"Potentially unsafe CORS origin detected: {origin}. Only http://localhost or https:// origins are recommended.")

app.add_middleware(
    CORSMiddleware,
    allow_origins=cors_origins,
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

class ChatRequest(BaseModel):
    messages: List[Dict[str, Any]]

@app.post("/chat")
async def chat_endpoint(request: ChatRequest):
    try:
        # Pass the entire history array for context/memory
        conversation_history = request.messages
        
        agent = app_state.get("agent")
        
        if not agent:
            raise HTTPException(status_code=503, detail="Agent not ready")
            
        # Run the agent with memory
        response = await run_foreman_task(agent, conversation_history)
        return PlainTextResponse(content=str(response))
        
    except Exception as e:
        logger.error(f"API Error: {e}")
        return PlainTextResponse(content=f"Foreman Error: {str(e)}", status_code=500)

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)
