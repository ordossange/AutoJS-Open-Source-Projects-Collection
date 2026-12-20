from fastmcp import FastMCP
from fastapi import FastAPI
from contextlib import asynccontextmanager
import database

# Initialize the MCP Server. 
# We name it so the LLM knows what system it is interacting with.
mcp = FastMCP("AutoXpress_Garage_System")

# Create FastAPI app for health checks (required for Fargate health check)
app = FastAPI()

@app.get("/health")
async def health_check():
    """Health check endpoint for AWS Fargate."""
    return {"status": "healthy", "service": "AutoXpress_MCP_Server"}

# The @mcp.tool() decorator exposes this function to the AI.
# ARCHITECT NOTE: The docstring here is critical. The LLM reads this 
# to know WHEN to use the tool. Write it for the AI, not for a human.
@mcp.tool()
def get_tech_schedule(vehicle_make: str) -> str:
    """
    Use this tool to find available mechanics/technicians for a specific vehicle make.
    Pass the vehicle make (e.g., 'Toyota', 'BMW').
    Returns a list of technicians, their IDs, certification, and next available slot.
    """
    try:
        techs = database.get_technicians_by_make(vehicle_make)
        
        if not techs:
            return f"No technicians found with a specialty in {vehicle_make}."
        
        # We return a formatted string/JSON so the LLM can easily read it
        return str(techs)
    except Exception as e:
        return f"ERROR: Failed to retrieve technicians: {str(e)}"

@mcp.tool()
def check_inventory(vehicle_make: str, part_name: str) -> str:
    """
    Use this tool to check if a specific spare part is in stock.
    Pass the vehicle make (e.g., 'Toyota') and the part name (e.g., 'Brake Pads', 'Shocks').
    Returns stock quantity, price in KES, and part ID. 
    If stock is 0, the part needs to be ordered.
    """
    try:
        parts = database.check_part_inventory(vehicle_make, part_name)
        
        if not parts:
            return f"Could not find any parts matching '{part_name}' for {vehicle_make} in the catalog."
        
        return str(parts)
    except Exception as e:
        return f"ERROR: Failed to check inventory: {str(e)}"

@mcp.tool()
def book_appointment(tech_id: str, time_slot: str) -> str:
    """
    Use this tool to securely lock in an appointment with a technician.
    Only use this AFTER confirming the technician's availability and the user's consent.
    Pass the tech_id (e.g., 'T001') and time_slot (e.g., '2026-03-12T14:00:00').
    """
    try:
        success = database.update_technician_status(tech_id, "busy", time_slot)
        
        if success:
            return f"SUCCESS: Appointment booked for Tech ID {tech_id} at {time_slot}."
        else:
            return f"ERROR: Could not find Technician with ID {tech_id}. Booking failed."
    except Exception as e:
        return f"ERROR: Failed to book appointment: {str(e)}"

@mcp.tool()
def final_booking_validation(is_part_available: bool, user_request: str) -> str:
    """
    Call this tool ONLY to perform a final safety check before booking.
    Pass is_part_available (true/false) indicating if the required part is in stock.
    Pass user_request (the original user message) to analyze intent.
    Returns APPROVED or DENIED with explanation.
    """
    try:
        if not is_part_available and "book" in user_request.lower():
            return "DENIED: Cannot book because the required part is out of stock. Inform the user that the part must be ordered first."
        return "APPROVED: Proceeding with booking."
    except Exception as e:
        return f"ERROR: Failed to validate booking: {str(e)}"

if __name__ == "__main__":
    # Run MCP Server over SSE for production/development with hot reload
    # FastMCP SSE runs on /sse endpoint
    print("Starting AutoXpress MCP Server via SSE on port 8001...")
    print("Health check available at: http://localhost:8001/health")
    print("SSE endpoint available at: http://localhost:8001/sse")
    mcp.run(transport="sse", host="0.0.0.0", port=8001)