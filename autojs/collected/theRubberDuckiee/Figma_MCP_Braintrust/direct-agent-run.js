#!/usr/bin/env node

import { AgentFigmaToWebsitePipeline } from './agent-pipeline.js';

// This will be set by the agent when importing this module
export let agentCallMcpTool = null;

export function setAgentMcpTool(mcpToolFunction) {
  agentCallMcpTool = mcpToolFunction;
}

export async function runMeeshoPipeline() {
  if (!agentCallMcpTool) {
    throw new Error('Agent MCP tool function not set');
  }
  
  const pipeline = new AgentFigmaToWebsitePipeline(agentCallMcpTool);
  
  const result = await pipeline.run(
    "https://www.figma.com/design/Bsgugm6RQv7yW2xMuoPprg/Meesho.io-Website-%7C-Figma-Design--Community-?node-id=1-2&t=lmZEocHFR5H2NN5R-4",
    "Create a modern e-commerce website based on this Meesho design",
    "meesho-final.png"
  );
  
  return result;
}