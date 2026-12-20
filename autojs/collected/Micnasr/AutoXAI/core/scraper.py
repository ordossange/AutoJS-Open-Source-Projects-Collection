"""
Scraper module for finding suitable tweets to reply to.
"""

import os
import json
import time
import random
from datetime import datetime, timedelta
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.common.exceptions import TimeoutException, NoSuchElementException, StaleElementReferenceException
from config import (
    TWITTER_URL,
    TWITTER_HOME_URL,
    MAX_POSTS_TO_SCRAPE,
    DATA_DIR,
    MAX_REPLIES_THRESHOLD,
    MAX_HOURS_OLD,
    MIN_TWEET_CHAR_LENGTH
)
from . import BrowserManager

class TwitterScraper:
    """
    Class to scrape Twitter for suitable tweets to reply to.
    """
    
    def __init__(self, driver, verbose=False, log_callback=None):
        """
        Initialize the scraper.
        
        Args:
            driver: Selenium WebDriver instance
            verbose: Whether to output detailed logs
            log_callback: Optional callback function to receive log messages
        """
        self.driver = driver
        self.scraped_posts = []
        self.verbose = verbose
        self.log_callback = log_callback
        
        # Create data directory if it doesn't exist
        if not os.path.exists(DATA_DIR):
            os.makedirs(DATA_DIR, exist_ok=True)
    
    def log(self, message, level="INFO"):
        """
        Log a message with the specified level.
        
        Args:
            message (str): Message to log
            level (str): Log level (INFO, DEBUG, WARNING, ERROR)
        """
        # Skip debug messages if not in verbose mode
        if level == "DEBUG" and not self.verbose:
            return
            
        prefix = f"[{level}]"
        formatted_message = f"{prefix} {message}"
        
        # Print to console
        print(formatted_message)
        
        # Send to UI if callback exists
        if self.log_callback:
            self.log_callback(formatted_message)
    
    def info(self, message):
        """Log an info level message."""
        self.log(message, "INFO")
    
    def debug(self, message):
        """Log a debug level message (only in verbose mode)."""
        self.log(message, "DEBUG")
    
    def warning(self, message):
        """Log a warning level message."""
        self.log(message, "WARNING")
    
    def error(self, message):
        """Log an error level message."""
        self.log(message, "ERROR")
    
    def scrape_homepage_posts(self, stop_at_suitable=False):
        """
        Scrape posts from the Twitter homepage.
        
        Args:
            stop_at_suitable (bool): If True, stop and return the first suitable tweet found
                                    If False, scrape all posts up to MAX_POSTS_TO_SCRAPE
        
        Returns:
            If stop_at_suitable is True: dict or None - The first suitable tweet or None if none found
            If stop_at_suitable is False: list - List of dictionaries containing post data
        """
        self.info(f"{'Finding a suitable tweet' if stop_at_suitable else 'Scraping homepage posts'}...")
        
        # Find all tweet articles
        articles = self._find_tweet_articles()
        if not articles:
            self.debug("No tweets found on the page")
            return None if stop_at_suitable else []
            
        self.debug(f"Found {len(articles)} potential tweets")
        
        # Limit the number of posts to scrape
        articles = articles[:min(len(articles), MAX_POSTS_TO_SCRAPE)]
        
        # If we're looking for all posts, initialize the list
        if not stop_at_suitable:
            self.scraped_posts = []
        
        # Print criteria if we're looking for a suitable tweet
        if stop_at_suitable:
            self._print_selection_criteria()
        
        # Process each post
        for i, article in enumerate(articles):
            try:
                if stop_at_suitable:
                    self.debug(f"Evaluating tweet {i+1}...")
                
                post_data = self._extract_post_data(article, i+1)
                
                # Skip ads or invalid posts
                if not post_data or not post_data.get('time'):
                    if stop_at_suitable:
                        self.debug(f"Tweet {i+1} is an ad or invalid, skipping")
                    continue
                
                if stop_at_suitable:
                    # Check if this tweet is suitable
                    is_suitable, reason = self._is_tweet_suitable(post_data, i+1)
                    if is_suitable:
                        # Process the suitable tweet (screenshots, user info)
                        self._process_suitable_tweet(post_data)
                        
                        # Save this single tweet
                        self.scraped_posts = [post_data]
                        self._save_scraped_data(self.scraped_posts)
                        
                        return post_data
                else:
                    # Add to our collection of posts
                    self.scraped_posts.append(post_data)
                    
            except StaleElementReferenceException:
                self.debug(f"Tweet {i+1} became stale, skipping")
            except Exception as e:
                self.error(f"Error processing tweet {i+1}: {str(e)}")
        
        # If we're looking for a suitable tweet and didn't find one
        if stop_at_suitable:
            self.info("No suitable tweet found to reply to.")
            return None
        
        # Filter out ads (posts with no time)
        filtered_posts = []
        ads_count = 0
        for post in self.scraped_posts:
            if post['time']:
                filtered_posts.append(post)
            else:
                ads_count += 1
        
        if ads_count > 0:
            self.debug(f"Filtered out {ads_count} ads (posts with no time)")
        
        # Update scraped_posts with filtered list
        self.scraped_posts = filtered_posts
        
        # Save the scraped data
        self._save_scraped_data(self.scraped_posts)
        
        return self.scraped_posts
    
    def find_suitable_tweet(self):
        """
        Find a suitable tweet to reply to by evaluating tweets one by one.
        This is more efficient than scraping all tweets first and then selecting one.
        
        Returns:
            dict: Selected tweet data or None if no suitable tweet is found
        """
        return self.scrape_homepage_posts(stop_at_suitable=True)
    
    def select_tweet_to_reply(self):
        """
        Select a tweet to reply to based on criteria from config.
        First scrapes all posts, then selects the best one.
        
        Returns:
            dict: Selected tweet data or None if no suitable tweet is found
        """
        self.info("Selecting a tweet to reply to...")
        
        # First, make sure we have scraped posts
        if not self.scraped_posts:
            self.scrape_homepage_posts(stop_at_suitable=False)
        
        if not self.scraped_posts:
            self.info("No tweets found to select from.")
            return None
        
        self._print_selection_criteria()
        
        # Evaluate each post against our criteria
        for i, post in enumerate(self.scraped_posts):
            is_suitable, reason = self._is_tweet_suitable(post, i+1)
            if is_suitable:
                # Process the suitable tweet (screenshots, user info)
                self._process_suitable_tweet(post)
                return post
        
        self.info("No suitable tweet found to reply to.")
        return None
    
    def get_conversation_replies(self, post_url, max_replies=10):
        """
        Navigate to a tweet's conversation and fetch replies.
        
        Args:
            post_url (str): URL of the post to get replies for
            max_replies (int): Maximum number of replies to fetch
            
        Returns:
            list: List of dictionaries containing reply data
        """
        self.info(f"\nNavigating to conversation: {post_url}")
        self.driver.get(post_url)
        
        # Wait for page to load
        time.sleep(3)
        
        # Find all tweet articles
        articles = self._find_tweet_articles()
        if not articles:
            self.debug("No replies found on the conversation page")
            return []
            
        self.debug(f"Found {len(articles)} potential replies")
        
        # Skip the first article as it's typically the original tweet
        if len(articles) > 1:
            articles = articles[1:min(len(articles), max_replies + 1)]
        
        # Process each reply
        replies = []
        for i, article in enumerate(articles):
            try:
                # Extract only the necessary data from the reply to avoid serialization errors
                username = "Unknown"
                username_elements = article.find_elements(By.CSS_SELECTOR, '[data-testid="User-Name"]')
                if username_elements:
                    username_text = username_elements[0].text
                    if username_text:
                        # Username might be in format "Username\n@handle\ntime"
                        username = username_text.split('\n')[0]
                
                # Get post text
                text = ""
                text_elements = article.find_elements(By.CSS_SELECTOR, '[data-testid="tweetText"]')
                if text_elements:
                    text = text_elements[0].text
                
                # Get post time to verify it's not an ad
                time_text = ""
                time_elements = article.find_elements(By.CSS_SELECTOR, 'time')
                if time_elements:
                    time_text = time_elements[0].text
                
                # If we have time and text, it's a valid reply, not an ad
                if time_text and text:
                    reply_data = {
                        'username': username,
                        'text': text,
                        'time': time_text
                    }
                    replies.append(reply_data)
                    self.debug(f"Extracted reply {i+1} from @{username}")
                else:
                    self.debug(f"Skipping reply {i+1} (likely an ad or invalid)")
                    
            except StaleElementReferenceException:
                self.debug(f"Reply {i+1} became stale, skipping")
            except Exception as e:
                self.error(f"Error processing reply {i+1}: {str(e)}")
        
        self.info(f"Extracted {len(replies)} replies from the conversation")
        return replies
    
    def get_user_recent_tweets(self, profile_url, num_tweets=5):
        """
        Navigate to a user's profile and fetch their recent tweets and bio.
        
        Args:
            profile_url (str): URL of the user's profile
            num_tweets (int): Number of recent tweets to fetch
            
        Returns:
            tuple: (list of recent tweet texts, user bio)
        """
        self.info(f"\nNavigating to user profile: {profile_url}")
        self.driver.get(profile_url)
        
        # Wait for profile to load
        time.sleep(3)
        
        # Extract user's bio/description
        user_bio = ""
        try:
            bio_elem = self.driver.find_elements(By.CSS_SELECTOR, '[data-testid="UserDescription"]')
            if bio_elem:
                user_bio = bio_elem[0].text
            else:
                self.debug("No user bio found")
        except Exception as e:
            self.error(f"Error extracting user bio: {str(e)}")
        
        # Find tweets on the profile
        articles = self._find_tweet_articles()
        
        if not articles:
            self.debug("No tweets found on the profile")
            return [], user_bio
        
        # Limit the number of tweets to fetch
        articles = articles[:min(len(articles), num_tweets)]
        
        recent_tweets = []
        for i, article in enumerate(articles):
            try:
                # Extract tweet text
                tweet_text_elem = article.find_elements(By.CSS_SELECTOR, '[data-testid="tweetText"]')
                
                if tweet_text_elem:
                    tweet_text = tweet_text_elem[0].text
                    recent_tweets.append(tweet_text)
                    self.debug(f"Found recent tweet {i+1}")
            except StaleElementReferenceException:
                self.debug(f"Tweet {i+1} became stale, skipping")
            except Exception as e:
                self.error(f"Error extracting tweet {i+1}: {str(e)}")
        
        return recent_tweets, user_bio
    
    def _find_tweet_articles(self):
        """
        Find tweet article elements on the current page.
        
        Returns:
            list: List of WebElement objects representing tweets
        """
        articles = self.driver.find_elements(By.CSS_SELECTOR, 'article')
        if not articles:
            self.debug("No articles found, trying alternative selectors")
            articles = self.driver.find_elements(By.CSS_SELECTOR, '[data-testid="tweet"]')
        
        return articles
    
    def _print_selection_criteria(self):
        """Print the criteria used for selecting suitable tweets."""
        self.debug(f"Looking for tweets with:")
        self.debug(f"- Under {MAX_REPLIES_THRESHOLD} replies")
        self.debug(f"- Posted within the last {MAX_HOURS_OLD} hours")
        self.debug(f"- Minimum content length of {MIN_TWEET_CHAR_LENGTH} characters")
    
    def _is_tweet_suitable(self, post_data, index):
        """
        Check if a tweet meets the criteria to be considered suitable.
        
        Args:
            post_data (dict): Tweet data dictionary
            index (int): Tweet index for logging
            
        Returns:
            tuple: (is_suitable (bool), reason (str or None))
        """
        now = datetime.now()
        
        # Check minimum content length
        if len(post_data['text'].strip()) < MIN_TWEET_CHAR_LENGTH:
            if index is not None:
                self.debug(f"Tweet {index} content too short, skipping")
            return False, "Content too short"
            
        # Check if the post has fewer replies than the threshold
        if post_data['stats']['replies'] >= MAX_REPLIES_THRESHOLD:
            if index is not None:
                self.debug(f"Tweet {index} has too many replies ({post_data['stats']['replies']}), skipping")
            return False, f"Too many replies: {post_data['stats']['replies']}"
        
        # Parse the time to check if it's within the time threshold
        time_str = post_data['time'].split(' ')[0]
        if 'h' in time_str:
            hours_ago = int(time_str.replace('h', ''))
            post_time = now - timedelta(hours=hours_ago)
        elif 'm' in time_str:
            minutes_ago = int(time_str.replace('m', ''))
            post_time = now - timedelta(minutes=minutes_ago)
        else:
            if index is not None:
                self.debug(f"Tweet {index} time format not recognized, skipping")
            return False, "Time format not recognized"
        
        if (now - post_time).total_seconds() > MAX_HOURS_OLD * 3600:
            if index is not None:
                self.debug(f"Tweet {index} is too old, skipping")
            return False, "Tweet too old"
        
        # If we get here, the tweet meets all criteria
        if index is not None:
            self.debug(f"\nFound suitable tweet to respond to:")
            self.debug(f"Username: {post_data['username']}")
            self.debug(f"Time: {post_data['time']}")
            self.debug(f"Content: {post_data['text']}")
            self.debug(f"Content length: {len(post_data['text'].strip())} characters")
            self.debug(f"Replies: {post_data['stats']['replies']}")
        
        return True, None
    
    def _process_suitable_tweet(self, post_data):
        """
        Process a suitable tweet by taking screenshots and fetching user info.
        
        Args:
            post_data (dict): Tweet data dictionary
        """
        # Check if the post has media
        if post_data.get('has_media', False) and post_data.get('media_info', []):
            self.debug(f"Tweet contains media (images/videos/GIFs)")
            
            # Create a directory for screenshots if it doesn't exist
            screenshots_dir = os.path.join(DATA_DIR, 'screenshots')
            if not os.path.exists(screenshots_dir):
                os.makedirs(screenshots_dir)
            
            # Print the full path of the screenshots directory
            abs_screenshots_dir = os.path.abspath(screenshots_dir)
            self.debug(f"Screenshots will be saved to: {abs_screenshots_dir}")
            
            # Get the original post element
            post_element = post_data.get('_element')
            if post_element:
                # Take screenshots of media elements
                media_screenshots = []
                
                # Find media elements again
                img_elements = post_element.find_elements(By.CSS_SELECTOR, 'img.css-9pa8cd')
                for i, img in enumerate(img_elements):
                    # Skip profile pictures and other non-content images
                    src = img.get_attribute('src')
                    alt = img.get_attribute('alt')
                    if src and ('twimg.com/media' in src or 'format=jpg' in src or 'format=png' in src):
                        if alt != "Profile picture":
                            timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
                            screenshot_path = os.path.join(screenshots_dir, f"tweet_media_{timestamp}_{i}.png")
                            
                            try:
                                # Take screenshot using the browser manager
                                browser_manager = BrowserManager(verbose=False)
                                browser_manager.driver = self.driver
                                if browser_manager.take_element_screenshot(img, screenshot_path):
                                    media_screenshots.append(screenshot_path)
                            except Exception as e:
                                self.error(f"Error taking screenshot of image: {str(e)}")
                
                # Look for video elements
                video_elements = post_element.find_elements(By.CSS_SELECTOR, 'video')
                for i, video in enumerate(video_elements):
                    timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
                    screenshot_path = os.path.join(screenshots_dir, f"tweet_video_{timestamp}_{i}.png")
                    
                    try:
                        # Take screenshot using the browser manager
                        browser_manager = BrowserManager(verbose=False)
                        browser_manager.driver = self.driver
                        if browser_manager.take_element_screenshot(video, screenshot_path):
                            media_screenshots.append(screenshot_path)
                    except Exception as e:
                        self.error(f"Error taking screenshot of video: {str(e)}")
                
                # Add screenshot paths to the post data
                post_data['media_screenshots'] = media_screenshots
                if media_screenshots:
                    self.info(f"Captured {len(media_screenshots)} media screenshots")
        
        # Fetch user's profile URL from tweet URL by removing '/status/...' part
        if 'url' in post_data and post_data['url']:
            profile_url = post_data['url'].split('/status/')[0]
            post_data['profile_url'] = profile_url
            
            # Fetch recent tweets and user bio from this user's profile
            self.info("Getting user profile information")
            recent_tweets, user_bio = self.get_user_recent_tweets(profile_url)
            post_data['recent_tweets'] = recent_tweets
            post_data['user_bio'] = user_bio
            
            # Fetch conversation replies
            if post_data['url']:
                self.info("Getting conversation context for the tweet")
                replies = self.get_conversation_replies(post_data['url'])
                post_data['conversation_replies'] = replies
        
        # Remove the original element reference before returning
        if '_element' in post_data:
            del post_data['_element']
    
    def _extract_post_data(self, post_element, index):
        """
        Extract data from a post element.
        
        Args:
            post_element: Selenium WebElement representing a post
            index: Index of the post for display purposes
            
        Returns:
            dict: Dictionary containing post data
        """
        try:
            # Get username
            username = "Unknown"
            username_elements = post_element.find_elements(By.CSS_SELECTOR, '[data-testid="User-Name"]')
            if username_elements:
                username_text = username_elements[0].text
                if username_text:
                    # Username might be in format "Username\n@handle\ntime"
                    username = username_text.split('\n')[0]
            
            # Get post text
            text = ""
            text_elements = post_element.find_elements(By.CSS_SELECTOR, '[data-testid="tweetText"]')
            if text_elements:
                text = text_elements[0].text
            
            # Get post time
            time_text = ""
            time_elements = post_element.find_elements(By.CSS_SELECTOR, 'time')
            if time_elements:
                # Get the datetime attribute for the full timestamp
                datetime_attr = time_elements[0].get_attribute('datetime')
                
                # Get the display time (e.g., "45m", "2h")
                display_time = time_elements[0].text
                
                # Combine both pieces of information
                if datetime_attr and display_time:
                    time_text = f"{display_time} ({datetime_attr})"
                elif display_time:
                    time_text = display_time
                elif datetime_attr:
                    time_text = datetime_attr
            
            # Check for images, GIFs, or videos in the tweet - just detect presence, don't store elements
            has_media = False
            media_info = []
            
            # Look for images with the img tag
            img_elements = post_element.find_elements(By.CSS_SELECTOR, 'img.css-9pa8cd')
            if img_elements:
                for img in img_elements:
                    # Skip profile pictures and other non-content images
                    src = img.get_attribute('src')
                    alt = img.get_attribute('alt')
                    if src and ('twimg.com/media' in src or 'format=jpg' in src or 'format=png' in src):
                        if alt != "Profile picture":
                            # Store media info instead of the WebElement
                            media_info.append({
                                'type': 'image',
                                'src': src,
                                'alt': alt
                            })
                            has_media = True
            
            # Look for video elements
            video_elements = post_element.find_elements(By.CSS_SELECTOR, 'video')
            if video_elements:
                for video in video_elements:
                    # Store media info instead of the WebElement
                    poster = video.get_attribute('poster')
                    media_info.append({
                        'type': 'video',
                        'poster': poster
                    })
                    has_media = True
            
            # Get post stats (replies, retweets, likes, views)
            stats = {'replies': 0, 'retweets': 0, 'likes': 0, 'views': 0}
            
            # Get all stat elements using the CSS selectors provided by the user
            try:
                # Find all spans with class "css-1jxf684 r-bcqeeo r-1ttztb7 r-qvutc0.r-poiln3"
                stat_spans = post_element.find_elements(By.CSS_SELECTOR, 'span.css-1jxf684.r-bcqeeo.r-1ttztb7.r-qvutc0.r-poiln3')
                
                # Get reply count - usually the first stat
                if len(stat_spans) > 0:
                    stats['replies'] = self._parse_count(stat_spans[0].text)
                
                # Get retweet count - usually the second stat
                if len(stat_spans) > 1:
                    stats['retweets'] = self._parse_count(stat_spans[1].text)
                
                # Get like count - usually the third stat
                if len(stat_spans) > 2:
                    stats['likes'] = self._parse_count(stat_spans[2].text)
                
                # Get view count - usually the fourth stat
                if len(stat_spans) > 3:
                    stats['views'] = self._parse_count(stat_spans[3].text)
                
                # If we couldn't find stats using spans, try the transition containers
                if sum(stats.values()) == 0:
                    transition_containers = post_element.find_elements(By.CSS_SELECTOR, '[data-testid="app-text-transition-container"]')
                    if len(transition_containers) > 0:
                        stats['replies'] = self._parse_count(transition_containers[0].text)
                    if len(transition_containers) > 1:
                        stats['retweets'] = self._parse_count(transition_containers[1].text)
                    if len(transition_containers) > 2:
                        stats['likes'] = self._parse_count(transition_containers[2].text)
                    if len(transition_containers) > 3:
                        stats['views'] = self._parse_count(transition_containers[3].text)
            except Exception:
                pass
            
            # Get post URL
            post_url = ""
            if time_elements:
                parent = time_elements[0].find_element(By.XPATH, './..')
                post_url = parent.get_attribute('href')
            else:
                # Try to find any link that might be the post URL
                link_elements = post_element.find_elements(By.TAG_NAME, 'a')
                for link in link_elements:
                    href = link.get_attribute('href')
                    if href and '/status/' in href:
                        post_url = href
                        break
            
            post_data = {
                'username': username,
                'text': text,
                'time': time_text,
                'stats': stats,
                'url': post_url,
                'scraped_at': datetime.now().isoformat(),
                'has_media': has_media,
                'media_info': media_info  # Store media info instead of WebElements
            }
            
            # Store the original element for later reference if needed
            post_data['_element'] = post_element
            
            return post_data
        except Exception as e:
            # print(f"Error extracting post data: {str(e)}")
            return None
    
    def _print_post_data(self, post, index):
        """
        Print post data in a clear format.
        
        Args:
            post (dict): Post data dictionary
            index (int): Post index
        """
        print("\n" + "=" * 50)
        print(f"POST #{index}")
        print("=" * 50)
        print(f"Username: {post['username']}")
        print(f"Time: {post['time']}")
        print(f"Content: {post['text']}")
        print(f"Stats:")
        print(f"  - Replies: {post['stats']['replies']}")
        print(f"  - Retweets: {post['stats']['retweets']}")
        print(f"  - Likes: {post['stats']['likes']}")
        print(f"  - Views: {post['stats']['views']}")
        print(f"URL: {post['url']}")
        print("=" * 50)
    
    def print_all_posts(self):
        """
        Print all scraped posts in a clear format.
        """
        if not self.scraped_posts:
            print("No posts have been scraped yet.")
            return
            
        print("\n" + "=" * 50)
        print(f"SCRAPED POSTS SUMMARY ({len(self.scraped_posts)} posts)")
        print("=" * 50)
        
        for i, post in enumerate(self.scraped_posts):
            self._print_post_data(post, i+1)
    
    def _parse_count(self, count_text):
        """
        Parse count text to integer.
        
        Args:
            count_text (str): Count text (e.g., "1.2K", "5")
            
        Returns:
            int: Parsed count
        """
        if not count_text:
            return 0
        
        try:
            count_text = count_text.strip()
            if 'K' in count_text:
                return int(float(count_text.replace('K', '')) * 1000)
            elif 'M' in count_text:
                return int(float(count_text.replace('M', '')) * 1000000)
            else:
                return int(count_text)
        except ValueError:
            return 0
    
    def set_log_callback(self, callback):
        """
        Set a callback function to receive log messages.
        
        Args:
            callback: Function that takes a string message parameter
        """
        self.log_callback = callback
        
    def _save_scraped_data(self, posts):
        """
        Save scraped data to a JSON file.
        
        Args:
            posts (list): List of post dictionaries
        """
        if not posts:
            self.info("No posts to save")
            return
        
        # Create a copy of the posts data without WebElement objects
        serializable_posts = []
        for post in posts:
            # Create a copy of the post without the _element field
            serializable_post = {k: v for k, v in post.items() if k != '_element'}
            serializable_posts.append(serializable_post)
        
        timestamp = datetime.now().strftime("%Y%m%d_%H%M%S")
        filename = os.path.join(DATA_DIR, f"twitter_posts_{timestamp}.json")
        
        with open(filename, 'w', encoding='utf-8') as f:
            json.dump(serializable_posts, f, ensure_ascii=False, indent=2)
        
        self.debug(f"Saved {len(serializable_posts)} posts to {filename}") 