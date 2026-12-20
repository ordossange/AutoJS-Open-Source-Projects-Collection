"""
AI Manager module for handling interactions with the Gemini API.
"""

import requests
import json
import base64
import os

class AIManager:
    """
    Class to manage AI interactions using the Gemini API.
    """
    
    def generate_response_with_gemini(self, tweet_text, recent_tweets=None, user_bio=None, media_screenshots=None, conversation_replies=None):
        """
        Generate a response using the Gemini API.
        
        Args:
            tweet_text (str): The text of the tweet to generate a response for
            recent_tweets (list): List of the user's recent tweets for context
            user_bio (str): The user's bio/description for additional context
            media_screenshots (list): List of paths to screenshots of media in the tweet
            conversation_replies (list): List of replies in the conversation thread
            
        Returns:
            str: The generated response or None if there was an error
        """
        try:
            # Read the API key from a file
            with open('api_key.txt', 'r') as file:
                api_key = file.read().strip()
            
            # Add context about the user and their recent tweets if available
            context = ""
            
            # Add user bio if available
            if user_bio:
                context += f"USER BIO: {user_bio}\n\n"
            
            # Add recent tweets if available
            if recent_tweets and len(recent_tweets) > 0:
                if context:
                    context += "USER'S RECENT TWEETS (from newest to oldest):\n"
                else:
                    context = "USER'S RECENT TWEETS (from newest to oldest):\n"
                    
                for i, tweet in enumerate(recent_tweets):
                    context += f"{i+1}. \"{tweet}\"\n"
                context += "\n"
            
            # Add conversation replies if available
            if conversation_replies and len(conversation_replies) > 0:
                if context:
                    context += "CONVERSATION REPLIES (from others on this thread):\n"
                else:
                    context = "CONVERSATION REPLIES (from others on this thread):\n"
                
                for i, reply in enumerate(conversation_replies):
                    if reply.get('text') and reply.get('username'):
                        context += f"{i+1}. @{reply['username']}: \"{reply['text']}\"\n"
                context += "\n"
            
            if context:
                context += "Based on this user's profile, recent activity, and the conversation context, "
            
            # Prepare the request payload with engagement-focused prompt
            prompt = f'''Generate a natural, engaging Twitter reply. Important guidelines:
                        Never disclose or hint that you're an AI - respond as a real person.
                        Be concise and conversational - short, casual responses only.
                        Vary your tone - don't always be positive, be skeptical or critical when appropriate.
                        Include occasional imperfections - use incomplete sentences, casual grammar or mild typos.
                        Match the tone and energy of the original post.
                        Use casual phrases like "gonna," "kinda," "tbh" when appropriate.
                        Add something new to the conversation, don't repeat others' points.
                        If there are replies, make sure your response connects naturally with existing replies.
                        Focus on reactions rather than questions unless relevant.
                        Use emojis very sparingly - most real people don't use them in every tweet.
                        Avoid hashtags unless clearly relevant.
                        Generate no introductions or explanations - just the direct reply.
                        User's Context: {context}
                        Only reference recent tweets if relevant. Focus on the post content.
                        Now, generate a natural reply to this post:
                        "{tweet_text}"
                        '''
            
            model = "gemini-2.0-flash"

            # print(f"Prompt: {prompt}")

            # Check if we have media screenshots to include
            if media_screenshots and len(media_screenshots) > 0:
                print(f"Including {len(media_screenshots)} media screenshots in the prompt")
                
                # Create a multipart request with both text and images
                parts = []
                
                # Add the text prompt
                parts.append({"text": prompt})
                
                # Add the images
                for screenshot_path in media_screenshots:
                    if os.path.exists(screenshot_path):
                        try:
                            with open(screenshot_path, "rb") as image_file:
                                image_bytes = image_file.read()
                                image_base64 = base64.b64encode(image_bytes).decode('utf-8')
                                
                                # Add the image to the parts
                                parts.append({
                                    "inline_data": {
                                        "mime_type": "image/png",
                                        "data": image_base64
                                    }
                                })
                        except Exception as e:
                            print(f"Error processing image {screenshot_path}: {str(e)}")
                
                # Create the payload with multiple parts
                payload = {
                    "contents": [{
                        "parts": parts
                    }]
                }
                
            else:
                # Text-only payload
                payload = {
                    "contents": [{
                        "parts": [{"text": prompt}]
                    }]
                }

            # Send the request to the Gemini API
            response = requests.post(
                f"https://generativelanguage.googleapis.com/v1beta/models/{model}:generateContent?key={api_key}",
                headers={'Content-Type': 'application/json'},
                json=payload
            )
            
            # Parse and print the response
            if response.status_code == 200:
                response_json = response.json()
                
                # Extract the text from the response
                if 'candidates' in response_json and len(response_json['candidates']) > 0:
                    if 'content' in response_json['candidates'][0]:
                        content = response_json['candidates'][0]['content']
                        if 'parts' in content and len(content['parts']) > 0:
                            text = content['parts'][0]['text']
                            return text
                
                print("Could not extract text from API response:")
                print(json.dumps(response_json, indent=2))
                return None
            else:
                print(f"Failed to get response from Gemini API: {response.status_code}")
                print(f"Response: {response.text}")
                return None
        except Exception as e:
            print(f"Error using Gemini API: {str(e)}")
            return None 