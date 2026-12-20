import os
import asyncio
import threading
import logging
from typing import Annotated, TypedDict, Optional
from langchain_aws import ChatBedrockConverse 
from langchain_core.messages import HumanMessage, AIMessage, SystemMessage
from langgraph.graph import StateGraph, START, END
from langgraph.graph.message import add_messages
from langgraph.prebuilt import ToolNode
from langgraph.checkpoint.memory import MemorySaver

# Configure logging for CloudWatch integration
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(name)s - %(levelname)s - %(message)s'
)
logger = logging.getLogger(__name__)

# Get environment variables
AWS_REGION = os.environ.get("AWS_REGION", "us-east-1")
DYNAMODB_TABLE = os.environ.get("DYNAMODB_TABLE", "GarageChatHistory")
USE_DYNAMODB = os.environ.get("USE_DYNAMODB", "false").lower() == "true"

# MCP Server Parameters for local development
server_params = StdioServerParameters(
    command="python",
    args=["mcp_server.py"]
)

# Initialize checkpointer
# Use MemorySaver for local development (default)
# Set USE_DYNAMODB=true to use DynamoDB checkpointing
if USE_DYNAMODB:
    from langgraph_checkpoint_dynamodb.saver import DynamoDBSaver
    checkpointer = DynamoDBSaver(
        checkpoints_table_name=DYNAMODB_TABLE,
        writes_table_name=DYNAMODB_TABLE,
        client_config={"region_name": AWS_REGION}
    )
    print(f"Using DynamoDB checkpointer with table: {DYNAMODB_TABLE}")
else:
    checkpointer = MemorySaver()
    print("Using in-memory checkpointer (set USE_DYNAMODB=true for DynamoDB)")

# System Prompt
system_prompt = """
You are 'The Foreman' at AutoXpress. 
1. DO NOT narrate your internal thoughts or tool usage (e.g., do not say 'Using check_inventory tool...'). 
2. Just perform the task quietly in the background. 
3. Only output the final, polite response to the customer.
4. If you need to confirm something, ask the user directly.
5. FIRST, use 'check_inventory' to verify parts availability.
6. If parts are OUT OF STOCK (quantity 0), STOP. Do NOT call 'book_appointment'. 
7. Inform the user clearly that the part must be ordered.
8. ONLY call 'book_appointment' if the part is in stock OR the user explicitly says 'proceed without parts'.
9. If the user only wants an appointment (no parts mentioned), then check 'get_tech_schedule'.
10. BEFORE booking, ALWAYS call 'final_booking_validation' to verify it's safe to proceed.
11. CRITICAL: When you successfully execute the 'book_appointment' tool and confirm the slot, you MUST append this exact tag at the very end of your response: [MPESA_PROMPT]
"""

# State Definition
class AgentState(TypedDict):
    messages: Annotated[list, add_messages]

# Global agent cache (for Lambda cold starts) with thread-safe access
_agent = None
_agent_lock = threading.Lock()

def get_agent(mcp_tools=None):
    """Get or create the LangGraph agent with DynamoDB checkpointing."""
    global _agent
    
    # Thread-safe double-checked locking
    if _agent is not None:
        return _agent
    
    with _agent_lock:
        # Double-check after acquiring lock
        if _agent is not None:
            return _agent
    
    # Validate MCP tools before creating agent
    if not mcp_tools or not isinstance(mcp_tools, list):
        raise ValueError("MCP tools must be a non-empty list")
    
    llm = ChatBedrockConverse(
        model_id="us.meta.llama3-1-70b-instruct-v1:0",
        region_name=AWS_REGION,
        temperature=0.0
    )
    
    llm_with_tools = llm.bind_tools(mcp_tools)

    def agent_node(state: AgentState):
        messages = state["messages"]
        if not any(isinstance(m, SystemMessage) for m in messages):
            messages = [SystemMessage(content=system_prompt)] + messages
        
        response = llm_with_tools.invoke(messages)
        return {"messages": [response]}

    # Conditional edge: check if last message has tool_calls
    def should_call_tools(state: AgentState) -> str:
        messages = state.get("messages", [])
        if not messages:
            return END
        last_message = messages[-1]
        # Check if the last message has tool_calls attribute and it's not empty
        if hasattr(last_message, 'tool_calls') and last_message.tool_calls:
            return "tools"
        return END
    
    workflow.add_edge(START, "agent")
    workflow.add_conditional_edges("agent", should_call_tools)
    workflow.add_edge("tools", "agent")
    
    # Compile with DynamoDB checkpointer for serverless memory
    with _agent_lock:
        _agent = workflow.compile(checkpointer=checkpointer)
    
    return _agent


async def create_foreman_agent(mcp_tools):
    """Create the foreman agent with MCP tools. Wrapper for compatibility with concierge_api."""
    # Reset the global agent to allow recreating with new tools
    global _agent
    with _agent_lock:
        _agent = None
    return get_agent(mcp_tools)

async def run_foreman_task(agent, messages_history: list, thread_id: str = "default"):
    """
    Takes the full chat history from the frontend and passes it to the agent.
    Uses DynamoDB checkpointer for session persistence.
    """
    import traceback
    formatted_messages = []
    
    # Convert JSON array into LangChain Message Objects
    for msg in messages_history:
        if msg.get("role") == "user":
            formatted_messages.append(HumanMessage(content=msg.get("content")))
        elif msg.get("role") == "assistant":
            formatted_messages.append(AIMessage(content=msg.get("content")))

    # Config with thread_id for checkpointing
    config = {"configurable": {"thread_id": thread_id}}
    
    inputs = {"messages": formatted_messages}
    final_message = ""
    
    try:
        # Execute the graph with checkpointing
        async for event in agent.astream(inputs, config, stream_mode="values"):
            message = event["messages"][-1]
            
            # Only return the final AI response
            if message.type == "ai" and not message.tool_calls and message.content:
                final_message = message.content
    except Exception as e:
        logger.error(f"Error in run_foreman_task: {e}")
        logger.error(traceback.format_exc())
        raise
                
    return final_message or "I'm checking that for you..."
