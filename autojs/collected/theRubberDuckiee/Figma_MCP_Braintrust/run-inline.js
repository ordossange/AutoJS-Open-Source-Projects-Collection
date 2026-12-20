#!/usr/bin/env node

import { runInlinePipeline } from './inline-run.js';

// The actual Figma MCP response we received
const figmaResponse = {
  "text_result": [
    {
      "text": `const imgNote1Png = "https://www.figma.com/api/mcp/asset/b68cb837-8d95-4f48-8d27-c09870703af9";
const imgNote2Png = "https://www.figma.com/api/mcp/asset/8352f34d-8df2-467f-bfa0-431fb202190e";
const imgSparkle1Png = "https://www.figma.com/api/mcp/asset/044efee6-5d8d-4bdc-a2ab-b0db2a8de60f";
const imgSparkle2Png = "https://www.figma.com/api/mcp/asset/301813a9-158a-46cd-b4f9-486a709bbb9c";
const imgSpringRedPng = "https://www.figma.com/api/mcp/asset/b2b4163f-ab57-4bb8-8353-602d688b08e3";
const imgSpringGreenPng = "https://www.figma.com/api/mcp/asset/70f579bc-eaa8-44af-b30e-249a49269727";
const imgLadyInYellowPng = "https://www.figma.com/api/mcp/asset/1d196cd9-c0af-4361-8711-c6989e95a8db";
const imgManCelebratePng = "https://www.figma.com/api/mcp/asset/4e8ca2db-0237-477f-ae7f-b265e52b21ca";
const imgLadyInCapPng = "https://www.figma.com/api/mcp/asset/894605a6-c219-41e9-b5b9-f9116aabbb33";
const imgKurtiPng = "https://www.figma.com/api/mcp/asset/276f9da1-6ccb-49ba-9879-e5d41f32bfa5";
const imgBuyBtnPng = "https://www.figma.com/api/mcp/asset/3604f1c2-8157-4077-9ae0-8f69a9bb5b23";
const imgSupplierDressPng = "https://www.figma.com/api/mcp/asset/759c7257-c2d7-4182-afa6-fa8fd1d0afba";
const imgSupplierBoxPng = "https://www.figma.com/api/mcp/asset/ab59e1d5-2db9-459c-a641-d45888f24693";
const imgTruckGif = "https://www.figma.com/api/mcp/asset/4a15d606-345d-4315-9295-e10f6fe522f3";
const imgMobileEdited201Png = "https://www.figma.com/api/mcp/asset/c3c02424-9231-464b-b6b2-981e6c2a6fdb";
const imgCustomerNew201Png = "https://www.figma.com/api/mcp/asset/aedb3303-e15c-4a19-bba8-01b01c240bd1";
const imgFacebookPng = "https://www.figma.com/api/mcp/asset/cdb20e48-d292-4d07-870e-ad29f99bc170";
const imgWhatsappPng = "https://www.figma.com/api/mcp/asset/8389051b-9063-4d1e-9e2d-005db892e087";
const imgInstagramPng = "https://www.figma.com/api/mcp/asset/9bacc22c-aaae-4225-b957-ecffbf3d93d7";
const imgCustomer201Png = "https://www.figma.com/api/mcp/asset/a122c146-8d16-48d8-9b0c-e2c6f4060f5d";

export default function Meesho() {
  return (
    <div className="bg-black relative size-full" data-name="Meesho" data-node-id="1:2">
      <div className="absolute h-[5608.875px] left-0 right-0 top-0" data-name="div#__next" data-node-id="1:3">
        <div className="absolute h-[5462.875px] left-0 right-0 top-0" data-name="main" data-node-id="1:4">
          <div className="absolute h-[626.391px] left-0 right-0 top-[80px]" data-name="section#hero" data-node-id="1:5">
            <div className="absolute flex flex-col font-['Inter:Bold',_sans-serif] font-bold h-[64px] justify-center leading-[0] left-[calc(50%+0.092px)] not-italic text-[42px] text-center text-white top-[44px] translate-x-[-50%] translate-y-[-50%] w-[572.278px]" data-node-id="1:6">
              <p className="leading-[48px] whitespace-pre-wrap">Building for a billion Indians</p>
            </div>
          </div>
          <div className="absolute h-[730px] left-1/2 overflow-clip top-[746.39px] translate-x-[-50%] w-[1280px]" data-name="div" data-node-id="1:10">
            <div className="absolute h-[120px] leading-[0] left-1/2 not-italic text-white top-[32px] translate-x-[-50%] w-[1023.156px]" data-name="div" data-node-id="1:11">
              <div className="absolute flex flex-col font-['Inter:Regular',_sans-serif] font-normal h-[40px] justify-center left-[calc(50%+0.092px)] text-[30px] text-center top-[18px] tracking-[3px] translate-x-[-50%] translate-y-[-50%] uppercase w-[231.778px]" data-node-id="1:12">
                <p className="leading-[36px] whitespace-pre-wrap">Our Mission</p>
              </div>
              <div className="absolute flex flex-col font-['Inter:Bold',_sans-serif] font-bold h-[64px] justify-center left-0 right-[-0.02%] text-[42px] top-[96px] tracking-[1.5px] translate-y-[-50%]" data-node-id="1:13">
                <p className="leading-[48px] whitespace-pre-wrap">Democratize Internet Commerce for Everyone</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}`
    }
  ]
};

// Run the pipeline
async function main() {
  try {
    const result = await runInlinePipeline(
      figmaResponse,
      "Create a modern e-commerce website based on this Meesho design",
      "meesho-real.png"
    );
    
    console.log('');
    console.log('✨ You can also open the file directly with:');
    console.log(`   open ${result.codeOutputPath}`);
    
  } catch (error) {
    console.error('Pipeline execution failed:', error.message);
  }
}

if (import.meta.url === `file://${process.argv[1]}`) {
  main();
}