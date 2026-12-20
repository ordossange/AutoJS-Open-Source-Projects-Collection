"""
Main entry point for the X (Twitter) automation tool.
"""

import traceback
import os
import shutil
import time
import random
import sys
import argparse
from datetime import datetime
from core import BrowserManager, TwitterScraper, TwitterPoster, AIManager
from config import (
    TWITTER_URL, 
    DATA_DIR, 
    CLEAR_DATA_DIR_ON_START,
    POST_FREQUENCY_MINUTES,
    POST_FREQUENCY_VARIATION_PERCENT,
    USE_UNDETECTED_CHROMEDRIVER
)

def parse_arguments():
    """Parse command line arguments."""
    parser = argparse.ArgumentParser(description='X (Twitter) Automation Tool')
    parser.add_argument('--testing', action='store_true', help='Run in testing mode (generate responses without posting)')
    parser.add_argument('--cycles', type=int, default=0, help='Number of cycles to run (0 = infinite)')
    parser.add_argument('--verbose', action='store_true', help='Enable verbose logging (show debug messages)')
    return parser.parse_args()

def calculate_delay_seconds():
    """
    Calculate a random delay based on the configured post frequency and variation.
    
    Returns:
        tuple: (delay_seconds, min_minutes, max_minutes)
    """
    # Convert base frequency to seconds
    base_seconds = POST_FREQUENCY_MINUTES * 60
    
    # Calculate variation in seconds
    variation_seconds = base_seconds * (POST_FREQUENCY_VARIATION_PERCENT / 100)
    
    # Calculate min and max delay
    min_seconds = base_seconds - variation_seconds
    max_seconds = base_seconds + variation_seconds
    
    # Ensure we don't go below 1 minute
    min_seconds = max(60, min_seconds)
    
    # Generate random delay within range
    delay_seconds = random.uniform(min_seconds, max_seconds)
    
    # Return the delay in seconds and the min/max in minutes for display
    return (delay_seconds, min_seconds/60, max_seconds/60)

def log_message(message, timestamp=True):
    """Print a formatted log message with timestamp."""
    if timestamp:
        current_time = datetime.now().strftime("%H:%M:%S")
        print(f"[{current_time}] {message}")
    else:
        print(message)

def run_single_cycle(browser_manager, scraper, poster, ai_manager, testing_mode=False):
    """
    Run a single cycle of finding a tweet and posting a reply.
    
    Args:
        browser_manager: BrowserManager instance
        scraper: TwitterScraper instance
        poster: TwitterPoster instance
        ai_manager: AIManager instance
        testing_mode: Whether running in testing mode (don't post)
        
    Returns:
        bool: True if successful, False otherwise
    """
    try:
        # Navigate to Twitter
        log_message("📱 Navigating to Twitter homepage")
        browser_manager.navigate_to(TWITTER_URL)
        
        # Check login status
        log_message("🔐 Checking login status")
        if not browser_manager.check_login_status():
            log_message("❌ You are not logged in to Twitter! Please log in manually.")
            return False
        log_message("✅ Successfully logged in to Twitter")
        
        # Find a suitable tweet to reply to
        log_message("🔍 Finding suitable tweets to respond to")
        selected_tweet = scraper.find_suitable_tweet()
        
        # If a suitable tweet is found, generate a response using the Gemini API
        if selected_tweet:
            log_message("✅ Found suitable tweet to respond to:")
            log_message(f"👤 Username: {selected_tweet['username']}")
            log_message(f"🕒 Time: {selected_tweet['time']}")
            log_message(f"💬 Content: {selected_tweet['text'][:100]}{'...' if len(selected_tweet['text']) > 100 else ''}")
            log_message(f"🔄 Replies: {selected_tweet['stats']['replies']}")
            log_message(f"🔗 URL: {selected_tweet['url']}")
            
            # Check for context information
            user_bio = selected_tweet.get('user_bio', '')
            if user_bio:
                log_message("👤 Looking at user profile information")
                
            # Check if we have recent tweets
            recent_tweets = selected_tweet.get('recent_tweets', [])
            if recent_tweets:
                log_message(f"📜 Analyzing {len(recent_tweets)} recent tweets from user")
            
            # Check if we have conversation replies
            conversation_replies = selected_tweet.get('conversation_replies', [])
            if conversation_replies:
                log_message(f"💬 Reading {len(conversation_replies)} replies to the conversation")
                
                # Check if we've already replied to this tweet
                our_username = browser_manager.account_name
                if our_username:
                    for reply in conversation_replies:
                        if reply.get('username') == our_username:
                            log_message(f"⚠️ Found our own reply from @{our_username} - we have already replied to this tweet")
                            log_message("⏭️ Skipping this tweet and finding another one...")
                            return False
            
            # Check if we have media screenshots
            media_screenshots = selected_tweet.get('media_screenshots', [])
            if media_screenshots:
                log_message(f"🖼️ Processing {len(media_screenshots)} media attachments")
            
            # Generate response
            log_message("🤖 Analyzing tweet and generating response")
            response = ai_manager.generate_response_with_gemini(
                selected_tweet['text'],
                recent_tweets=recent_tweets,
                user_bio=user_bio,
                media_screenshots=media_screenshots,
                conversation_replies=conversation_replies
            )
            
            if not response:
                log_message("❌ Could not generate a response")
                return False
                
            log_message("✅ Successfully generated response")
            log_message("📝 Generated response: " + response.strip())
            
            # Post reply if not in testing mode
            if not testing_mode:
                log_message("📤 Posting reply to tweet")
                if poster.post_reply(selected_tweet, response.strip()):
                    log_message("✅ Reply posted successfully!")
                    return True
                else:
                    log_message("❌ Failed to post reply")
                    return False
            else:
                log_message("🧪 Testing mode: Response not posted")
                return True
        else:
            log_message("❌ Could not find any suitable tweets matching criteria")
            log_message("Try adjusting the criteria in config.py")
            return False
    
    except Exception as e:
        log_message(f"❌ Error in cycle: {str(e)}")
        traceback.print_exc()
        return False

def main():
    """Main function to run the X automation tool."""
    # Parse command line arguments
    args = parse_arguments()
    testing_mode = args.testing
    max_cycles = args.cycles
    verbose_mode = args.verbose
    
    log_message("=" * 50, timestamp=False)
    log_message(f"🚀 Starting X (Twitter) Automation Tool", timestamp=False)
    mode_text = "🧪 TESTING MODE (responses will not be posted)" if testing_mode else "🔄 NORMAL MODE (responses will be posted)"
    cycles_text = "∞ Infinite cycles" if max_cycles == 0 else f"📊 {max_cycles} cycle(s)"
    log_message(f"{mode_text} | {cycles_text}", timestamp=False)
    
    # Display if stealth mode is enabled from config
    if USE_UNDETECTED_CHROMEDRIVER:
        log_message("🕵️ Stealth Mode: ENABLED (using undetected ChromeDriver to bypass detection)", timestamp=False)
    
    # Display verbose logging status
    if verbose_mode:
        log_message("🔍 Verbose logging: ENABLED (showing detailed [DEBUG] messages)", timestamp=False)
        
    log_message("=" * 50, timestamp=False)
    
    # Clear data directory if configured to do so
    if CLEAR_DATA_DIR_ON_START and os.path.exists(DATA_DIR):
        log_message(f"🗑️ Clearing data directory: {os.path.abspath(DATA_DIR)}")
        try:
            # Remove the entire directory and its contents
            shutil.rmtree(DATA_DIR)
            log_message("✅ Data directory cleared successfully")
            
            # Recreate the empty directory
            os.makedirs(DATA_DIR, exist_ok=True)
            log_message("📁 Empty data directory created")
        except Exception as e:
            log_message(f"❌ Error clearing data directory: {str(e)}")
    
    # Initialize the browser manager
    log_message("Setting up browser...")
    browser_manager = BrowserManager(verbose=verbose_mode)
    
    try:
        # Set up the browser
        driver = browser_manager.setup_browser()
        
        # Initialize the Twitter scraper, poster, and AI manager
        scraper = TwitterScraper(driver, verbose=verbose_mode)
        poster = TwitterPoster(driver, verbose=verbose_mode)
        ai_manager = AIManager()
        
        log_message("✅ Bot components initialized successfully")
        
        # Run in a loop with configured cycles
        cycle_count = 0
        
        # Calculate and display the delay range for user information
        _, min_minutes, max_minutes = calculate_delay_seconds()
        log_message(f"ℹ️ Post frequency: {POST_FREQUENCY_MINUTES} minutes ±{POST_FREQUENCY_VARIATION_PERCENT}% (approx. {min_minutes:.1f}-{max_minutes:.1f} minutes between posts)")
        
        try:
            while max_cycles == 0 or cycle_count < max_cycles:
                cycle_count += 1
                
                log_message(f"⏱️ Starting cycle {cycle_count}")
                
                # Run a single cycle
                success = run_single_cycle(browser_manager, scraper, poster, ai_manager, testing_mode=testing_mode)
                
                if success:
                    log_message(f"✅ Cycle {cycle_count} completed successfully")
                else:
                    log_message(f"❌ Cycle {cycle_count} completed with errors")
                
                # Check if we've reached max cycles
                if max_cycles > 0 and cycle_count >= max_cycles:
                    log_message(f"🏁 Completed {max_cycles} cycles. Stopping.")
                    break
                
                # Calculate delay before next cycle
                delay_seconds, _, _ = calculate_delay_seconds()
                delay_minutes = int(delay_seconds // 60)
                
                log_message(f"⏳ Waiting {delay_minutes} minute(s) until next cycle")
                
                # Wait in smaller increments to allow for keyboard interrupt
                wait_increment = 1  # Check every second
                waited_time = 0
                minutes_remaining = int(delay_seconds // 60)
                last_minute_reported = minutes_remaining
                
                while waited_time < delay_seconds:
                    time.sleep(wait_increment)
                    waited_time += wait_increment
                    
                    # Calculate remaining minutes
                    current_remaining = int((delay_seconds - waited_time) // 60)
                    
                    # Only update when the minute changes
                    if current_remaining < last_minute_reported:
                        last_minute_reported = current_remaining
                        
                        if current_remaining > 0:
                            minutes_str = "minute" if current_remaining == 1 else "minutes"
                            log_message(f"⏳ {current_remaining} {minutes_str} remaining")
        
        except KeyboardInterrupt:
            log_message("\n⏹️ Operation interrupted by user. Stopping...")
        
        log_message("🛑 Bot stopped")
        
    except KeyboardInterrupt:
        log_message("\n⏹️ Operation interrupted by user.")
    except Exception as e:
        log_message(f"❌ An error occurred: {str(e)}")
        log_message("\nDetailed error information:", timestamp=False)
        traceback.print_exc()
    finally:
        # Clean up resources
        log_message("🔄 Closing browser...")
        browser_manager.close_browser()
        log_message("\n" + "=" * 50, timestamp=False)
        log_message("X Automation Tool finished.", timestamp=False)
        log_message("=" * 50, timestamp=False)

if __name__ == "__main__":
    main() 