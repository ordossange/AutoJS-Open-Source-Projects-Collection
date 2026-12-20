#!/usr/bin/env node

/**
 * Simple function to run the pipeline with agent MCP integration
 */

import { AgentFigmaToWebsitePipeline } from './agent-pipeline.js';

export async function runPipelineWithAgent(figmaUrl, prompt, outputPath, callMcpToolFunction) {
  const pipeline = new AgentFigmaToWebsitePipeline(callMcpToolFunction);
  return await pipeline.run(figmaUrl, prompt, outputPath);
}