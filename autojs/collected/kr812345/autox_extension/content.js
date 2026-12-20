// content.js

let isBotActive = false;
let isProUser = false;
let minDelayMs = 5000;
let maxDelayMs = 15000;
let autoLike = true;
let processingLoopId = null;

const processedTweets = new Set();
const ourGeneratedReplies = new Set();

// Listen for state changes from popup
chrome.runtime.onMessage.addListener((request, sender, sendResponse) => {
    if (request.action === "toggleState") {
        isBotActive = request.isActive;
        if (isBotActive) {
            console.log("X Automator: Bot Started");
            startBot();
        } else {
            console.log("X Automator: Bot Stopped");
            stopBot();
        }
        sendResponse({ success: true });
    }
});

// Load initial state
chrome.storage.sync.get(['isActive', 'minDelay', 'maxDelay', 'autoLike', 'isPro'], (items) => {
    isBotActive = items.isActive || false;
    isProUser = items.isPro || false;
    if (items.minDelay) minDelayMs = items.minDelay * 1000;
    if (items.maxDelay) maxDelayMs = items.maxDelay * 1000;
    if (items.autoLike !== undefined) autoLike = items.autoLike;

    if (isBotActive) {
        startBot();
    }
});

function getRandomDelay() {
    return Math.floor(Math.random() * (maxDelayMs - minDelayMs + 1) + minDelayMs);
}

function sleep(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
}

function startBot() {
    if (processingLoopId) return;
    processingLoopId = setTimeout(processNextTweet, 2000); // Give page time to load
}

function stopBot() {
    if (processingLoopId) {
        clearTimeout(processingLoopId);
        processingLoopId = null;
    }
}

async function processNextTweet() {
    if (!isBotActive) return;

    // Check Freemium limits
    const today = new Date().toISOString().split('T')[0];
    const localData = await chrome.storage.local.get(['dailyCount', 'lastResetDate']);
    let currentCount = localData.dailyCount || 0;
    let lastReset = localData.lastResetDate || '';

    if (lastReset !== today) {
        currentCount = 0;
        lastReset = today;
        await chrome.storage.local.set({ dailyCount: 0, lastResetDate: today });
    }

    if (!isProUser && currentCount >= 5) {
        console.log("X Automator: Free tier limit reached (5/day). Upgrade to Pro.");
        // Turn off bot
        stopBot();
        chrome.storage.sync.set({ isActive: false });
        return;
    }

    try {
        console.log("X Automator: Finding next tweet...");
        
        // Find tweets
        // Typically articles with role="article" on timeline
        const tweets = Array.from(document.querySelectorAll('article[data-testid="tweet"]'));
        
        const unhandledTweets = [];
        
        for (const tweet of tweets) {
            // Give each tweet a unique-ish ID based on its text content for simplicity
            // or we could use the link to the tweet if available
            const tweetTextElem = tweet.querySelector('[data-testid="tweetText"]');
            if (!tweetTextElem) continue; // Skip ads or empty tweets

            const tweetText = tweetTextElem.textContent.trim();
            if(!tweetText) continue;
            
            const contentStr = tweetText.substring(0, 40);
            if (ourGeneratedReplies.has(contentStr)) {
                // We generated this reply, do not process it!
                continue;
            }

            // Basic hash/identifier based on text + time
            const timeElem = tweet.querySelector('time');
            const tweetId = `${contentStr}_${timeElem ? timeElem.getAttribute('datetime') : ''}`;

            if (!processedTweets.has(tweetId)) {
                unhandledTweets.push({ element: tweet, text: tweetText, id: tweetId });
            }
        }

        let targetTweet = null;
        let selectedTweetText = "";

        if (unhandledTweets.length > 0) {
            // Pick randomly from the unhandled tweets in view
            const randomIndex = Math.floor(Math.random() * unhandledTweets.length);
            const selected = unhandledTweets[randomIndex];
            
            targetTweet = selected.element;
            selectedTweetText = selected.text;
            
            processedTweets.add(selected.id);
                
            // Keep set size manageable
            if (processedTweets.size > 1000) {
                const firstItem = processedTweets.values().next().value;
                processedTweets.delete(firstItem);
            }
            if (ourGeneratedReplies.size > 500) {
                const firstReply = ourGeneratedReplies.values().next().value;
                ourGeneratedReplies.delete(firstReply);
            }
                
            console.log(`X Automator: Found target tweet (chose randomly from ${unhandledTweets.length} options).`);
                
            await handleTweetInteraction(targetTweet, selectedTweetText);
        } else {
            // No unhandled tweets in view, let's scroll
            console.log("X Automator: No new tweets, scrolling smoothly...");
            window.scrollBy({ top: window.innerHeight * 0.8, left: 0, behavior: 'smooth' });
            await sleep(2500);
        }

    } catch (error) {
        console.error("X Automator Error:", error);
    } finally {
        if (isBotActive) {
            // Wait for next cycle
            const nextCycleDelay = getRandomDelay();
            console.log(`X Automator: Waiting ${nextCycleDelay}ms before next check.`);
            processingLoopId = setTimeout(processNextTweet, nextCycleDelay);
        }
    }
}

async function handleTweetInteraction(tweetElem, tweetText) {
    // 1. Ask background script for reply
    console.log("X Automator: Asking AI for reply/follow evaluation...");
    const aiResponse = await new Promise((resolve, reject) => {
        chrome.runtime.sendMessage({ action: 'generateReply', tweetText: tweetText }, response => {
            if (response && response.success) {
                resolve(response);
            } else {
                reject(new Error(response?.error || 'Unknown error from background script'));
            }
        });
    });

    const replyText = aiResponse.reply;
    const isRelevantToFollow = aiResponse.isRelevantToFollow;

    console.log("X Automator: AI Reply Generated:", replyText);
    
    // Add to our generated replies set so we ignore it if it appears in stream
    ourGeneratedReplies.add(replyText.substring(0, 40));

    // Increment daily count
    const tDay = new Date().toISOString().split('T')[0];
    const lData = await chrome.storage.local.get(['dailyCount', 'lastResetDate']);
    let cCount = lData.dailyCount || 0;
    if (lData.lastResetDate === tDay) {
        await chrome.storage.local.set({ dailyCount: cCount + 1 });
    }

    // Minor delay to feel human
    await sleep(getRandomDelay() / 3);

    // 2. Click Like (if enabled)
    if (autoLike) {
        const likeBtn = tweetElem.querySelector('[data-testid="like"]');
        if (likeBtn) {
            console.log("X Automator: Liking tweet.");
            likeBtn.click();
            await sleep(1000);
        }
    }

    // 3. Click Reply to open compose box
    const replyBtn = tweetElem.querySelector('[data-testid="reply"]');
    if (!replyBtn) {
        throw new Error("Could not find reply button on tweet.");
    }
    console.log("X Automator: Clicking reply button.");
    replyBtn.click();
    
    // Wait for the modal/reply box to appear
    await sleep(2000); 

    // 4. Inject Text into React Draft Editor
    const editorScope = document.querySelector('[data-testid="tweetTextarea_0"]');
    let contentEditable = null;

    if (editorScope) {
        contentEditable = editorScope.querySelector('[contenteditable="true"]') || editorScope.querySelector('[role="textbox"]');
    }

    if (!contentEditable) {
        console.error("X Automator: Could not find editor scope. Trying fallback.");
        // Try finding generic content editable we just opened via modal
        const activeModal = document.querySelector('[aria-labelledby="modal-header"]') || document.body;
        // Find the focused element or the first textbox
        contentEditable = activeModal.querySelector('[contenteditable="true"][role="textbox"]');
        
        if (!contentEditable) {
            console.error("X Automator: Cannot find any generic contenteditable editor");
            return;
        }
    }

    console.log("X Automator: Injecting text into editor.");
    await injectTextIntoDraftEditor(contentEditable, replyText);

    // Minor delay after typing
    await sleep(1000);

    // 5. Click the submit reply button
    const submitBtn = document.querySelector('[data-testid="tweetButton"]'); // on modal it's tweetButton, inline sometimes tweetButtonInline
    if (submitBtn && !submitBtn.disabled) {
        console.log("X Automator: Clicking post reply.");
        submitBtn.click();
    } else {
        const modalPostBtn = document.querySelector('[data-testid="tweetButtonInline"]') || document.querySelector('[data-testid="tweetButton"]');
        if (modalPostBtn && !modalPostBtn.disabled) {
            console.log("X Automator: Clicking post reply (fallback).");
            modalPostBtn.click();
        } else {
            console.error("X Automator: Post button not found or disabled. Injection failed?");
        }
    }
    
    // Wait for animation
    await sleep(2000);

    // 6. Follow author if AI determined they are relevant
    if (isRelevantToFollow) {
        console.log("X Automator: AI marked user as relevant to follow. Attempting to follow...");
        const authorLink = tweetElem.querySelector('[data-testid="User-Name"] a');
        if (authorLink) {
            authorLink.click();
            await sleep(3000); // Wait for profile page to load
            
            const allButtons = Array.from(document.querySelectorAll('[data-testid$="-follow"]'));
            const followBtn = allButtons.find(b => b.textContent.trim() === 'Follow');
            
            if (followBtn) {
                followBtn.click();
                console.log("X Automator: Followed user on profile.");
                await sleep(1000);
            } else {
                console.log("X Automator: Could not locate Follow button on profile. Maybe already following?");
            }
            
            // Click Home button to return to feed
            const homeLink = document.querySelector('a[data-testid="AppTabBar_Home_Link"]');
            if (homeLink) {
                console.log("X Automator: Returning to Home feed.");
                homeLink.click();
                await sleep(3000); // Wait for home page to reload
            } else {
                window.history.back(); // Fallback
                await sleep(3000);
            }
        }
    }
}

// Complex injection function for React/Draft.js editors
async function injectTextIntoDraftEditor(editor, text) {
    editor.focus();
    await sleep(200);

    // 1. Try modern InputEvent
    try {
        const inputEvent = new InputEvent('beforeinput', {
            inputType: 'insertText',
            data: text,
            bubbles: true,
            cancelable: true
        });
        editor.dispatchEvent(inputEvent);
        
        const inputEvent2 = new InputEvent('input', {
            inputType: 'insertText',
            data: text,
            bubbles: true,
            cancelable: true
        });
        editor.dispatchEvent(inputEvent2);
    } catch(e) {}

    // 2. Fallback to DataTransfer / Paste event which Twitter heavily relies on
    const dataTransfer = new DataTransfer();
    dataTransfer.setData('text/plain', text);

    const pasteEvent = new ClipboardEvent('paste', {
        clipboardData: dataTransfer,
        bubbles: true,
        cancelable: true
    });

    editor.dispatchEvent(pasteEvent);
    
    // 3. Last resort DOM brute force (might get cleared by React)
    if (!editor.textContent.includes(text.substring(0, 5))) {
         // Some react editors need this initial seed
         document.execCommand('insertText', false, text);
    }
}
