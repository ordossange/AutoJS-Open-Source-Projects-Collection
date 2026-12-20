from dataclasses import dataclass
from typing import Optional

@dataclass
class TwitterAccount:
    """Data model for Twitter accounts"""
    id: str
    username: str
    api_key: str
    api_secret: str
    access_token: str
    access_token_secret: str
    bearer_token: str
    is_active: bool = True
    
    def to_dict(self) -> dict:
        """Convert to dictionary"""
        return {
            'id': self.id,
            'username': self.username,
            'api_key': self.api_key,
            'api_secret': self.api_secret,
            'access_token': self.access_token,
            'access_token_secret': self.access_token_secret,
            'bearer_token': self.bearer_token,
            'is_active': self.is_active
        }

@dataclass
class Tweet:
    """Data model for tweets"""
    id: str
    text: str
    author: str
    created_at: str
    retweet_count: int = 0
    like_count: int = 0
    
@dataclass
class GeneratedContent:
    """Data model for AI-generated content"""
    tweet_id: str
    account_id: str
    content: str
    type: str  # 'reply' or 'comment'
    posted: bool = False
