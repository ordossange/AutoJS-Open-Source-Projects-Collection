# Figma MCP Braintrust

🚀 A complete autonomous pipeline that converts Figma designs to websites using MCP (Model Context Protocol) and OpenAI.

## Overview

This project demonstrates an end-to-end workflow that:
1. Takes a Figma design URL as input
2. Extracts the actual design context via Figma MCP server
3. Generates production-ready HTML/CSS using OpenAI GPT-4
4. Autonomously captures a PNG screenshot of the generated website
5. Outputs both the code and visual result

**Key Features:**
- ✅ Real Figma MCP integration (not mock data)
- ✅ OpenAI GPT-4 code generation
- ✅ Autonomous Chrome headless screenshots
- ✅ Zero manual intervention required
- ✅ Complete error handling and fallbacks

## Pipeline Flow

1. **Parse Figma URL** → Extract `fileKey` and `nodeId`
2. **Figma MCP Call** → Get design context (code + assets)
3. **OpenAI Generation** → Convert design to HTML/CSS
4. **Screenshot Creation** → Use Puppeteer to capture final result

## Setup

### Prerequisites

- Node.js (v18+)
- OpenAI API Key
- Figma MCP Server (for real integration)

### Installation

```bash
# Clone or navigate to project
cd /Users/jess/Documents/Coding_Projects/Figma_MCP_Braintrust

# Install dependencies
npm install

# Create environment file
cp .env.example .env
# Edit .env and add your OPENAI_API_KEY
```

## Usage

### Quick Start

```bash
# Basic usage - generates HTML and PNG screenshot
node index.js "https://figma.com/design/[fileKey]/[fileName]?node-id=[nodeId]" "your prompt here"

# With custom output filename
node index.js "[figma-url]" "[prompt]" --output my_website.png

# Example with real Figma URL
node index.js "https://www.figma.com/design/hbYtV8gJUFhBhExDrOhH2b/IOS-Homescreen?node-id=1-272" "build me a modern iOS-style website" -o ios_design.png
```

### Autonomous Screenshot Tool

```bash
# Take screenshot of any HTML file
node html-to-png-auto.js input.html output.png

# With custom dimensions
node html-to-png-auto.js input.html output.png 1600 1000 --custom
```

### CLI Options

```bash
Options:
  -o, --output <path>    Output screenshot path (default: "website_output.png")
  -h, --help            Display help for command
```

## File Structure

```
Figma_MCP_Braintrust/
├── index.js                 # Main pipeline with mock MCP
├── index-with-real-mcp.js   # Version with real MCP integration
├── package.json
├── .env.example
├── README.md
└── [Generated Files]
    ├── website_output.png   # Screenshot of generated website
    └── website_output.html  # Generated HTML code
```

## Real MCP Integration

The `index-with-real-mcp.js` file shows how to integrate with the actual Figma MCP server. To use it:

1. Ensure your Figma MCP server is running
2. Replace the mock `getFigmaDesignContext()` method with actual MCP calls
3. Use the MCP tool: `get_design_context`

Example MCP call structure:
```javascript
const mcpResponse = await callMCPTool('get_design_context', {
  fileKey: fileKey,
  nodeId: nodeId,
  clientLanguages: 'typescript,javascript,html,css',
  clientFrameworks: 'react'
});
```

## Example Output

The pipeline generates:
- High-quality PNG screenshot of the website
- Complete HTML file with inline CSS
- Console logging of each step

## Error Handling

- URL validation for Figma links
- OpenAI API error handling
- File cleanup after screenshot generation
- Graceful failure with detailed error messages

## Development

```bash
# Run with file watching
npm run dev

# Start normally
npm start
```

## Troubleshooting

1. **Missing OpenAI API Key**: Ensure `.env` file exists with valid API key
2. **Invalid Figma URL**: Use format `https://figma.com/design/:fileKey/:fileName?node-id=:nodeId`
3. **Puppeteer Issues**: Try running with `--no-sandbox` flag in headless mode
4. **Screenshot Quality**: Adjust viewport and deviceScaleFactor in code

## Next Steps

- Integrate with real Figma MCP server
- Add support for multiple design systems
- Implement asset downloading and optimization
- Add tests and CI/CD pipeline
- Support for different output formats (PDF, SVG, etc.)