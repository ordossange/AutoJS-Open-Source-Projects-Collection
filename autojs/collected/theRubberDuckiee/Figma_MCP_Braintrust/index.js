#!/usr/bin/env node

import { Command } from 'commander';
import OpenAI from 'openai';
import fs from 'fs/promises';
import path from 'path';
import { fileURLToPath } from 'url';
import dotenv from 'dotenv';
import { htmlToPngAuto } from './html-to-png-auto.js';

// Load environment variables
dotenv.config();

const __dirname = path.dirname(fileURLToPath(import.meta.url));

export class FigmaToWebsitePipeline {
  constructor() {
    this.openai = new OpenAI({
      apiKey: process.env.OPENAI_API_KEY,
    });
  }

  /**
   * Call MCP tool - this method should be overridden when called from agent context
   */
  async callMCPTool(toolName, parameters) {
    console.log(`🔧 Calling MCP tool: ${toolName}`);
    console.log(`📋 Parameters:`, JSON.stringify(parameters, null, 2));
    
    // This is a placeholder - the real implementation happens when called by the agent
    throw new Error(`MCP integration not available in standalone mode. This pipeline needs to be called through the Warp agent to access MCP tools like ${toolName}.`);
  }

  /**
   * Parse Figma URL to extract fileKey and nodeId
   */
  parseFigmaUrl(url) {
    try {
      const regex = /https:\/\/(?:www\.)?figma\.com\/design\/([^\/]+)\/[^?]*\?.*node-id=([^&]+)/;
      const match = url.match(regex);
      
      if (!match) {
        throw new Error('Invalid Figma URL format. Expected format: https://figma.com/design/:fileKey/:fileName?node-id=:nodeId');
      }
      
      const [, fileKey, nodeId] = match;
      // Convert node-id format from URL (1-272) to API format (1:272)
      const formattedNodeId = nodeId.replace('-', ':');
      
      return { fileKey, nodeId: formattedNodeId };
    } catch (error) {
      throw new Error(`Failed to parse Figma URL: ${error.message}`);
    }
  }

  /**
   * Get design context from Figma MCP
   */
  async getFigmaDesignContext(fileKey, nodeId) {
    console.log(`📋 Fetching design context from real Figma MCP...`);
    console.log(`🔍 FileKey: ${fileKey}, NodeId: ${nodeId}`);
    
    // Call the actual Figma MCP server - no fallbacks, let errors surface
    console.log(`🔗 Making MCP call to get_design_context...`);
    
    const mcpResponse = await this.callMCPTool('get_design_context', {
      fileKey: fileKey,
      nodeId: nodeId,
      clientLanguages: 'typescript,javascript,html,css',
      clientFrameworks: 'react'
    });
    
    console.log(`✅ Real Figma MCP response received`);
    console.log(`📋 Response type:`, typeof mcpResponse);
    console.log(`📋 Response keys:`, Object.keys(mcpResponse || {}));
    
    // Validate response structure
    if (!mcpResponse) {
      throw new Error('MCP returned null/undefined response');
    }
    
    if (!mcpResponse.code) {
      throw new Error(`MCP response missing 'code' field. Response structure: ${JSON.stringify(Object.keys(mcpResponse))}`);
    }
    
    return mcpResponse;
  }

  /**
   * Generate React/TypeScript code using OpenAI
   */
  async generateWebsiteCode(designContext, prompt) {
    console.log(`🤖 Generating website code with OpenAI...`);
    
    try {
      const completion = await this.openai.chat.completions.create({
        model: "gpt-4",
        messages: [
          {
            role: "system",
            content: `You are a skilled web developer. Convert the provided Figma design context into a complete HTML website. Requirements:
            1. Return only valid HTML with proper DOCTYPE and meta tags
            2. Include all CSS inline or in a <style> tag within the <head>
            3. Make it responsive and visually appealing
            4. Include proper semantic markup
            5. Make it production-ready HTML that can be viewed in any browser
            6. Ensure the design is centered and looks professional
            
            Do not include any explanations, markdown formatting, or code blocks. Return only the raw HTML.`
          },
          {
            role: "user",
            content: `Design Context HTML: ${designContext.code}
            
            User Request: ${prompt}
            
            Convert this to a complete HTML webpage that matches the design and fulfills the user's request.`
          }
        ],
        max_tokens: 3000,
        temperature: 0.7,
      });

      const generatedCode = completion.choices[0].message.content;
      console.log(`✅ Website code generated successfully`);
      return generatedCode;
    } catch (error) {
      throw new Error(`Failed to generate website code: ${error.message}`);
    }
  }

  /**
   * Save generated code to file
   */
  async saveGeneratedCode(code, filePath) {
    try {
      await fs.writeFile(filePath, code, 'utf8');
      console.log(`📄 Generated code saved to: ${filePath}`);
      return filePath;
    } catch (error) {
      throw new Error(`Could not save generated code: ${error.message}`);
    }
  }

  /**
   * Run the complete pipeline
   */
  async run(figmaUrl, prompt, outputPath = 'website_output.png') {
    try {
      console.log(`🚀 Starting Figma to Website Pipeline...`);
      console.log(`📎 Figma URL: ${figmaUrl}`);
      console.log(`💭 Prompt: ${prompt}`);
      console.log(`📁 Output: ${outputPath}`);
      console.log('');
      
      // Step 1: Parse Figma URL
      const { fileKey, nodeId } = this.parseFigmaUrl(figmaUrl);
      console.log(`🔍 Parsed Figma URL - FileKey: ${fileKey}, NodeId: ${nodeId}`);
      
      // Step 2: Get design context from Figma MCP
      const designContext = await this.getFigmaDesignContext(fileKey, nodeId);
      
      // Step 3: Generate website code with OpenAI
      const websiteCode = await this.generateWebsiteCode(designContext, prompt);
      
      // Step 4: Save generated code for inspection
      const codeOutputPath = outputPath.replace('.png', '.html');
      const htmlPath = await this.saveGeneratedCode(websiteCode, codeOutputPath);
      
      // Step 5: Take autonomous screenshot
      console.log(``);
      console.log(`📸 Taking autonomous screenshot...`);
      const screenshotPath = await htmlToPngAuto(codeOutputPath, outputPath);
      
      console.log('');
      console.log(`🎉 Pipeline completed successfully!`);
      console.log(`📄 HTML Code: ${codeOutputPath}`);
      console.log(`📸 Screenshot: ${screenshotPath}`);
      console.log('');
      console.log(`🌐 You can also view the website by opening: ${codeOutputPath}`);
      
      return {
        success: true,
        codeOutputPath: codeOutputPath,
        screenshotPath: screenshotPath,
        generatedCode: websiteCode,
        htmlPath: htmlPath
      };
      
    } catch (error) {
      console.error(`❌ Pipeline failed: ${error.message}`);
      return {
        success: false,
        error: error.message
      };
    }
  }
}

// CLI Setup
const program = new Command();

program
  .name('figma-mcp-braintrust')
  .description('Convert Figma designs to websites using MCP and OpenAI')
  .version('1.0.0');

program
  .argument('<figma-url>', 'Figma design URL')
  .argument('<prompt>', 'Description of what to build')
  .option('-o, --output <path>', 'Output screenshot path', 'website_output.png')
  .action(async (figmaUrl, prompt, options) => {
    // Debugging the arguments
    console.log(`📄 Processing Figma URL: ${figmaUrl}`);
    console.log(`💭 Processing prompt: ${prompt}`);
    console.log(`📸 Will save screenshot to: ${options.output}`);
    console.log('');
    
    const pipeline = new FigmaToWebsitePipeline();
    const result = await pipeline.run(figmaUrl, prompt, options.output);
    
    if (result.success) {
      console.log('');
      console.log(`✨ You can also open the file directly with:`);
      console.log(`   open ${result.codeOutputPath}`);
    }
  });

// Handle missing OpenAI API key
if (!process.env.OPENAI_API_KEY) {
  console.error('❌ Error: OPENAI_API_KEY environment variable is required');
  console.error('💡 Create a .env file with: OPENAI_API_KEY=your_api_key_here');
  process.exit(1);
}

program.parse();