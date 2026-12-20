#!/usr/bin/env node

import OpenAI from 'openai';
import fs from 'fs/promises';
import dotenv from 'dotenv';
import { htmlToPngAuto } from './html-to-png-auto.js';

// Load environment variables
dotenv.config();

/**
 * Inline pipeline runner - to be executed directly by the agent
 */
export async function runInlinePipeline(figmaResponse, prompt, outputPath = 'inline-output.png') {
  console.log(`🚀 Starting Inline Figma to Website Pipeline...`);
  console.log(`💭 Prompt: ${prompt}`);
  console.log(`📁 Output: ${outputPath}`);
  console.log('');
  
  // Initialize OpenAI
  const openai = new OpenAI({
    apiKey: process.env.OPENAI_API_KEY,
  });
  
  try {
    // Step 1: Use the provided Figma response
    console.log(`📋 Using provided Figma MCP response...`);
    console.log(`📋 Response keys:`, Object.keys(figmaResponse || {}));
    
    if (!figmaResponse || !figmaResponse.text_result || !figmaResponse.text_result[0]) {
      throw new Error('Invalid Figma response structure');
    }
    
    const designCode = figmaResponse.text_result[0].text;
    console.log(`✅ Figma design code extracted (${designCode.length} characters)`);
    
    // Step 2: Generate website code with OpenAI
    console.log(`🤖 Generating website code with OpenAI...`);
    
    const completion = await openai.chat.completions.create({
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
          content: `Figma Design Code (React/JSX format):\n\n${designCode}\n\nUser Request: ${prompt}\n\nConvert this React/JSX Figma code to a complete HTML webpage that matches the design and fulfills the user's request. Make sure to:\n1. Convert JSX className to HTML class\n2. Convert all React-style inline styles to proper CSS\n3. Handle all the image assets properly\n4. Create a beautiful, responsive website`
        }
      ],
      max_tokens: 4000,
      temperature: 0.7,
    });

    const websiteCode = completion.choices[0].message.content;
    console.log(`✅ Website code generated successfully`);
    
    // Step 3: Save generated code
    const codeOutputPath = outputPath.replace('.png', '.html');
    await fs.writeFile(codeOutputPath, websiteCode, 'utf8');
    console.log(`📄 Generated code saved to: ${codeOutputPath}`);
    
    // Step 4: Take autonomous screenshot
    console.log('');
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
      generatedCode: websiteCode
    };
    
  } catch (error) {
    console.error(`❌ Pipeline failed: ${error.message}`);
    throw error;
  }
}