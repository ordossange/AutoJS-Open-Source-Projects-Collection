"""
Browser manager module for handling Selenium browser setup and management.
"""

import os
import time
import subprocess
import sys
from selenium import webdriver
from selenium.webdriver.chrome.options import Options
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.common.exceptions import TimeoutException, NoSuchElementException, WebDriverException
from config import HEADLESS, IMPLICIT_WAIT, USE_UNDETECTED_CHROMEDRIVER

# Import undetected-chromedriver directly
import undetected_chromedriver as uc

class BrowserManager:
    """
    Class to manage browser instances for web automation.
    """
    
    def __init__(self, verbose=False, log_callback=None):
        """
        Initialize the browser manager.
        
        Args:
            verbose (bool): Whether to print detailed debug logs
            log_callback (function): Optional callback function to send logs to UI
        """
        self.driver = None
        self.account_name = None  # Store the detected Twitter account name
        self.verbose = verbose    # Control logging verbosity
        self.log_callback = log_callback  # Function to send logs to UI
    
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
    
    def is_driver_alive(self):
        """
        Check if the WebDriver is still connected and responsive.
        
        Returns:
            bool: True if the driver is responsive, False otherwise
        """
        if not self.driver:
            return False
            
        try:
            # Try to get the current URL as a simple check
            self.driver.current_url
            return True
        except WebDriverException:
            return False
    
    def _kill_chrome_processes(self):
        """Kill any running Chrome processes to avoid conflicts."""
        self.info("Checking for running Chrome instances...")
        
        try:
            # Windows command to find and kill Chrome
            subprocess.run("taskkill /f /im chrome.exe", shell=True, stderr=subprocess.DEVNULL, stdout=subprocess.DEVNULL)
            self.info("Any running Chrome instances have been closed")
        except Exception as e:
            self.error(f"Error while trying to kill Chrome processes: {str(e)}")
    
    def setup_browser(self):
        """
        Set up and configure the Chrome browser.
        
        Returns:
            webdriver: Configured Selenium webdriver instance
        """
        self.info("Setting up Chrome browser...")
        
        # First, kill any running Chrome processes
        self._kill_chrome_processes()
        
        # Check if undetected mode is enabled
        if USE_UNDETECTED_CHROMEDRIVER:
            self.info("Using undetected-chromedriver for stealth mode...")
            return self._setup_undetected_browser()
        else:
            return self._setup_standard_browser()
            
    def _setup_undetected_browser(self):
        """Set up browser using undetected-chromedriver, attempting to use the default profile."""
        try:
            # Determine the path to the Chrome user data directory
            user_data_dir = os.path.join(os.path.expanduser("~"), "AppData", "Local", "Google", "Chrome", "User Data")
            self.debug(f"Attempting to use existing Chrome profile for undetected browser at: {user_data_dir}")
            
            # Configure Chrome options for undetected-chromedriver
            options = uc.ChromeOptions()
            
            # Add user profile argument
            options.add_argument(f"--user-data-dir={user_data_dir}")
            
            # Handle headless mode (if enabled)
            if HEADLESS:
                options.add_argument('--headless=new')
            
            # Add standard options
            options.add_argument("--no-sandbox")
            options.add_argument("--disable-dev-shm-usage")
            options.add_argument("--disable-notifications")
            options.add_argument("--disable-popup-blocking")
            
            # Initialize the undetected driver
            driver = uc.Chrome(options=options)
            driver.implicitly_wait(IMPLICIT_WAIT)
            
            self.driver = driver
            self.info("Successfully initialized undetected Chrome browser with user profile")
            return driver
            
        except Exception as e:
            self.error(f"Error initializing undetected Chrome with user profile: {str(e)}")
    
    def _setup_standard_browser(self):
        """Set up browser using standard ChromeDriver."""
        # Configure Chrome options
        chrome_options = Options()
        if HEADLESS:
            chrome_options.add_argument("--headless=new")
        
        # Add additional options for stability
        chrome_options.add_argument("--no-sandbox")
        chrome_options.add_argument("--disable-dev-shm-usage")
        chrome_options.add_argument("--disable-notifications")
        chrome_options.add_argument("--disable-infobars")
        chrome_options.add_argument("--start-maximized")
        chrome_options.add_argument("--disable-gpu")
        chrome_options.add_argument("--disable-extensions")
        chrome_options.add_argument("--disable-popup-blocking")
        chrome_options.add_argument("--log-level=3")  # Most quiet logging level
        
        # Add experimental options to help with automation
        chrome_options.add_experimental_option("excludeSwitches", ["enable-automation", "enable-logging"])
        chrome_options.add_experimental_option("useAutomationExtension", False)
        
        # Try to use the default Chrome profile
        try:
            user_data_dir = os.path.join(os.path.expanduser("~"), "AppData", "Local", "Google", "Chrome", "User Data")
            self.debug(f"Using existing Chrome profile at: {user_data_dir}")
            
            # Add user profile to options
            chrome_options.add_argument(f"--user-data-dir={user_data_dir}")
            
            driver = webdriver.Chrome(options=chrome_options)
            self.driver = driver
            driver.implicitly_wait(IMPLICIT_WAIT)
            self.info("Successfully initialized Chrome browser with user profile")
            return driver
        except Exception as e:
            self.error(f"Error initializing Chrome with user profile: {str(e)}")
            
    def loading_wait(self, selectors, timeout=10, description="element"):
        """
        Wait for an element to appear by checking if it exists, with a timeout.
        
        Args:
            selectors (list): List of CSS or XPath selectors to check
            timeout (int): Maximum time to wait in seconds
            description (str): Description of what we're waiting for (for logging)
            
        Returns:
            bool: True if any element was found, False otherwise
        """
        self.debug(f"Waiting for {description} to load (max {timeout}s)...")
        start_time = time.time()
        
        for selector in selectors:
            try:
                is_xpath = selector.startswith('//') or selector.startswith('(')
                if is_xpath:
                    # If it's an XPath selector
                    WebDriverWait(self.driver, timeout).until(
                        EC.presence_of_element_located((By.XPATH, selector))
                    )
                    self.debug(f"Found element with XPath: {selector}")
                    return True
                else:
                    # If it's a CSS selector
                    WebDriverWait(self.driver, timeout).until(
                        EC.presence_of_element_located((By.CSS_SELECTOR, selector))
                    )
                    self.debug(f"Found element with CSS: {selector}")
                    return True
            except TimeoutException:
                # This selector didn't find anything within the timeout
                continue
            except Exception as e:
                self.debug(f"Error checking selector {selector}: {str(e)}")
                continue
                
        elapsed = time.time() - start_time
        self.warning(f"No matching elements found for {description} after {elapsed:.2f}s")
        return False
    
    def navigate_to(self, url):
        """
        Navigate to the specified URL and wait for page to load.
        
        Args:
            url (str): URL to navigate to
        """
        self.info(f"Navigating to {url}...")
        
        try:
            self.driver.get(url)
            
            # Wait for page to load using document.readyState
            try:
                WebDriverWait(self.driver, 10).until(
                    lambda driver: driver.execute_script('return document.readyState') == 'complete'
                )
                self.debug("Page loaded (document.readyState is complete)")
            except TimeoutException:
                self.warning("Warning: Page load timed out (document.readyState)")
                return
            
            # Check for common elements to confirm page is loaded
            common_selectors = [
                'body', 
                '[data-testid="primaryColumn"]',
                '[role="main"]',
                '[data-testid="cellInnerDiv"]',
                '[data-testid="tweet"]',
                'article',
                '[role="article"]',
                '[data-testid="tweetText"]',
                '//span[contains(text(), "Sign up")]',
                '//span[contains(text(), "Log in")]',
                '//span[contains(text(), "Sign in")]'
            ]
            
            self.loading_wait(common_selectors, timeout=10, description="page elements")
        except WebDriverException as e:
            self.error(f"Error navigating to {url}: {str(e)}")
            if not self.is_driver_alive():
                raise Exception("Browser connection lost")
    
    def check_login_status(self):
        """
        Check if the user is logged in to Twitter.
        
        Returns:
            bool: True if logged in, False otherwise
        """
        try:
            # Look for the Post button as a reliable indicator of being logged in
            post_button_selectors = [
                "//span[contains(text(), 'Post')]",
                "//div[contains(@class, 'css-175oi2r r-xoduu5')]//span[contains(text(), 'Post')]",
                "//div[@data-testid='tweetButtonInline']",
                "//div[@aria-label='Tweet compose']",
                "//a[@aria-label='Tweet']",
                "[data-testid='SideNav_NewTweet_Button']"
            ]
            
            # Wait for any of the post button selectors to appear
            found = self.loading_wait(post_button_selectors, timeout=3, description="Post button")
            
            if found:
                # Try to identify the account name
                username_selectors = [
                    "[data-testid='SideNav_AccountSwitcher_Button']",
                    "//div[contains(@class, 'css-175oi2r r-1awozwy')]//span[contains(@class, 'css-901oao css-16my406 r-poiln3')]",
                    "//a[contains(@href, '/home')]//div[@dir='ltr']//span",
                    "//a[@aria-label='Profile']",
                    "//a[contains(@data-testid, 'AppTabBar_Profile_Link')]",
                    "//a[contains(@href, '/settings/account')]"
                ]
                
                try:
                    for selector in username_selectors:
                        try:
                            is_xpath = selector.startswith('//') or selector.startswith('(')
                            if is_xpath:
                                # XPath selector
                                username_element = self.driver.find_element(By.XPATH, selector)
                            else:
                                # CSS selector
                                username_element = self.driver.find_element(By.CSS_SELECTOR, selector)
                                
                            # Try to extract the username
                            username_text = username_element.text.strip()
                            if username_text and '@' in username_text:
                                self.account_name = username_text
                                break
                        except (NoSuchElementException, Exception):
                            continue
                    
                    # If we found a username, report it
                    if self.account_name:
                        self.info(f"User Account Detected: {self.account_name}")
                    
                except Exception as e:
                    self.error(f"Error detecting username: {str(e)}")
                
                return True
            else:
                return False
                
        except Exception as e:
            self.error(f"Error checking login status: {str(e)}")
            return False
    
    def close_browser(self):
        """Close the browser and clean up resources."""
        if self.driver:
            try:
                self.info("Closing browser...")
                self.driver.quit()
            except Exception as e:
                self.error(f"Error closing browser: {str(e)}")
            finally:
                self.driver = None
                
    def take_element_screenshot(self, element, filename):
        """
        Take a screenshot of a specific element and save it to a file.
        
        Args:
            element: Selenium WebElement to capture
            filename (str): Path to save the screenshot
            
        Returns:
            bool: True if successful, False otherwise
        """
        try:
            self.info(f"Taking screenshot of element and saving to {filename}...")
            
            # Create directory if it doesn't exist
            os.makedirs(os.path.dirname(filename), exist_ok=True)
            
            # Take screenshot of the element
            element.screenshot(filename)
            
            self.info(f"Screenshot saved successfully to {filename}")
            return True
        except Exception as e:
            self.error(f"Error taking element screenshot: {str(e)}")
            return False
    
    def detect_account_name(self):
        """
        Detect and store the user's account name from the bottom left account menu.
        
        Returns:
            str: The detected account name or None if not found
        """
        try:
            # Find the account handle in the bottom left menu
            account_elements = self.driver.find_elements(By.CSS_SELECTOR, 'span[class*="css-1jxf684"][class*="r-bcqeeo"]')
            
            for element in account_elements:
                text = element.text
                if text and text.startswith('@'):
                    # Extract just the handle without the @ symbol
                    username = text[1:]  # Remove the @ symbol
                    self.account_name = username
                    self.info(f"User Account Detected: @{username}")
                    return username
            
            return None
        except Exception as e:
            self.error(f"Error detecting account name: {str(e)}")
            return None 