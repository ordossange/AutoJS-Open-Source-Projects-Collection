"""
AWS Lambda Handler for AutoXpress Foreman Agent
================================================
This handler receives requests from the Next.js frontend via Lambda Function URL
and routes them to the Foreman agent with DynamoDB checkpointing.
"""

import json
import asyncio
import os
import logging
import threading
from foreman import get_agent, run_foreman_task

# Import MCP tools - for Lambda, we load them directly
from langchain_mcp_adapters.tools import load_mcp_tools

# Configure logging for CloudWatch integration
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(name)s - %(levelname)s - %(message)s'
)
logger = logging.getLogger(__name__)

async def get_mcp_tools():
    """Load MCP tools - simplified for Lambda deployment."""
    # In Lambda, you have two options:
    # 1. Bundle MCP server tools directly
    # 2. Use HTTP-based MCP calls to Fargate
    # 
    # For hackathon speed, let's return direct tool functions:
    from database import (
        get_technicians_by_make,
        check_part_inventory,
        update_technician_status
    )
    
    # Return tools as LangChain tool objects
    from langchain_core.tools import tool
    
    @tool
    def get_tech_schedule(vehicle_make: str) -> str:
        """Find available technicians for a vehicle make."""
        techs = get_technicians_by_make(vehicle_make)
        return str(techs) if techs else f"No technicians for {vehicle_make}"
    
    @tool
    def check_inventory(vehicle_make: str, part_name: str) -> str:
        """Check if a part is in stock."""
        parts = check_part_inventory(vehicle_make, part_name)
        return str(parts) if parts else "Part not found"
    
    @tool
    def book_appointment(tech_id: str, time_slot: str) -> str:
        """Book an appointment with a technician."""
        success = update_technician_status(tech_id, "busy", time_slot)
        return "SUCCESS" if success else "ERROR"
    
    @tool
    def final_booking_validation(is_part_available: bool, user_request: str) -> str:
        """Validate if booking can proceed."""
        if not is_part_available and "book" in user_request.lower():
            return "DENIED"
        return "APPROVED"
    
    return [get_tech_schedule, check_inventory, book_appointment, final_booking_validation]

# Global tools cache with thread-safe access
_tools = None
_tools_lock = threading.Lock()

def get_tools():
    """Get or create MCP tools with thread-safe access."""
    global _tools
    if _tools is None:
        with _tools_lock:
            # Double-check after acquiring lock
            if _tools is None:
                _tools = asyncio.run(get_mcp_tools())
    return _tools

def handler(event, context):
    """
    Lambda handler for Function URL.
    Receives POST requests from Next.js frontend.
    """
    # Handle both direct POST and Lambda URL health checks
    if event.get("requestContext"):
        # This is a Lambda Function URL request
        http_method = event.get("requestContext", {}).get("http", {}).get("method")
        
        if http_method == "GET":
            return {
                "statusCode": 200,
                "headers": {"Content-Type": "application/json"},
                "body": json.dumps({"status": "healthy", "service": "AutoXpressForeman"})
            }
        
        if http_method == "POST":
            # Parse request body
            body = json.loads(event.get("body", "{}"))
            
            # Extract messages and session ID
            messages = body.get("messages", [])
            thread_id = body.get("sessionId", "default")
            
            # Use asyncio.run() for proper async handling
            try:
                # Get or create tools and agent synchronously
                tools = get_tools()
                agent = get_agent(tools)
                
                # Lambda Python runtime handles async properly - use asyncio.run() directly
                # This is the recommended approach for Lambda with Python 3.10+
                result = asyncio.run(
                    run_foreman_task(agent, messages, thread_id)
                )
                
                return {
                    "statusCode": 200,
                    "headers": {
                        "Content-Type": "application/json",
                        "Access-Control-Allow-Origin": os.environ.get("ALLOWED_ORIGIN", "")
                    },
                    "body": json.dumps({"response": result})
                }
            except Exception as e:
                logger.error(f"Lambda handler error: {str(e)}")
                return {
                    "statusCode": 500,
                    "headers": {
                        "Content-Type": "application/json",
                        "Access-Control-Allow-Origin": os.environ.get("ALLOWED_ORIGIN", "")
                    },
                    "body": json.dumps({"error": str(e)})
                }
    
    # Fallback for direct testing
    return {
        "statusCode": 200,
        "body": json.dumps({"message": "AutoXpress Foreman Lambda"})
    }
