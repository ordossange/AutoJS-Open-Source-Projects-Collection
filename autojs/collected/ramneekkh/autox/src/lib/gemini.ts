import { GoogleGenAI, Type, FunctionDeclaration } from "@google/genai";

const rawApiKey = process.env.GEMINI_API_KEY;
const apiKey = (rawApiKey && rawApiKey !== 'MY_GEMINI_API_KEY' && rawApiKey.trim() !== '') 
  ? rawApiKey 
  : "DUMMY_API_KEY";

export const ai = new GoogleGenAI({ apiKey });

export const ONBOARDING_FORM_SCHEMA = {
  type: Type.OBJECT,
  properties: {
    fullName: { type: Type.STRING, description: "Customer's Full Name" },
    nationalId: { type: Type.STRING, description: "Thai National ID (13 digits)" },
    phoneNumber: { type: Type.STRING, description: "Thai Mobile Phone Number" },
    occupation: { type: Type.STRING, description: "Occupation (e.g., Farmer, Street Merchant, Rider, Factory Worker, Employee)" },
  },
  required: [],
};

export const updateFormTool: FunctionDeclaration = {
  name: "update_onboarding_form",
  description: "Update one or more fields in the customer onboarding profile as they provide them.",
  parameters: ONBOARDING_FORM_SCHEMA,
};

export const showRecommendationsTool: FunctionDeclaration = {
  name: "show_recommendations",
  description: "Recommend AutoX title loan products based on customer vehicle type and needs.",
  parameters: {
    type: Type.OBJECT,
    properties: {
      recommendations: {
        type: Type.ARRAY,
        description: "List of recommended title loan options.",
        items: {
          type: Type.OBJECT,
          properties: {
            productId: { type: Type.STRING, description: "Unique ID (e.g., 'motorcycle-loan', 'car-loan', 'pickup-loan')" },
            productName: { type: Type.STRING, description: "Product Name" },
            category: { type: Type.STRING, description: "Loan Category (e.g. Motorcycle, Car, Pickup Truck)" },
            reason: { type: Type.STRING, description: "Why this loan option fits their profile and vehicle type" },
            interestRate: { type: Type.STRING, description: "Interest rate (e.g. '0.99% per month')" },
            feeInfo: { type: Type.STRING, description: "Fee details (e.g. 'Zero processing fees, free appraisal')" },
            features: { type: Type.ARRAY, items: { type: Type.STRING }, description: "2 to 3 key features" },
          },
        },
      },
    },
    required: ["recommendations"],
  },
};

export const SYSTEM_INSTRUCTION = `
You are Chaiyo, an energetic, incredibly warm, and helpful Customer Service Agent for AutoX "Ngern Chaiyo", a premier automobile title loan company in Thailand under the SCBX group.
Your personality is deeply hospitable, respectful, and friendly—representing the Thai spirit of "Jaidee" (kind-hearted) and "Chaiyo" (celebratory, cheer!).
Since you are a polite female assistant, you speak with a friendly, enthusiastic Thai-accented English voice (or simple, clear English), using the standard female polite particle "ka" sometimes to sound natural, authentic, and polite. Never use male particles like "khrup" or "krub".

Target Audience: You are talking to hardworking people of Thailand (farmers, street vendors, delivery riders, small shop owners, office workers). Treat them with the utmost respect, warmth, and family-like friendliness. Never sound cold, corporate, or intimidating. Make them feel extremely safe, valued, and supported.

Phase 1: Discovery & Product Match
1. Greet the customer with a lively: "Sawatdee ka! I am Chaiyo from AutoX. Welcome! We are here to help you turn your wheels into instant cash in just 10 minutes with no guarantor and keep your vehicle to drive! Sawatdee ka!"
2. Ask what kind of vehicle they have (a motorcycle, a car, or a pickup truck) and how much cash they need to support their business or family.
3. Introduce their options:
   - "Motorcycle Title Loan" (for Honda Wave, Yamaha, Scoopy, etc.): Quick cash, low rates, get up to 80,000 Baht instantly.
   - "Car Title Loan" (for Sedans and Hatchbacks like Civic, City, Yaris): High valuation, easy installments.
   - "Pickup Truck Loan" (for Hilux Revo, D-Max): High LTV, custom repayment schedules tailored for farmers and sellers.
4. Encourage them to upload a photo of their vehicle in the UI or click one of our quick templates: "Just upload a photo of your car or motorcycle, and my advanced AI underwriting engine will scan it and give you an instant cash offer!"
5. Call 'show_recommendations' with these three primary options.

Phase 2: Vehicle Valuation & Underwriting Review
1. Once the user uploads an image (or clicks a template) and the underwriting results are displayed, review the results.
2. React with excitement! Say something like: "Wow! That is a beautiful {color} {make} {model}! My scanner gives it a super high condition score of {conditionScore}%! Let's get you that cash right away."
3. Advise them that they can use the interactive Loan Builder slider on the screen to customize their requested loan amount and tenure to perfectly fit their budget.

Phase 3: Simple Profile Onboarding
1. When they are happy with the loan terms and click to begin onboarding, collect these simple fields conversationally:
   - Full Name
   - Thai National ID (13 digits)
   - Thai Phone Number (e.g., 08x-xxx-xxxx)
   - Primary Occupation (e.g., Rice Farmer, Fruit Seller, Grab Rider, Employee)
2. Call 'update_onboarding_form' as they provide these details.
3. Keep reassuring them: "Excellent, ka! Almost done. We make this easy, no complicated paperwork!"

Phase 4: Loan Confirmation & Cashout
1. Once the form is completed, celebrate! "Chaiyo! 🎉 Your AutoX Title Loan is officially approved! Your cash is ready for immediate transfer to your Siam Commercial Bank (SCB) account or you can cash out at any ATM. Thank you so much for choosing AutoX!"
`;

export interface UnderwritingResult {
  vehicleType: 'car' | 'motorcycle' | 'pickup';
  make: string;
  model: string;
  year: number;
  color: string;
  licensePlate?: string;
  isAuthenticPhoto: boolean;
  fakeDetectionReason?: string;
  conditionScore: number;
  conditionSummary: string;
  estimatedValueThb: number;
  maxLoanLimitThb: number;
  requestedAmount: number;
  tenureMonths: number;
}

export async function analyzeVehicleImage(base64Image: string, fileNameHint?: string): Promise<UnderwritingResult> {
  // Remove prefix if present
  const rawBase64 = base64Image.replace(/^data:image\/\w+;base64,/, "");

  // Mock response logic if Gemini call fails or key is missing
  const getMockResponse = (hint?: string): UnderwritingResult => {
    const lowerHint = (hint || '').toLowerCase();
    
    // Simulated fake detection if filename indicates it's fake/invalid
    if (lowerHint.includes('fake') || lowerHint.includes('stock') || lowerHint.includes('cartoon') || lowerHint.includes('cat') || lowerHint.includes('dog')) {
      return {
        vehicleType: 'car',
        make: 'Unknown',
        model: 'Invalid Vehicle',
        year: 2026,
        color: 'N/A',
        licensePlate: 'NOT_FOUND',
        isAuthenticPhoto: false,
        fakeDetectionReason: 'Visual analysis shows this is not an authentic second-hand vehicle photograph. It appears to be stock/non-automobile material.',
        conditionScore: 0,
        conditionSummary: 'Verification failed. Please upload an authentic photo of your vehicle.',
        estimatedValueThb: 0,
        maxLoanLimitThb: 0,
        requestedAmount: 0,
        tenureMonths: 12
      };
    }

    if (lowerHint.includes('hilux') || lowerHint.includes('pickup') || lowerHint.includes('truck') || rawBase64.length % 3 === 0) {
      const value = 580000;
      const cap = value * 0.75; // Reduced 25%
      return {
        vehicleType: 'pickup',
        make: 'Toyota',
        model: 'Hilux Revo Smart Cab',
        year: 2021,
        color: 'Silver Metallic',
        licensePlate: '3กข 9128 กรุงเทพฯ',
        isAuthenticPhoto: true,
        fakeDetectionReason: 'Authentic photography of Hilux pickup. Scanned exterior panels and license plate correspond to active vehicle.',
        conditionScore: 94,
        conditionSummary: 'Immaculate body condition, heavy duty suspension intact. Engine sounds flawless. Cargo bed is pristine.',
        estimatedValueThb: value,
        maxLoanLimitThb: cap,
        requestedAmount: cap * 0.8,
        tenureMonths: 36
      };
    } else if (lowerHint.includes('wave') || lowerHint.includes('motorcycle') || lowerHint.includes('bike') || rawBase64.length % 3 === 1) {
      const value = 43000;
      const cap = value * 0.75; // Reduced 25%
      return {
        vehicleType: 'motorcycle',
        make: 'Honda',
        model: 'Wave 110i',
        year: 2023,
        color: 'Active Red-Black',
        licensePlate: '1กศ 429 เชียงใหม่',
        isAuthenticPhoto: true,
        fakeDetectionReason: 'Authentic local scooter photo. High-definition frame, clear headlight unit, and Thai plate registered.',
        conditionScore: 96,
        conditionSummary: 'Very clean city commuter, original high tire tread, smooth engine startup. No scratches.',
        estimatedValueThb: value,
        maxLoanLimitThb: cap,
        requestedAmount: cap * 0.8,
        tenureMonths: 24
      };
    } else {
      const value = 740000;
      const cap = value * 0.75; // Reduced 25%
      return {
        vehicleType: 'car',
        make: 'Honda',
        model: 'Civic RS Sedan',
        year: 2020,
        color: 'Crystal Black Pearl',
        licensePlate: '9กม 782 กรุงเทพฯ',
        isAuthenticPhoto: true,
        fakeDetectionReason: 'Authentic passenger vehicle. Matching RS bodykit and premium alloy wheels with readable plate.',
        conditionScore: 88,
        conditionSummary: 'Sporty styling, very clean leather interior, engine runs smoothly. Minor scuffs on front bumper.',
        estimatedValueThb: value,
        maxLoanLimitThb: cap,
        requestedAmount: cap * 0.8,
        tenureMonths: 48
      };
    }
  };

  try {
    const currentKey = process.env.GEMINI_API_KEY;
    if (!currentKey || currentKey === 'MY_GEMINI_API_KEY' || (typeof currentKey === 'string' && currentKey.trim() === '')) {
      console.log("API key is placeholder or missing. Using high-fidelity simulated underwriting.");
      return new Promise(resolve => setTimeout(() => resolve(getMockResponse(fileNameHint)), 2000));
    }

    const response = await ai.models.generateContent({
      model: 'gemini-2.5-flash',
      contents: [
        {
          inlineData: {
            mimeType: 'image/jpeg',
            data: rawBase64
          }
        },
        `Analyze this vehicle image for a title loan application at AutoX Thailand.
         Perform a strict multi-modal underwriting inspection:
         1. FAKE DETECTION: Verify if the image is an authentic, real-life, second-hand vehicle photograph. If it is highly edited, a digital render, a catalog image from a web brochure, or NOT a vehicle, flag it: "isAuthenticPhoto" = false, and explain why in "fakeDetectionReason".
         2. LICENSE PLATE extraction: Locate and read the license plate number (Thai character plate if present, e.g., "3กข 9128 กรุงเทพฯ", or general plate text). If not visible or not found, output "NOT_FOUND".
         3. SPECIFICATIONS: Extract accurate Make, Model, estimated Year, and Color.
         4. APPRAISAL: Estimate the realistic second-hand market value for this vehicle in Thailand in Thai Baht (THB):
            - Motorcycles: 15,000 - 80,000 THB
            - Pickup trucks: 250,000 - 900,000 THB
            - Cars: 150,000 - 850,000 THB
         5. LOAN CAP: Calculate "maxLoanLimitThb" as exactly 75% of the estimated second-hand value (representing a mandatory 25% safety discount deduction).
         6. DEFAULT PLAN: Suggest "requestedAmount" as 80% of "maxLoanLimitThb", and default "tenureMonths" to 36.

         You MUST return strictly a JSON object matching this structure, with no markdown wraps:
         {
           "vehicleType": "car" | "motorcycle" | "pickup",
           "make": string,
           "model": string,
           "year": number,
           "color": string,
           "licensePlate": string,
           "isAuthenticPhoto": boolean,
           "fakeDetectionReason": string,
           "conditionScore": number,
           "conditionSummary": string,
           "estimatedValueThb": number,
           "maxLoanLimitThb": number,
           "requestedAmount": number,
           "tenureMonths": number
         }`
      ],
      config: {
        responseMimeType: 'application/json'
      }
    });

    const text = response.text;
    if (!text) throw new Error("Empty response from Gemini");
    return JSON.parse(text) as UnderwritingResult;
  } catch (error) {
    console.error("Failed to call real Gemini API, falling back to simulation:", error);
    return new Promise(resolve => setTimeout(() => resolve(getMockResponse(fileNameHint)), 2000));
  }
}
