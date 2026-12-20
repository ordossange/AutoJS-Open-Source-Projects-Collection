import google.generativeai as genai
from typing import Optional
from config.config import Config

class AIContentGenerator:
    """Generates AI content using Google Gemini API"""
    
    def __init__(self, api_key: str = None):
        """Initialize Gemini client"""
        key = api_key or Config.GEMINI_API_KEY
        genai.configure(api_key=key)
        self.model = genai.GenerativeModel(Config.AI_MODEL)
        self.initialized = bool(key)
    
    def generate_tweet(self, topic: str, style: str = "professional") -> Optional[str]:
        """Generate a tweet based on topic"""
        if not self.initialized:
            return None
        
        try:
            prompt = f"""Generate a creative and engaging tweet about the following topic in a {style} tone.
Topic: {topic}

Requirements:
- Keep it under 280 characters
- Make it engaging and relevant
- Include relevant hashtags if appropriate
- Do not use quotes

Just provide the tweet text, nothing else."""
            
            response = self.model.generate_content(
                f"You are a creative social media expert who writes engaging tweets.\n\n{prompt}",
                generation_config=genai.types.GenerationConfig(
                    temperature=Config.TEMPERATURE,
                    max_output_tokens=100
                )
            )
            
            return response.text.strip() if response.text else None
        except Exception as e:
            print(f"Error generating tweet: {e}")
            return None
    
    def generate_reply(self, tweet_text: str, tone: str = "friendly") -> Optional[str]:
        """Generate a reply to a tweet"""
        if not self.initialized:
            return None
        
        try:
            prompt = f"""Generate a thoughtful and engaging reply to the following tweet in a {tone} tone.
Original Tweet: {tweet_text}

Requirements:
- Keep it under 280 characters
- Be relevant and add value to the conversation
- Match the tone appropriately
- Do not repeat the original tweet

Just provide the reply text, nothing else."""
            
            response = self.model.generate_content(
                f"You are a helpful social media expert who writes engaging replies.\n\n{prompt}",
                generation_config=genai.types.GenerationConfig(
                    temperature=Config.TEMPERATURE,
                    max_output_tokens=100
                )
            )
            
            return response.text.strip() if response.text else None
        except Exception as e:
            print(f"Error generating reply: {e}")
            return None
    
    def generate_comment(self, tweet_text: str, account_style: str = "default") -> Optional[str]:
        """Generate a comment for a tweet from a specific account perspective"""
        if not self.initialized:
            return None
        
        try:
            style_descriptions = {
                "professional": "professional and informative",
                "casual": "casual and friendly",
                "witty": "witty and humorous",
                "supportive": "supportive and encouraging",
                "analytical": "analytical and insightful"
            }
            
            style = style_descriptions.get(account_style, "engaging and relevant")
            
            prompt = f"""Generate a {style} comment/reply to the following tweet.
Tweet: {tweet_text}

Requirements:
- Keep it under 280 characters
- Make it engaging and add value
- Do not repeat the tweet
- Be authentic and genuine

Just provide the comment text, nothing else."""
            
            response = self.model.generate_content(
                f"You are a social media expert who writes authentic and engaging comments.\n\n{prompt}",
                generation_config=genai.types.GenerationConfig(
                    temperature=Config.TEMPERATURE,
                    max_output_tokens=100
                )
            )
            
            return response.text.strip() if response.text else None
        except Exception as e:
            print(f"Error generating comment: {e}")
            return None
    
    def generate_multiple_comments(self, tweet_text: str, count: int, 
                                  styles: list = None) -> list:
        """Generate multiple comments for a tweet"""
        if styles is None:
            styles = ["professional", "casual", "supportive", "witty", "analytical"][:count]
        
        comments = []
        for style in styles[:count]:
            comment = self.generate_comment(tweet_text, style)
            if comment:
                comments.append({
                    'style': style,
                    'content': comment
                })
        
        return comments
    
    def generate_comments_for_accounts(self, tweet_text: str, 
                                      accounts: list) -> dict:
        """Generate unique comments for each account
        
        Args:
            tweet_text: The tweet content to generate replies for
            accounts: List of TwitterAccount objects
            
        Returns:
            Dictionary mapping account_id to generated comment
        """
        if not self.initialized:
            return {}
        
        style_options = [
            "professional", "casual", "witty", "supportive", 
            "analytical", "enthusiastic", "thoughtful", "humorous"
        ]
        
        account_comments = {}
        
        for i, account in enumerate(accounts):
            # Use different style for each account
            style = style_options[i % len(style_options)]
            comment = self.generate_comment(tweet_text, style)
            
            if comment:
                account_comments[account.id] = {
                    'username': account.username,
                    'style': style,
                    'content': comment
                }
        
        return account_comments
