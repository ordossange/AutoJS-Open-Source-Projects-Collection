"""
Worker thread for running the X bot in the background.
"""

import os
import shutil
import time
import random
from datetime import datetime
from PyQt5.QtCore import QThread, pyqtSignal

from core import BrowserManager, TwitterScraper, TwitterPoster, AIManager
import config

class TwitterBotWorker(QThread):
    """Worker thread for running the X bot."""
    
    status_update = pyqtSignal(str)
    tweet_added = pyqtSignal(dict)
    log_message = pyqtSignal(str)
    cycle_complete = pyqtSignal(bool)
    error_occurred = pyqtSignal(str)
    
    def __init__(self, testing_mode=False, max_cycles=0, verbose_mode=False):
        super().__init__()
        self.testing_mode = testing_mode
        self.max_cycles = max_cycles
        self.verbose_mode = verbose_mode
        self.running = False
        self.cycle_count = 0
        self.start_time = None
        
        # Bot components
        self.browser_manager = None
        self.scraper = None
        self.poster = None
        self.ai_manager = None
    
    def setup_bot(self):
        """Initialize bot components."""
        try:
            self.log_message.emit("Setting up browser...")
            
            # Check if we need to clear the data directory
            if config.CLEAR_DATA_DIR_ON_START and os.path.exists(config.DATA_DIR):
                self.log_message.emit(f"🗑️ Clearing data directory: {os.path.abspath(config.DATA_DIR)}")
                try:
                    # Remove the entire directory and its contents
                    shutil.rmtree(config.DATA_DIR)
                    self.log_message.emit("✅ Data directory cleared successfully")
                    
                    # Recreate the empty directory
                    os.makedirs(config.DATA_DIR, exist_ok=True)
                    self.log_message.emit("📁 Empty data directory created")
                except Exception as e:
                    self.error_occurred.emit(f"Error clearing data directory: {str(e)}")
            
            # Log verbose mode status
            if self.verbose_mode:
                self.log_message.emit("🔍 Verbose logging is enabled - [DEBUG] messages will be shown")
            else:
                self.log_message.emit("🔍 Verbose logging is disabled - only INFO, WARNING, and ERROR messages will be shown")
            
            # Initialize browser manager with log callback
            self.browser_manager = BrowserManager(
                verbose=self.verbose_mode,
                log_callback=self.log_message.emit
            )
            
            # Setup browser
            driver = self.browser_manager.setup_browser()
            
            # Initialize other components
            self.scraper = TwitterScraper(
                driver, 
                verbose=self.verbose_mode,
                log_callback=self.log_message.emit
            )
            self.poster = TwitterPoster(
                driver,
                verbose=self.verbose_mode,
                log_callback=self.log_message.emit
            )
            self.ai_manager = AIManager()
            
            return True
        except Exception as e:
            self.error_occurred.emit(f"Error setting up bot: {str(e)}")
            return False
    
    def run_single_cycle(self):
        """Run a single bot cycle."""
        try:
            # Navigate to X
            self.status_update.emit("Navigating to X...")
            self.log_message.emit("📱 Navigating to X homepage")
            self.browser_manager.navigate_to(config.TWITTER_URL)
            
            # Check login status
            self.status_update.emit("Checking login status...")
            self.log_message.emit("🔐 Checking login status")
            if not self.browser_manager.check_login_status():
                self.log_message.emit("❌ You are not logged in to X! Please log in manually.")
                return False
            self.log_message.emit("✅ Successfully logged in to X")
            
            # Find a suitable tweet
            self.status_update.emit("Finding suitable tweets...")
            self.log_message.emit("🔍 Finding suitable tweets to respond to")
            selected_tweet = self.scraper.find_suitable_tweet()
            
            if not selected_tweet:
                self.log_message.emit("❌ Could not find any suitable tweets matching criteria")
                return False
            
            # Log the selected tweet
            self.log_message.emit(f"✅ Found suitable tweet from {selected_tweet['username']}")
            self.log_message.emit(f"💬 Tweet content: {selected_tweet['text'][:50]}...")
            
            # Store the tweet info, but we'll update it later with the reply
            tweet_info = {
                'username': selected_tweet['username'],
                'time': selected_tweet['time'],
                'text': selected_tweet['text'],
                'url': selected_tweet['url']
            }
            
            # Generate response
            self.status_update.emit("Generating response...")
            self.log_message.emit("🤖 Analyzing tweet and generating response")
            
            # Collect context information
            if selected_tweet.get('user_bio'):
                self.log_message.emit("👤 Looking at user profile information")
                
            if selected_tweet.get('recent_tweets'):
                self.log_message.emit(f"📜 Analyzing {len(selected_tweet.get('recent_tweets', []))} recent tweets from user")
                
            if selected_tweet.get('conversation_replies'):
                self.log_message.emit(f"💬 Reading {len(selected_tweet.get('conversation_replies', []))} replies to the conversation")
            
            if selected_tweet.get('media_screenshots'):
                self.log_message.emit(f"🖼️ Processing {len(selected_tweet.get('media_screenshots', []))} media attachments")
            
            user_bio = selected_tweet.get('user_bio', '')
            recent_tweets = selected_tweet.get('recent_tweets', [])
            conversation_replies = selected_tweet.get('conversation_replies', [])
            media_screenshots = selected_tweet.get('media_screenshots', [])
            
            response = self.ai_manager.generate_response_with_gemini(
                selected_tweet['text'],
                recent_tweets=recent_tweets,
                user_bio=user_bio,
                media_screenshots=media_screenshots,
                conversation_replies=conversation_replies
            )
            
            if not response:
                self.log_message.emit("❌ Could not generate a response")
                return False
                
            self.log_message.emit("✅ Successfully generated response")
            # Always display the generated response in the log
            self.log_message.emit(f"📝 Generated response: {response.strip()}")
            
            # Add the generated reply to tweet_info before sending to the UI
            tweet_info['reply'] = response.strip()
            
            # Now emit the tweet_info with the reply included
            self.tweet_added.emit(tweet_info)
            
            # Post reply if not in testing mode
            if not self.testing_mode:
                self.status_update.emit("Posting reply...")
                self.log_message.emit("📤 Posting reply to tweet")
                if self.poster.post_reply(selected_tweet, response.strip()):
                    self.log_message.emit("✅ Reply posted successfully!")
                    return True
                else:
                    self.log_message.emit("❌ Failed to post reply")
                    return False
            else:
                self.log_message.emit("🧪 Testing mode: Response not posted")
                return True
                
        except Exception as e:
            self.error_occurred.emit(f"Error in cycle: {str(e)}")
            return False
    
    def run(self):
        """Main thread execution."""
        self.running = True
        self.start_time = datetime.now()
        
        if not self.setup_bot():
            self.running = False
            return
        
        self.status_update.emit("Bot started")
        
        while self.running:
            self.cycle_count += 1
            
            # Add separator line before starting new cycle
            self.log_message.emit(f"━━━━━━━━━━━━━━━━━━ STARTING CYCLE {self.cycle_count} ━━━━━━━━━━━━━━━━━━")
            
            self.status_update.emit(f"Running cycle {self.cycle_count}")
            self.log_message.emit(f"⏱️ Starting cycle {self.cycle_count}")
            
            # Properly run a complete cycle
            success = self.run_single_cycle()
            self.cycle_complete.emit(success)
            
            if success:
                self.log_message.emit(f"✅ Cycle {self.cycle_count} completed successfully")
            else:
                self.log_message.emit(f"❌ Cycle {self.cycle_count} completed with errors")
                
            # Add separator after completing a cycle
            self.log_message.emit(f"━━━━━━━━━━━━━━━━━━ CYCLE {self.cycle_count} COMPLETED ━━━━━━━━━━━━━━━━━━")
            
            # Check if we've reached max cycles
            if self.max_cycles > 0 and self.cycle_count >= self.max_cycles:
                self.log_message.emit(f"🏁 Completed {self.max_cycles} cycles. Stopping.")
                self.stop()
                # This is crucial - emit a status update that we're stopped
                self.status_update.emit("Bot stopped")
                break
            
            # If we're still running, calculate delay for next cycle
            if self.running:
                # Calculate and apply delay
                delay_seconds = self.calculate_delay()
                delay_minutes = int(delay_seconds // 60)
                
                # Convert to minutes for display
                minutes_str = "minute" if delay_minutes == 1 else "minutes"
                
                # Log waiting message only once
                self.log_message.emit(f"⏳ Waiting {delay_minutes} {minutes_str} until next cycle")
                
                # Update status with waiting info
                self.status_update.emit(f"Waiting {delay_minutes} {minutes_str}")
                
                # Wait in smaller increments to allow for keyboard interrupt
                wait_increment = 1  # Check every second
                waited_time = 0
                
                while self.running and waited_time < delay_seconds:
                    # Sleep for a small increment
                    time.sleep(wait_increment)
                    waited_time += wait_increment
                    
                    # Update the status with remaining time (only if > 0 minutes)
                    current_remaining = int((delay_seconds - waited_time) // 60)
                    if current_remaining > 0:
                        mins_str = "minute" if current_remaining == 1 else "minutes"
                        self.status_update.emit(f"Waiting {current_remaining} {mins_str}")
                        
            # After the wait loop completes, set status to preparing
            if self.running: # Check if we were stopped during the wait
                self.status_update.emit("Preparing for next cycle...")
                # Short pause to ensure status update is visible before logs continue
                time.sleep(0.1)
        
        # If we get here, we're no longer running (stopped)
        try:
            # Clean up resources
            if self.browser_manager:
                self.log_message.emit("Closing browser...")
                self.browser_manager.close_browser()
        except Exception as e:
            self.error_occurred.emit(f"Error closing browser: {str(e)}")
        
        self.status_update.emit("Bot stopped")
        self.log_message.emit("🛑 Bot stopped")
    
    def stop(self):
        """Stop the thread."""
        self.running = False
    
    def calculate_delay(self):
        """Calculate delay between auto posts based on config."""
        base_seconds = config.POST_FREQUENCY_MINUTES * 60
        variation_seconds = base_seconds * (config.POST_FREQUENCY_VARIATION_PERCENT / 100)
        
        # Calculate min and max delay
        min_seconds = max(60, base_seconds - variation_seconds)
        max_seconds = base_seconds + variation_seconds
        
        # Generate random delay within range
        import random
        delay_seconds = random.uniform(min_seconds, max_seconds)
        return delay_seconds 