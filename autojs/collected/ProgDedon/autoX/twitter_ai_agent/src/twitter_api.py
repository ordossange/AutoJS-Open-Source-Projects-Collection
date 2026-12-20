import tweepy
from typing import List, Optional
from config.config import Config
from src.models import Tweet

class TwitterAPI:
    """Handles Twitter API operations"""
    
    def __init__(self, api_key: str, api_secret: str, access_token: str, 
                 access_token_secret: str, bearer_token: str):
        """Initialize Twitter API client"""
        try:
            self.client = tweepy.Client(
                bearer_token=bearer_token,
                consumer_key=api_key,
                consumer_secret=api_secret,
                access_token=access_token,
                access_token_secret=access_token_secret,
                wait_on_rate_limit=True
            )
            self.auth = tweepy.OAuthHandler(api_key, api_secret)
            self.auth.set_access_token(access_token, access_token_secret)
            self.api = tweepy.API(self.auth)
            self.authenticated = True
        except Exception as e:
            print(f"Error authenticating with Twitter: {e}")
            self.authenticated = False
    
    def verify_credentials(self) -> bool:
        """Verify if credentials are valid"""
        try:
            self.api.verify_credentials()
            return True
        except:
            return False
    
    def get_user_info(self) -> Optional[dict]:
        """Get authenticated user information"""
        try:
            user = self.api.verify_credentials()
            return {
                'id': user.id,
                'username': user.screen_name,
                'name': user.name,
                'followers': user.followers_count
            }
        except Exception as e:
            print(f"Error getting user info: {e}")
            return None
    
    def post_tweet(self, text: str) -> Optional[str]:
        """Post a tweet"""
        try:
            response = self.client.create_tweet(text=text)
            return response.data.get('id')
        except Exception as e:
            print(f"Error posting tweet: {e}")
            return None
    
    def post_reply(self, tweet_id: str, text: str) -> Optional[str]:
        """Post a reply to a tweet"""
        try:
            response = self.client.create_tweet(
                text=text,
                reply_settings="public",
                in_reply_to_tweet_id=int(tweet_id)
            )
            return response.data.get('id')
        except Exception as e:
            print(f"Error posting reply: {e}")
            return None
    
    def get_tweet_by_id(self, tweet_id: str) -> Optional[Tweet]:
        """Get a specific tweet by ID"""
        try:
            tweet = self.client.get_tweet(
                id=int(tweet_id),
                tweet_fields=['created_at', 'public_metrics'],
                expansions=['author_id'],
                user_fields=['username']
            )
            
            if tweet.data:
                author = 'Unknown'
                if tweet.includes and 'users' in tweet.includes:
                    author = tweet.includes['users'][0].username
                
                return Tweet(
                    id=tweet.data.id,
                    text=tweet.data.text,
                    author=author,
                    created_at=str(tweet.data.created_at),
                    retweet_count=tweet.data.public_metrics.get('retweet_count', 0),
                    like_count=tweet.data.public_metrics.get('like_count', 0)
                )
            return None
        except Exception as e:
            print(f"Error getting tweet: {e}")
            return None
    
    def search_tweets(self, query: str, max_results: int = 10) -> List[Tweet]:
        """Search for tweets"""
        try:
            tweets = self.client.search_recent_tweets(
                query=query,
                max_results=max_results,
                tweet_fields=['created_at', 'public_metrics'],
                expansions=['author_id'],
                user_fields=['username']
            )
            
            result = []
            if tweets.data:
                users = {user.id: user.username for user in tweets.includes['users']}
                for tweet in tweets.data:
                    result.append(Tweet(
                        id=tweet.id,
                        text=tweet.text,
                        author=users.get(tweet.author_id, 'Unknown'),
                        created_at=str(tweet.created_at),
                        retweet_count=tweet.public_metrics.get('retweet_count', 0),
                        like_count=tweet.public_metrics.get('like_count', 0)
                    ))
            return result
        except Exception as e:
            print(f"Error searching tweets: {e}")
            return []
    
    def like_tweet(self, tweet_id: str) -> bool:
        """Like a tweet"""
        try:
            self.client.like(id=int(tweet_id))
            return True
        except Exception as e:
            print(f"Error liking tweet: {e}")
            return False
    
    def retweet(self, tweet_id: str) -> bool:
        """Retweet a tweet"""
        try:
            self.client.retweet(id=int(tweet_id))
            return True
        except Exception as e:
            print(f"Error retweeting: {e}")
            return False
