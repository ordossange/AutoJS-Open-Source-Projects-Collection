# Foreman - Agentic Automotive Service Concierge

<p align="center">
  <img src="https://img.shields.io/badge/AI-Llama%203.1%2070B-orange?style=for-the-badge" alt="AI Model">
  <img src="https://img.shields.io/badge/Orchestration-LangGraph-blue?style=for-the-badge" alt="Orchestration">
  <img src="https://img.shields.io/badge/Protocol-MCP-green?style=for-the-badge" alt="MCP Protocol">
  <img src="https://img.shields.io/badge/Backend-FastAPI-red?style=for-the-badge" alt="FastAPI">
  <img src="https://img.shields.io/badge/Frontend-Next.js-black?style=for-the-badge" alt="Next.js">
</p>

> **Welcome to AutoXpress.** This is the onboarding document for the next engineer. Read carefully—the architecture here is designed to scale.

---

## Table of Contents

1. [Executive Summary](#executive-summary)
2. [Architectural Philosophy](#architectural-philosophy)
3. [Tech Stack](#tech-stack)
4. [Directory Layout](#directory-layout)
5. [System Architecture](#system-architecture)
6. [Getting Started](#getting-started)
7. [Component Deep Dive](#component-deep-dive)
8. [How to Extend](#how-to-extend)
9. [API Reference](#api-reference)
10. [Database Schema](#database-schema)
11. [Production Deployment](#production-deployment)
12. [Security Considerations](#security-considerations)
13. [Troubleshooting](#troubleshooting)
14. [Contributing](#contributing)
15. [License](#license)

---

## Executive Summary

**Foreman** is an AI-powered automotive service concierge that serves as the intelligent intermediary between customers and a workshop. It combines large language model intelligence with structured tool-calling to handle:

- **Parts Availability Checks** - Verify inventory in real-time
- **Technician Scheduling** - Match vehicles with appropriate specialists
- **Appointment Booking** - Securely lock in service slots
- **Service Validation** - Ensure safe and compliant bookings

The system uses a **Sidecar Pattern** to decouple AI logic from data access, **A2A (Agent-to-Agent)** communication between frontend and backend, and **MCP (Model Context Protocol)** as a universal standard for tool integration.

---

## Architectural Philosophy

### Sidecar Pattern

The AI logic and Data Access are completely decoupled. The MCP server acts as a "sidecar" to the main agent, handling all database and API interactions. This separation allows:

- Independent scaling of AI and data layers
- Easy swapping of backend data sources (SQL, REST, ERP)
- Better security through clear boundaries
- Simplified testing of each component in isolation

### A2A (Agent-to-Agent) Communication

```
┌─────────────────────┐         ┌─────────────────────┐
│   Frontend          │         │   Backend           │
│   Concierge         │◄───────►│   Foreman           │
│   (User Interface)  │   A2A   │   (AI Agent)        │
└─────────────────────┘         └─────────────────────┘
                                         │
                                         ▼
                                ┌─────────────────────┐
                                │   MCP Server        │
                                │   (Data Access      │
                                │    Sidecar)         │
                                └─────────────────────┘
```

- **Frontend Concierge** - Manages the user interaction, chat UI, and message history
- **Backend Foreman** - Manages the workshop database, business logic, and AI orchestration

### MCP Protocol (Model Context Protocol)

A universal standard that connects the AI Brain to any data source. The MCP server exposes tools that the LLM can call dynamically—no hardcoded function definitions in the agent.

---

## Tech Stack

| Layer             | Technology                                      | Purpose                                                                |
| ----------------- | ----------------------------------------------- | ---------------------------------------------------------------------- |
| **AI Brain**      | Meta Llama 3.1 70B via AWS Bedrock Converse API | Large language model for natural language understanding and generation |
| **Orchestration** | LangGraph                                       | State machine logic for agent workflow management                      |
| **Integration**   | MCP SDK (Python)                                | Universal protocol for tool discovery and execution                    |
| **Backend**       | FastAPI                                         | Serverless-ready Python web framework                                  |
| **Frontend**      | Next.js 16 + Vercel AI SDK                      | React-based chat widget with streaming UI                              |
| **Database**      | JSON file-based (mock)                          | Workshop data storage (technicians, inventory)                         |

### Key Dependencies

**Backend (Python)**

```
langchain-aws>=0.1.0
langgraph>=0.2.0
mcp>=1.0.0
fastmcp>=0.1.0
fastapi>=0.100.0
uvicorn>=0.25.0
pydantic>=2.0.0
```

**Frontend (JavaScript/TypeScript)**

```
next>=16.0.0
ai>=6.0.0
@ai-sdk/react>=3.0.0
react>=19.0.0
framer-motion>=12.0.0
lucide-react>=0.577.0
```

---

## Directory Layout

```
autoxpress-agent/
├── foreman.py                 # The "Brain" - AI agent with system prompts and state machine
├── concierge_api.py           # The "API Gateway" - FastAPI endpoints for the UI
├── mcp_server.py              # The "Data Layer" - Tool definitions for the AI
├── database.py                # Database access layer (JSON-based)
├── mock_db.json               # Mock database with technicians and inventory
├── test_auth.py               # Authentication tests
├── autoxpress-ui/             # The "Face" - React-based chat interface
│   ├── src/
│   │   └── app/
│   │       ├── page.tsx      # Main chat page with Vercel AI SDK
│   │       ├── layout.tsx     # Root layout
│   │       └── globals.css    # Global styles
│   ├── package.json           # Node.js dependencies
│   ├── next.config.ts         # Next.js configuration
│   └── tsconfig.json          # TypeScript configuration
└── plans/                     # Architecture and planning documents
```

---

## System Architecture

### High-Level Data Flow

```mermaid
sequenceDiagram
    participant User
    participant Frontend
    participant FastAPI
    participant LangGraph
    participant MCP
    participant Database

    User->>Frontend: Sends message
    Frontend->>FastAPI: POST /chat with message history
    FastAPI->>LangGraph: Invoke agent with messages
    LangGraph->>MCP: Discover available tools
    MCP->>LangGraph: Return tool list

    rect rgb(240, 248, 255)
        Note over LangGraph,MCP: Agent Tool Execution Loop
        LangGraph->>MCP: Check inventory (check_inventory)
        MCP->>Database: Query parts
        Database-->>MCP: Return results
        MCP-->>LangGraph: Tool result

        alt Part available
            LangGraph->>MCP: Get technician schedule (get_tech_schedule)
            MCP->>Database: Query technicians
            Database-->>MCP: Return technicians
            MCP-->>LangGraph: Tool result

            LangGraph->>MCP: Validate booking (final_booking_validation)
            MCP-->>LangGraph: Validation result

            LangGraph->>MCP: Book appointment (book_appointment)
            MCP->>Database: Update technician status
            Database-->>MCP: Confirmation
            MCP-->>LangGraph: Booking confirmation
        else Part out of stock
            LangGraph->>LangGraph: Skip booking, inform user
        end
    end

    LangGraph-->>FastAPI: Return final response
    FastAPI-->>Frontend: Stream response
    Frontend-->>User: Display message
```

### Component Interactions

1. **User** interacts with the **Frontend Chat UI**
2. **Frontend** sends message history to **FastAPI Backend**
3. **FastAPI** invokes the **LangGraph Agent**
4. **LangGraph Agent** discovers tools from **MCP Server**
5. **MCP Server** executes tools against the **Database**
6. **Response** flows back through the chain to the **User**

---

## Getting Started

### Prerequisites

- **Python 3.11+** with pip
- **Node.js 18+** with npm
- **AWS Account** with Bedrock access (for Llama 3.1)
- **AWS Credentials** configured (environment variables or AWS CLI)

### Backend Setup

1. **Clone the repository**

   ```bash
   cd d:/NYERERE-PROJECTS/autoxpress-agent
   ```

2. **Create a virtual environment**

   ```bash
   python -m venv venv
   source venv/bin/activate  # On Windows: venv\Scripts\activate
   ```

3. **Install Python dependencies**

   ```bash
   pip install langchain-aws langgraph mcp fastmcp fastapi uvicorn pydantic
   ```

4. **Configure AWS credentials**

   ```bash
   # Option 1: Environment variables
   export AWS_ACCESS_KEY_ID="your-access-key"
   export AWS_SECRET_ACCESS_KEY="your-secret-key"
   export AWS_DEFAULT_REGION="us-east-1"

   # Option 2: AWS CLI (recommended)
   aws configure
   ```

5. **Start the MCP Server (for local development)**

   ```bash
   python mcp_server.py
   ```

6. **Start the FastAPI Backend**

   ```bash
   python concierge_api.py
   ```

   The API will be available at `http://localhost:8000`

### Frontend Setup

1. **Navigate to the UI directory**

   ```bash
   cd autoxpress-ui
   ```

2. **Install dependencies**

   ```bash
   npm install
   ```

3. **Start the development server**

   ```bash
   npm run dev
   ```

4. **Open the application**
   Navigate to `http://localhost:3000` in your browser

### Testing the Integration

1. Ensure the FastAPI backend is running on port 8000
2. Ensure the Next.js frontend is running on port 3000
3. Open `http://localhost:3000` in your browser
4. Try typing: "I need brake pads for my Toyota"
5. The agent will check inventory, find available technicians, and offer to book an appointment

---

## Component Deep Dive

### 1. foreman.py - The Brain

This file contains the LangGraph state machine and system prompts that define the AI agent's behavior.

**Key Components:**

- **`system_prompt`** (lines 16-29): Defines the agent's operating rules
  - No internal thought narration
  - Check inventory before booking
  - Stop if parts are out of stock
  - Append `[MPESA_PROMPT]` tag to booking confirmations

- **`AgentState`** (lines 32-33): TypedDict for LangGraph state
  - Contains message history with type annotations

- **`create_foreman_agent()`** (lines 35-61): Factory function
  - Creates ChatBedrockConverse LLM instance
  - Binds MCP tools to the LLM
  - Defines agent and tool nodes
  - Sets up conditional edges for tool execution

- **`run_foreman_task()`** (lines 64-89): Main entry point
  - Accepts message history from API
  - Converts Vercel AI SDK format to LangChain messages
  - Executes the graph asynchronously
  - Returns the final AI response

**System Prompt Rules (Critical):**

```
1. DO NOT narrate internal thoughts or tool usage
2. Just perform the task quietly in the background
3. Only output the final, polite response to the customer
4. If you need to confirm something, ask the user directly
5. FIRST, use 'check_inventory' to verify parts availability
6. If parts are OUT OF STOCK (quantity 0), STOP. Do NOT call 'book_appointment'
7. Inform the user clearly that the part must be ordered
8. ONLY call 'book_appointment' if the part is in stock OR user says 'proceed without parts'
9. If user only wants appointment (no parts), then check 'get_tech_schedule'
10. BEFORE booking, ALWAYS call 'final_booking_validation'
11. When booking succeeds, append [MPESA_PROMPT] to response
```

### 2. concierge_api.py - The API Gateway

FastAPI application that exposes endpoints for the frontend UI.

**Key Components:**

- **`lifespan` context manager** (lines 18-34): Startup/shutdown lifecycle
  - Opens MCP stdio connection on startup
  - Initializes the agent with discovered tools
  - Closes connection on shutdown

- **`/chat` endpoint** (lines 49-66): Main conversation endpoint
  - Accepts POST requests with message history
  - Returns plain text responses
  - Handles errors gracefully

- **CORS Middleware** (lines 38-44): Configured for localhost:3000

### 3. mcp_server.py - The Data Layer

MCP server that exposes workshop tools to the AI agent.

**Available Tools:**

| Tool                       | Function                            | Parameters                          | Returns                               |
| -------------------------- | ----------------------------------- | ----------------------------------- | ------------------------------------- |
| `check_inventory`          | Check if a part is in stock         | `vehicle_make`, `part_name`         | Stock quantity, price (KES), part ID  |
| `get_tech_schedule`        | Find technicians for a vehicle make | `vehicle_make`                      | List of technicians with availability |
| `book_appointment`         | Lock in an appointment              | `tech_id`, `time_slot`              | Confirmation or error                 |
| `final_booking_validation` | Safety check before booking         | `is_part_available`, `user_request` | APPROVED or DENIED                    |

**Tool Definition Pattern:**

```python
@mcp.tool()
def tool_name(param1: str, param2: str) -> str:
    """
    Use this tool to [what it does].
    Pass [parameter description].
    Returns [what it returns].
    """
    # Implementation
    return result
```

> **ARCHITECT NOTE:** The docstring is critical. The LLM reads this to know WHEN to use the tool. Write it for the AI, not for a human.

### 4. database.py - Database Access Layer

JSON-based database operations for technicians and inventory.

**Functions:**

- **`get_technicians_by_make(make: str)`**: Fetch technicians specialized in a specific car make
- **`check_part_inventory(make: str, part_keyword: str)`**: Search for parts by keyword and vehicle make
- **`update_technician_status(tech_id: str, new_status: str, new_time: str)`**: Update technician booking status

### 5. mock_db.json - Workshop Data

Contains mock data for:

- **Technicians**: 10 technicians with specialties in Toyota, BMW, Nissan, Mercedes-Benz, Subaru, Honda, Volkswagen, Isuzu, and Mazda
- **Inventory**: 16 parts with stock levels, prices in KES, and warehouse locations

---

## How to Extend

### Adding a New Capability

**Step 1: Define a new tool in mcp_server.py**

```python
@mcp.tool()
def new_tool_name(param1: str, param2: str) -> str:
    """
    Use this tool to [description].
    Pass [parameters].
    Returns [what it returns].
    """
    # Implementation
    return result
```

**Step 2: Add a rule in the system_prompt (foreman.py)**

Update the `system_prompt` string to instruct the agent when to use the new tool:

```python
system_prompt = """
... existing rules ...
12. Use 'new_tool_name' when [condition].
"""
```

**Step 3: Restart the backend**

The agent will discover the tool dynamically on next startup. No restart of the UI is required.

> **Note:** The MCP connection is established on FastAPI startup via the `lifespan` context manager. Any changes to tools require restarting `concierge_api.py`.

### Adding a New Vehicle Make

1. Add technicians in `mock_db.json` with the new specialty
2. Add compatible parts to the inventory section
3. Restart the backend

### Connecting to a Real Garage API

Replace the database functions in `database.py` with actual API calls:

```python
def get_technicians_by_make(make: str) -> List[Dict]:
    # Replace with actual API call
    response = requests.get(f"https://garage-api.example.com/technicians?specialty={make}")
    return response.json()
```

---

## API Reference

### POST /chat

Send a chat message to the Foreman agent.

**Request:**

```json
{
  "messages": [
    {
      "role": "user",
      "content": "I need brake pads for my Toyota"
    },
    {
      "role": "assistant",
      "content": "I'd be happy to help you find brake pads for your Toyota. Let me check our inventory."
    }
  ]
}
```

**Response:**

```text
Great news! We have Toyota Genuine Brake Pads in stock. Here's what I found:

- Part: Toyota Genuine Brake Pads
- Price: KES 8,500
- Stock: 4 units available
- Location: Thika Main Store

Would you like me to check availability for a technician and book an appointment? [MPESA_PROMPT]
```

### GET /health (Optional)

Health check endpoint for container orchestration.

---

## Database Schema

### Technicians

```json
{
  "id": "T001",
  "name": "Maina",
  "specialty": "Toyota",
  "status": "busy",
  "next_available_slot": "2026-03-12T14:00:00",
  "certification": "Master Tech"
}
```

| Field                 | Type     | Description                     |
| --------------------- | -------- | ------------------------------- |
| `id`                  | string   | Unique technician identifier    |
| `name`                | string   | Technician's name               |
| `specialty`           | string   | Vehicle make specialization     |
| `status`              | string   | "busy" or "free"                |
| `next_available_slot` | ISO 8601 | Next available appointment time |
| `certification`       | string   | Technical certification level   |

### Inventory

```json
{
  "part_id": "P-TY-01",
  "name": "Toyota Genuine Brake Pads",
  "compatible_makes": ["Toyota", "Lexus"],
  "stock_quantity": 4,
  "price_kes": 8500,
  "location": "Thika_Main_Store"
}
```

| Field              | Type    | Description                      |
| ------------------ | ------- | -------------------------------- |
| `part_id`          | string  | Unique part identifier           |
| `name`             | string  | Part name                        |
| `compatible_makes` | array   | List of compatible vehicle makes |
| `stock_quantity`   | integer | Number of units in stock         |
| `price_kes`        | integer | Price in Kenyan Shillings        |
| `location`         | string  | Warehouse/store location         |

---

## Production Deployment

### Containerization

Create a `Dockerfile` for the backend:

```dockerfile
FROM python:3.11-slim

WORKDIR /app

# Install system dependencies
RUN apt-get update && apt-get install -y \
    gcc \
    && rm -rf /var/lib/apt/lists/*

# Copy and install Python dependencies
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

# Copy application code
COPY . .

# Set environment variables
ENV PYTHONUNBUFFERED=1
ENV AWS_DEFAULT_REGION=us-east-1

# Run the application
CMD ["uvicorn", "concierge_api:app", "--host", "0.0.0.0", "--port", "8000"]
```

Create `requirements.txt`:

```
langchain-aws>=0.1.0
langgraph>=0.2.0
mcp>=1.0.0
fastmcp>=0.1.0
fastapi>=0.100.0
uvicorn>=0.25.0
pydantic>=2.0.0
requests>=2.31.0
```

### Infrastructure Options

| Platform         | Service              | Use Case                          |
| ---------------- | -------------------- | --------------------------------- |
| **AWS**          | Fargate              | Containerized deployment with ECS |
| **AWS**          | Lambda + API Gateway | Serverless deployment             |
| **Google Cloud** | Cloud Run            | Managed container platform        |
| **Railway**      | Railway              | Quick deployment for prototypes   |

### Environment Variables

Never hardcode API keys or credentials. Always use environment variables:

| Variable                | Description                   | Required            |
| ----------------------- | ----------------------------- | ------------------- |
| `AWS_ACCESS_KEY_ID`     | AWS access key for Bedrock    | Yes                 |
| `AWS_SECRET_ACCESS_KEY` | AWS secret key for Bedrock    | Yes                 |
| `AWS_DEFAULT_REGION`    | AWS region for Bedrock        | Yes                 |
| `GARAGE_API_URL`        | URL for garage management API | No (for production) |
| `GARAGE_API_KEY`        | API key for garage system     | No (for production) |

### Deployment Checklist

- [ ] Configure AWS credentials securely
- [ ] Set up environment variables in deployment platform
- [ ] Build Docker image
- [ ] Deploy to target platform
- [ ] Configure CORS for production domain
- [ ] Set up health checks
- [ ] Configure logging and monitoring
- [ ] Test end-to-end flow

---

## Security Considerations

### Critical Security Rules

1. **Never hardcode API keys** - Use environment variables only
2. **Validate all inputs** - Use Pydantic models for request validation
3. **Implement rate limiting** - Protect against abuse
4. **Use HTTPS in production** - Enable TLS/SSL
5. **Rotate credentials** - Regularly update AWS keys
6. **Least privilege** - Use IAM roles with minimal permissions

### AWS Bedrock Permissions

Create an IAM policy with only the required Bedrock permissions:

```json
{
  "Version": "2012-10-17",
  "Statement": [
    {
      "Effect": "Allow",
      "Action": ["bedrock:InvokeModel", "bedrock:ListFoundationModels"],
      "Resource": "arn:aws:bedrock:us-east-1::foundation-model/us.meta.llama3-1-70b-instruct-v1:0"
    }
  ]
}
```

### Input Validation

All user inputs are validated through Pydantic models in the FastAPI application. The agent also performs its own validation through the `final_booking_validation` tool.

---

## Troubleshooting

### Common Issues

| Issue                    | Cause                          | Solution                                            |
| ------------------------ | ------------------------------ | --------------------------------------------------- |
| "Agent not ready"        | MCP connection not established | Restart `concierge_api.py`                          |
| "Tool not found"         | MCP tools not loaded           | Check MCP server is running                         |
| AWS authentication error | Missing or invalid credentials | Configure AWS credentials                           |
| CORS error               | Frontend domain not allowed    | Update CORS middleware in `concierge_api.py`        |
| Parts not found          | Case sensitivity in search     | Use case-insensitive matching (already implemented) |

### Debug Mode

Enable debug logging by adding:

```python
import logging
logging.basicConfig(level=logging.DEBUG)
```

### Checking MCP Tools

To see which tools are loaded:

```python
# In foreman.py, after loading tools:
print(f"Loaded tools: {[tool.name for tool in mcp_tools]}")
```

---

## Contributing

### Development Workflow

1. **Fork** the repository
2. **Create** a feature branch: `git checkout -b feature/new-feature`
3. **Make** your changes
4. **Test** locally
5. **Commit** with clear messages
6. **Push** to your fork
7. **Submit** a pull request

### Code Style

- **Python**: Follow PEP 8
- **TypeScript**: Follow ESLint rules
- **Commit Messages**: Use conventional commits

### Testing

Run backend tests:

```bash
python -m pytest test_auth.py
```

---

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## Support

For questions or issues:

1. Check the [Troubleshooting](#troubleshooting) section
2. Review the system logs
3. Open an issue on the repository

---

**Welcome to the team. Build something great.**

> "The best way to predict the future is to invent it." — Alan Kay
