#!/usr/bin/env node

/**
 * Run the Figma pipeline with real MCP integration through agent
 */

import { AgentFigmaToWebsitePipeline } from './agent-pipeline.js';

// Create a wrapper function that uses the available MCP tools
async function callAgentMcpTool(toolName, parameters) {
  // This function would be provided by the agent context
  // For now, we'll simulate what the agent would do
  throw new Error('This should be called from within the agent context');
}

// Main execution
async function main() {
  const [figmaUrl, prompt, outputPath] = process.argv.slice(2);
  
  if (!figmaUrl || !prompt) {
    console.log('Usage: node run-with-agent.js <figma-url> <prompt> [output-path]');
    process.exit(1);
  }
  
  const pipeline = new AgentFigmaToWebsitePipeline(callAgentMcpTool);
  
  try {
    await pipeline.run(figmaUrl, prompt, outputPath || 'agent-output.png');
  } catch (error) {
    console.error('Pipeline failed:', error.message);
  }
}

if (import.meta.url === `file://${process.argv[1]}`) {
  main();
}