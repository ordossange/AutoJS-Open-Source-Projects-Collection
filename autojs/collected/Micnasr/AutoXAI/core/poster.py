"""
Poster module for posting replies to X (Twitter).
"""

import time
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.common.exceptions import TimeoutException, NoSuchElementException, ElementClickInterceptedException
from selenium.webdriver.common.keys import Keys
from selenium.webdriver.common.action_chains import ActionChains

class TwitterPoster:
    """
    Class to post replies to X (Twitter).
    """
    
    def __init__(self, driver, verbose=False, log_callback=None):
        """
        Initialize the Twitter poster.
        
        Args:
            driver: Selenium webdriver instance
            verbose (bool): Whether to output detailed logs
            log_callback (function): Optional callback function to send logs to UI
        """
        self.driver = driver
        self.verbose = verbose
        self.log_callback = log_callback
    
    def log(self, message, level="INFO"):
        """
        Log a message with the specified level.
        
        Args:
            message (str): Message to log
            level (str): Log level (INFO, DEBUG, WARNING, ERROR)
        """
        # Always print INFO, WARNING, and ERROR logs
        if level == "DEBUG" and not self.verbose:
            return
            
        prefix = f"[{level}]"
        formatted_message = f"{prefix} {message}"
        
        # Print to console
        print(formatted_message)
        
        # Send to UI if callback exists
        if self.log_callback:
            self.log_callback(formatted_message)
    
    def debug(self, message):
        """Log a debug message (only shown if verbose is enabled)."""
        self.log(message, level="DEBUG")
    
    def info(self, message):
        """Log an info message (always shown)."""
        self.log(message, level="INFO")
    
    def warning(self, message):
        """Log a warning message (always shown)."""
        self.log(message, level="WARNING")
    
    def error(self, message):
        """Log an error message (always shown)."""
        self.log(message, level="ERROR")
    
    def navigate_to_post(self, post_url):
        """
        Navigate to a specific post.
        
        Args:
            post_url (str): URL of the post to navigate to
            
        Returns:
            bool: True if navigation was successful, False otherwise
        """
        if not post_url:
            self.error("No post URL provided")
            return False
        
        try:
            self.info(f"Navigating to post: {post_url}")
            self.driver.get(post_url)
            time.sleep(3)  # Wait for the page to load
            return True
        except Exception as e:
            self.error(f"Error navigating to post: {str(e)}")
            return False
    
    def post_reply(self, post, response):
        """
        Post a reply to a post.
        
        Args:
            post (dict): Post dictionary containing post data
            response (str): Response to post
            
        Returns:
            bool: True if posting was successful, False otherwise
        """
        max_retries = 5
        attempts = 0
        
        while attempts < max_retries:
            attempts += 1
            try:
                # Navigate to the post
                if not self.navigate_to_post(post.get('url')):
                    self.error("Failed to navigate to post URL")
                    return False
                
                self.info(f"Attempt {attempts}/{max_retries}: Looking for reply button...")
                
                # Try different selectors for the reply button
                reply_button = None
                selectors = [
                    '[data-testid="reply"]',
                    'svg[viewBox="0 0 24 24"][aria-hidden="true"]',
                    'div[role="button"][data-testid="reply"]',
                    'div[aria-label="Reply"]'
                ]
                
                for selector in selectors:
                    try:
                        reply_button = WebDriverWait(self.driver, 5).until(
                            EC.element_to_be_clickable((By.CSS_SELECTOR, selector))
                        )
                        self.info(f"Found reply button using selector: {selector}")
                        break
                    except (TimeoutException, NoSuchElementException):
                        continue
                
                if not reply_button:
                    # Try to find by SVG path
                    try:
                        svg_elements = self.driver.find_elements(By.CSS_SELECTOR, 'svg')
                        for svg in svg_elements:
                            # Check if this is the reply SVG by looking at its path
                            path_elements = svg.find_elements(By.TAG_NAME, 'path')
                            for path in path_elements:
                                d_attr = path.get_attribute('d')
                                if d_attr and "M1.751 10c0-4.42 3.584-8 8.005-8h4.366c4.49" in d_attr:
                                    # Found the reply SVG, now get its clickable parent
                                    reply_button = svg.find_element(By.XPATH, './ancestor::div[@role="button"]')
                                    self.info("Found reply button by SVG path")
                                    break
                            if reply_button:
                                break
                    except Exception as e:
                        self.error(f"Error finding reply button by SVG: {str(e)}")
                
                if not reply_button:
                    self.error(f"Could not find reply button. Attempt {attempts}/{max_retries}")
                    if attempts < max_retries:
                        self.info("Reloading page and trying again...")
                        continue
                    else:
                        self.error("Max retries reached. Failed to find reply button.")
                        return False
                
                # Click the reply button
                try:
                    reply_button.click()
                    self.info("Clicked reply button")
                except ElementClickInterceptedException:
                    # Try using JavaScript to click if normal click fails
                    self.driver.execute_script("arguments[0].click();", reply_button)
                    self.info("Clicked reply button using JavaScript")
                
                # Wait for the reply box to appear
                self.info("Waiting for reply text area...")
                reply_box = None
                text_area_selectors = [
                    '[data-testid="tweetTextarea_0"]',
                    'div[role="textbox"][contenteditable="true"]',
                    'div[data-testid="tweetTextarea_0"]'
                ]
                
                for selector in text_area_selectors:
                    try:
                        reply_box = WebDriverWait(self.driver, 5).until(
                            EC.presence_of_element_located((By.CSS_SELECTOR, selector))
                        )
                        self.info(f"Found reply text area using selector: {selector}")
                        break
                    except (TimeoutException, NoSuchElementException):
                        continue
                
                if not reply_box:
                    self.error(f"Could not find reply text area. Attempt {attempts}/{max_retries}")
                    if attempts < max_retries:
                        self.info("Reloading page and trying again...")
                        continue
                    else:
                        self.error("Max retries reached. Failed to find reply text area.")
                        return False
                
                # Type the response
                self.info("Typing response...")
                
                # Clear any existing text first
                reply_box.clear()
                
                # Try different methods to input text
                input_success = False
                try:
                    # Method 1: Direct send_keys
                    reply_box.send_keys(response)
                    self.info("Entered text using send_keys")
                    input_success = True
                except Exception as e:
                    self.error(f"Error using send_keys: {str(e)}")
                    try:
                        # Method 2: JavaScript
                        self.driver.execute_script("arguments[0].textContent = arguments[1];", reply_box, response)
                        self.info("Entered text using JavaScript")
                        input_success = True
                    except Exception as e:
                        self.error(f"Error using JavaScript: {str(e)}")
                        try:
                            # Method 3: Action chains
                            actions = ActionChains(self.driver)
                            actions.move_to_element(reply_box).click().send_keys(response).perform()
                            self.info("Entered text using Action chains")
                            input_success = True
                        except Exception as e:
                            self.error(f"Error using Action chains: {str(e)}")
                            input_success = False
                
                if not input_success:
                    self.error(f"Failed to enter text. Attempt {attempts}/{max_retries}")
                    if attempts < max_retries:
                        self.info("Reloading page and trying again...")
                        continue
                    else:
                        self.error("Max retries reached. Failed to enter text.")
                        return False
                
                # Wait a moment for the text to be fully entered
                time.sleep(1)
                
                # Verify text was entered
                try:
                    # Check if text area has content
                    text_content = reply_box.text or reply_box.get_attribute('textContent') or ''
                    if not text_content.strip():
                        self.error(f"Text area appears to be empty. Attempt {attempts}/{max_retries}")
                        if attempts < max_retries:
                            self.info("Reloading page and trying again...")
                            continue
                        else:
                            self.error("Max retries reached. Text did not enter properly.")
                            return False
                except Exception as e:
                    self.error(f"Error verifying text entry: {str(e)}")
                
                # Find and click the reply button
                self.info("Looking for Reply button...")
                post_button = None
                button_selectors = [
                    '[data-testid="tweetButton"]',
                    'button[role="button"][data-testid="tweetButton"]',
                    'div[role="button"][data-testid="tweetButton"]',
                    'button[type="button"][data-testid="tweetButton"]'
                ]
                
                for selector in button_selectors:
                    try:
                        post_button = WebDriverWait(self.driver, 5).until(
                            EC.element_to_be_clickable((By.CSS_SELECTOR, selector))
                        )
                        self.info(f"Found Reply button using selector: {selector}")
                        break
                    except (TimeoutException, NoSuchElementException):
                        continue
                
                if not post_button:
                    # Try to find by text content
                    try:
                        buttons = self.driver.find_elements(By.TAG_NAME, 'button')
                        for button in buttons:
                            if button.text.lower() == 'reply':
                                post_button = button
                                self.info("Found Reply button by text content")
                                break
                    except Exception as e:
                        self.error(f"Error finding Reply button by text: {str(e)}")
                
                if not post_button:
                    self.error(f"Could not find Reply button. Attempt {attempts}/{max_retries}")
                    if attempts < max_retries:
                        self.info("Reloading page and trying again...")
                        continue
                    else:
                        self.error("Max retries reached. Failed to find Reply button.")
                        return False
                
                # Click the Reply button
                try:
                    post_button.click()
                    self.info("Clicked Reply button")
                except ElementClickInterceptedException:
                    # Try using JavaScript to click if normal click fails
                    self.driver.execute_script("arguments[0].click();", post_button)
                    self.info("Clicked Reply button using JavaScript")
                
                # Wait for the post to be submitted
                self.info("Waiting for reply to be posted...")
                time.sleep(5)
                
                return True
                
            except Exception as e:
                self.error(f"Error posting reply: {str(e)}. Attempt {attempts}/{max_retries}")
                if attempts < max_retries:
                    self.info("Reloading page and trying again...")
                    continue
                else:
                    self.error("Max retries reached. Failed to post reply.")
                    return False 