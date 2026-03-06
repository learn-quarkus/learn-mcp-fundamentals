# learn-mcp-fundamentals

This project demonstrates the Model Context Protocol (MCP) integration with Quarkus and LangChain4j. It consists of two applications that work together to showcase how AI agents can consume tools exposed via MCP.

## Project Structure

### mcp-server
The **MCP Server** is a Quarkus application that exposes AI tools via the Model Context Protocol. It provides:
- **WeatherTools**: A tool that provides weather forecasts for cities

This server makes its tools available to MCP clients through the standardized MCP protocol.

### mcp-client
The **MCP Client** is a Quarkus application that implements an AI-powered customer support agent. It features:
- **CustomerSupportAgent**: An AI service configured as a car rental company ("Miles of Smiles") support agent
- **BookingTools**: Local tools for managing bookings (cancel, get details, list bookings)
- **MCP Integration**: Consumes the weather tool from the mcp-server via `@McpToolBox("weather")`
- REST endpoint at `/booking/chat` that accepts customer queries

The agent can handle booking-related questions using local tools and weather inquiries using the MCP-exposed weather tool.

## Prerequisites

Before running the applications, ensure you have:

- **OpenAI API Key**: The mcp-client requires an OpenAI API key. Export it as an environment variable:
  ```bash
  export OPENAI_API_KEY=your-api-key-here
  ```

## How to Run

You need to run both applications simultaneously for the full demonstration.

### Step 1: Start the MCP Server

Open a terminal and navigate to the mcp-server directory:

```bash
cd mcp-server
quarkus dev
```

The server will start on port 8089.

### Step 2: Start the MCP Client

Open a **new terminal** window and navigate to the mcp-client directory:

```bash
cd mcp-client
quarkus dev
```

The client will start on port 8088.

## Testing the Application

Once both applications are running, you can interact with the customer support agent:

### Example Queries

1. **Weather query** (uses MCP tool from server):
```bash
curl "http://localhost:8088/booking/chat?message=What+is+the+weather+in+Paris"
```

2. **Booking query** (uses local tools):
```bash
curl "http://localhost:8088/booking/chat?message=Cancel+booking+12345"
```

3. **List bookings**:
```bash
curl "http://localhost:8088/booking/chat?message=Show+me+all+bookings"
```

4. **Get booking details**:
```bash
curl "http://localhost:8088/booking/chat?message=Get+details+for+booking+ABC123"
```

5. **Combined query**:
```bash
curl "http://localhost:8088/booking/chat?message=What+is+the+weather+in+London+and+show+my+bookings"
```

**Note**: Replace `8088` with the actual port shown in your mcp-client terminal output.

## Inspecting MCP Tools

You can use the MCP Inspector to view and interact with the tools exposed by the MCP server:

```bash
npx @modelcontextprotocol/inspector
```

In the inspector UI, configure the connection:
- **Transport Type**: Streamable HTTP
- **URL**: http://localhost:8089/mcp

This will allow you to browse the available tools, view their schemas, and test them directly.

## How It Works

1. The **mcp-server** exposes the `WeatherTools` class methods as MCP tools using LangChain4j's `@Tool` annotation
2. The **mcp-client** configures the `CustomerSupportAgent` with:
   - Local tools via `@ToolBox({BookingTools.class})`
   - Remote MCP tools via `@McpToolBox("weather")`
3. When a user sends a message, the AI agent determines which tools to use based on the query
4. The agent seamlessly uses both local and remote MCP tools to provide comprehensive responses

## Technologies Used

- Quarkus - Supersonic Subatomic Java Framework
- LangChain4j - Java framework for building AI applications
- MCP (Model Context Protocol) - Standardized protocol for AI tool integration
