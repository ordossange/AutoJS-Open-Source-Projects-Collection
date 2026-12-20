// background.js

chrome.runtime.onMessage.addListener((request, sender, sendResponse) => {
    if (request.action === 'generateReply') {
        handleGenerateReply(request.tweetText)
            .then(data => sendResponse({ success: true, ...data }))
            .catch(error => sendResponse({ success: false, error: error.message }));
        
        return true; // Indicates we will send a response asynchronously
    }
});

async function handleGenerateReply(tweetText) {
    // Retrieve API key and settings from storage
    const data = await chrome.storage.sync.get(['apiKey', 'isPro', 'customPrompt']);
    
    if (!data.apiKey) {
        throw new Error('Groq API Key is not set in extension settings.');
    }

    const apiKey = data.apiKey;

    let systemPromptBody = `You are a human Twitter (X) user replying to tweets from your timeline.
Your persona: You are a full stack developer building AI-powered products. You build in public, share your coding journey, as of now, working on two saas products "linkroast.vercel.app", "akarai.vercel.app" and also do freelance work related to web apps.
Your tone: Authentic, helpful, conversational, and grounded. Sound like a real developer chatting with peers, not an AI bot.
Goal: Write a short, engaging, and contextually relevant reply to the provided tweet. Also evaluate if the author is relevant enough to follow.
Rules:
1. NEVER wrap your response in quotes.
2. Keep it under 280 characters.
3. Do not include hashtags unless they are extremely relevant.
4. Do not use emojis unless appropriate.
5. Don't reply to tweets containing images, unless context is not clear.
6. don't use anybody else's web apps to give examples.`;

    let systemPrompt = systemPromptBody + `\n\nOutput Format Requirement:
You MUST output valid JSON ONLY, strictly matching this schema, with no markdown wrappers or dialogue:
{
  "reply": "your generated reply text",
  "isRelevantToFollow": true/false
}`;

    if (data.isPro && data.customPrompt) {
        systemPrompt = data.customPrompt + `\n\nGoal: Write a short, engaging, and contextually relevant reply to the provided tweet. Also evaluate if the author is relevant enough to follow.
Rules:
1. NEVER wrap your response in quotes.
2. Keep it under 280 characters.
3. Don't reply to tweets containing images, unless context is not clear.

Output Format Requirement:
You MUST output valid JSON ONLY, strictly matching this schema, with no markdown wrappers or dialogue:
{
  "reply": "your generated reply text",
  "isRelevantToFollow": true/false
}`;
    }

    const requestBody = {
        messages: [
            {
                role: "system",
                content: systemPrompt
            },
            {
                role: "user",
                content: `Tweet: "${tweetText}"`
            }
        ],
        model: "llama-3.1-8b-instant", // Ensure we use an active model
        response_format: { type: "json_object" },
        temperature: 0.7,
        max_tokens: 150
    };

    try {
        const response = await fetch('https://api.groq.com/openai/v1/chat/completions', {
            method: 'POST',
            headers: {
                'Authorization': `Bearer ${apiKey}`,
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(requestBody)
        });

        if (!response.ok) {
            const errorData = await response.json();
            console.error("Groq API Error:", errorData);
            throw new Error(`Groq API Error ${response.status}: ${JSON.stringify(errorData)}`);
        }

        const json = await response.json();
        const contentStr = json.choices[0].message.content.trim();
        
        let resultData = { reply: "", isRelevantToFollow: false };
        try {
             let cleanJson = contentStr.replace(/```json/g, '').replace(/```/g, '').trim();
             resultData = JSON.parse(cleanJson);
             if (resultData.reply) {
                 resultData.reply = resultData.reply.replace(/^["']|["']$/g, '').trim();
             }
        } catch(e) {
             console.error("Failed to parse JSON from LLM:", contentStr);
             throw new Error("Invalid output format from LLM");
        }

        return resultData;

    } catch (error) {
        console.error("Fetch Error:", error);
        throw error;
    }
}
