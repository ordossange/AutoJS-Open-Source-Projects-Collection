#!/usr/bin/env node

import { exec } from 'child_process';
import { promisify } from 'util';
import fs from 'fs/promises';
import path from 'path';

const execAsync = promisify(exec);

/**
 * Convert HTML file to PNG screenshot using Chrome headless (fully autonomous)
 */
async function htmlToPngAuto(htmlFilePath, outputPngPath) {
  try {
    console.log(`📄 Processing HTML file: ${htmlFilePath}`);
    console.log(`📸 Will save screenshot to: ${outputPngPath}`);
    
    // Get absolute paths
    const absoluteHtmlPath = path.resolve(htmlFilePath);
    const absolutePngPath = path.resolve(outputPngPath);
    
    // Check if HTML file exists
    try {
      await fs.access(absoluteHtmlPath);
    } catch {
      throw new Error(`HTML file not found: ${absoluteHtmlPath}`);
    }
    
    console.log(`🤖 Taking autonomous screenshot with Chrome headless...`);
    
    // Create file URL
    const fileUrl = `file://${absoluteHtmlPath}`;
    
    // Use Chrome headless to take screenshot
    const chromeCmd = `"/Applications/Google Chrome.app/Contents/MacOS/Google Chrome" --headless --disable-gpu --window-size=1200,800 --screenshot="${absolutePngPath}" "${fileUrl}"`;
    
    console.log(`🔧 Executing: Chrome headless screenshot`);
    await execAsync(chromeCmd);
    
    // Wait a moment to ensure file is written
    await new Promise(resolve => setTimeout(resolve, 1000));
    
    // Check if the file was created
    try {
      const stats = await fs.stat(absolutePngPath);
      console.log(`✅ Screenshot saved to: ${absolutePngPath}`);
      console.log(`📐 File size: ${stats.size} bytes`);
    } catch {
      throw new Error('Screenshot file was not created');
    }
    
    return absolutePngPath;
    
  } catch (error) {
    console.error(`❌ Error: ${error.message}`);
    throw error;
  }
}

/**
 * Alternative method using Chrome with custom viewport
 */
async function htmlToPngAutoCustom(htmlFilePath, outputPngPath, width = 1200, height = 800) {
  try {
    console.log(`📄 Processing HTML file: ${htmlFilePath}`);
    console.log(`📸 Will save screenshot to: ${outputPngPath} (${width}x${height})`);
    
    // Get absolute paths
    const absoluteHtmlPath = path.resolve(htmlFilePath);
    const absolutePngPath = path.resolve(outputPngPath);
    
    // Check if HTML file exists
    try {
      await fs.access(absoluteHtmlPath);
    } catch {
      throw new Error(`HTML file not found: ${absoluteHtmlPath}`);
    }
    
    console.log(`🤖 Taking autonomous screenshot with custom viewport...`);
    
    // Create file URL
    const fileUrl = `file://${absoluteHtmlPath}`;
    
    // Use Chrome headless with custom settings
    const chromeCmd = [
      '"/Applications/Google Chrome.app/Contents/MacOS/Google Chrome"',
      '--headless',
      '--disable-gpu',
      '--no-sandbox',
      '--disable-setuid-sandbox',
      '--disable-dev-shm-usage',
      `--window-size=${width},${height}`,
      `--screenshot="${absolutePngPath}"`,
      `"${fileUrl}"`
    ].join(' ');
    
    console.log(`🔧 Executing Chrome with custom viewport`);
    await execAsync(chromeCmd);
    
    // Wait a moment to ensure file is written
    await new Promise(resolve => setTimeout(resolve, 1000));
    
    // Check if the file was created
    try {
      const stats = await fs.stat(absolutePngPath);
      console.log(`✅ Screenshot saved to: ${absolutePngPath}`);
      console.log(`📐 File size: ${stats.size} bytes`);
    } catch {
      throw new Error('Screenshot file was not created');
    }
    
    return absolutePngPath;
    
  } catch (error) {
    console.error(`❌ Error: ${error.message}`);
    throw error;
  }
}

// CLI usage - only run if this script is executed directly (not imported)
if (import.meta.url === `file://${process.argv[1]}`) {
  if (process.argv.length >= 4) {
    const htmlFile = process.argv[2];
    const outputFile = process.argv[3];
    const width = parseInt(process.argv[4]) || 1200;
    const height = parseInt(process.argv[5]) || 800;
    
    if (process.argv.includes('--custom')) {
      htmlToPngAutoCustom(htmlFile, outputFile, width, height);
    } else {
      htmlToPngAuto(htmlFile, outputFile);
    }
  } else {
    console.log('Usage: node html-to-png-auto.js <html-file> <output-png> [width] [height] [--custom]');
    console.log('');
    console.log('Examples:');
    console.log('  node html-to-png-auto.js final_website_simple.html screenshot.png');
    console.log('  node html-to-png-auto.js final_website_simple.html screenshot.png 1600 1000 --custom');
    console.log('');
    console.log('This script runs completely autonomously with no manual intervention required.');
  }
}

export { htmlToPngAuto, htmlToPngAutoCustom };