"""
Component for configuring the X bot settings.
"""

import os
from PyQt5.QtWidgets import (QWidget, QVBoxLayout, QLabel, QFormLayout, 
                            QCheckBox, QSpinBox, QDoubleSpinBox, 
                            QPushButton, QMessageBox, QScrollArea, QFrame)
from PyQt5.QtCore import Qt, pyqtSignal

import config

class ConfigTab(QWidget):
    """Tab for configuring bot settings."""
    
    config_changed = pyqtSignal()
    
    def __init__(self, parent=None):
        super().__init__(parent)
        self.setup_ui()
        self.load_config()
    
    def setup_ui(self):
        """Set up the UI for the config tab."""
        layout = QVBoxLayout()
        layout.setContentsMargins(20, 20, 20, 20)
        layout.setSpacing(20)
        
        # Header
        header = QLabel("Configuration Settings")
        header.setStyleSheet("font-size: 16px; font-weight: bold; color: #333333;")
        layout.addWidget(header)
        
        # Description
        description = QLabel("Customize how the X bot operates with these settings.")
        description.setStyleSheet("color: #666666; font-size: 13px; margin-bottom: 10px;")
        layout.addWidget(description)
        
        # Define a clean style for spinboxes
        spinbox_style = """
            QSpinBox, QDoubleSpinBox {
                border: 1px solid #E0E0E0;
                border-radius: 4px;
                padding: 4px 8px;
                background: white;
                min-height: 24px;
                min-width: 80px;
            }
            QSpinBox::up-button, QDoubleSpinBox::up-button,
            QSpinBox::down-button, QDoubleSpinBox::down-button {
                width: 0px;
                height: 0px;
                subcontrol-origin: border;
            }
        """
        
        # Configure scroll area for settings
        scroll_area = QWidget()
        scroll_layout = QVBoxLayout(scroll_area)
        scroll_layout.setSpacing(25)
        scroll_layout.setContentsMargins(0, 0, 0, 0)
        
        # Browser settings section
        browser_card = self.create_settings_card("Browser Settings", "Configure how the bot interacts with the browser")
        browser_form = QFormLayout()
        browser_form.setLabelAlignment(Qt.AlignLeft)
        browser_form.setFormAlignment(Qt.AlignLeft)
        browser_form.setContentsMargins(15, 15, 15, 15)
        browser_form.setSpacing(12)
        
        self.headless_checkbox = QCheckBox("Run in headless mode")
        self.headless_checkbox.setToolTip("When enabled, the browser will run in the background without a visible window")
        
        self.undetected_chromedriver_checkbox = QCheckBox("Use Undetected ChromeDriver")
        self.undetected_chromedriver_checkbox.setToolTip("Enables stealth mode to bypass bot detection systems")
        
        self.implicit_wait_spinbox = QSpinBox()
        self.implicit_wait_spinbox.setRange(1, 30)
        self.implicit_wait_spinbox.setSuffix(" seconds")
        self.implicit_wait_spinbox.setToolTip("How long to wait for elements to appear")
        self.implicit_wait_spinbox.setStyleSheet(spinbox_style)
        
        browser_form.addRow("Headless Mode:", self.headless_checkbox)
        browser_form.addRow("Stealth Mode:", self.undetected_chromedriver_checkbox)
        browser_form.addRow("Implicit Wait Time:", self.implicit_wait_spinbox)
        browser_card.layout().addLayout(browser_form)
        scroll_layout.addWidget(browser_card)
        
        # Scraping settings section
        scraping_card = self.create_settings_card("Scraping Settings", "Configure how tweets are scraped and selected")
        scraping_form = QFormLayout()
        scraping_form.setLabelAlignment(Qt.AlignLeft)
        scraping_form.setFormAlignment(Qt.AlignLeft)
        scraping_form.setContentsMargins(15, 15, 15, 15)
        scraping_form.setSpacing(12)
        
        self.max_posts_spinbox = QSpinBox()
        self.max_posts_spinbox.setRange(5, 100)
        self.max_posts_spinbox.setSuffix(" tweets")
        self.max_posts_spinbox.setToolTip("Maximum number of tweets to scrape before selecting one")
        self.max_posts_spinbox.setStyleSheet(spinbox_style)
        
        scraping_form.addRow("Max Tweets to Scrape:", self.max_posts_spinbox)
        scraping_card.layout().addLayout(scraping_form)
        scroll_layout.addWidget(scraping_card)
        
        # Tweet selection criteria
        criteria_card = self.create_settings_card("Tweet Selection Criteria", "Configure which tweets the bot selects for responding")
        criteria_form = QFormLayout()
        criteria_form.setLabelAlignment(Qt.AlignLeft)
        criteria_form.setFormAlignment(Qt.AlignLeft)
        criteria_form.setContentsMargins(15, 15, 15, 15)
        criteria_form.setSpacing(12)
        
        self.max_replies_spinbox = QSpinBox()
        self.max_replies_spinbox.setRange(1, 100)
        self.max_replies_spinbox.setSuffix(" replies")
        self.max_replies_spinbox.setToolTip("Maximum number of replies a tweet can have to be selected")
        self.max_replies_spinbox.setStyleSheet(spinbox_style)
        
        self.max_hours_spinbox = QSpinBox()
        self.max_hours_spinbox.setRange(1, 72)
        self.max_hours_spinbox.setSuffix(" hours")
        self.max_hours_spinbox.setToolTip("Maximum age of tweets to consider")
        self.max_hours_spinbox.setStyleSheet(spinbox_style)
        
        self.min_length_spinbox = QSpinBox()
        self.min_length_spinbox.setRange(10, 500)
        self.min_length_spinbox.setSuffix(" characters")
        self.min_length_spinbox.setToolTip("Minimum length of tweet text to consider")
        self.min_length_spinbox.setStyleSheet(spinbox_style)
        
        criteria_form.addRow("Max Replies Threshold:", self.max_replies_spinbox)
        criteria_form.addRow("Max Tweet Age:", self.max_hours_spinbox)
        criteria_form.addRow("Min Tweet Length:", self.min_length_spinbox)
        criteria_card.layout().addLayout(criteria_form)
        scroll_layout.addWidget(criteria_card)
        
        # Auto mode settings
        auto_card = self.create_settings_card("Auto Mode Settings", "Configure how the bot operates in auto mode")
        auto_form = QFormLayout()
        auto_form.setLabelAlignment(Qt.AlignLeft)
        auto_form.setFormAlignment(Qt.AlignLeft)
        auto_form.setContentsMargins(15, 15, 15, 15)
        auto_form.setSpacing(12)
        
        self.post_frequency_spinbox = QSpinBox()
        self.post_frequency_spinbox.setRange(1, 1440)  # 1 minute to 24 hours
        self.post_frequency_spinbox.setSuffix(" minutes")
        self.post_frequency_spinbox.setToolTip("How often to post in auto mode")
        self.post_frequency_spinbox.setStyleSheet(spinbox_style)
        
        self.frequency_variation_spinbox = QSpinBox()
        self.frequency_variation_spinbox.setRange(0, 100)
        self.frequency_variation_spinbox.setSuffix("%")
        self.frequency_variation_spinbox.setToolTip("Random variation in post frequency (adds unpredictability)")
        self.frequency_variation_spinbox.setStyleSheet(spinbox_style)
        
        auto_form.addRow("Post Frequency:", self.post_frequency_spinbox)
        auto_form.addRow("Frequency Variation:", self.frequency_variation_spinbox)
        auto_card.layout().addLayout(auto_form)
        scroll_layout.addWidget(auto_card)
        
        # Data management
        data_card = self.create_settings_card("Storage Management", "Configure how data is stored and managed")
        data_form = QFormLayout()
        data_form.setLabelAlignment(Qt.AlignLeft)
        data_form.setFormAlignment(Qt.AlignLeft)
        data_form.setContentsMargins(15, 15, 15, 15)
        data_form.setSpacing(12)
        
        self.clear_data_checkbox = QCheckBox("Clear data directory on startup")
        self.clear_data_checkbox.setToolTip("When enabled, the data directory will be cleared each time the bot starts")
        
        data_form.addRow("Data Management:", self.clear_data_checkbox)
        data_card.layout().addLayout(data_form)
        scroll_layout.addWidget(data_card)
        
        # Add scroll area with all settings
        scroll_container = QScrollArea()
        scroll_container.setWidgetResizable(True)
        scroll_container.setWidget(scroll_area)
        scroll_container.setFrameShape(QFrame.NoFrame)
        scroll_container.setHorizontalScrollBarPolicy(Qt.ScrollBarAlwaysOff)
        layout.addWidget(scroll_container, 1)  # 1 = stretch factor
        
        # Add save button
        self.save_button = QPushButton("Save Configuration")
        self.save_button.setStyleSheet("""
            QPushButton {
                background-color: #0071e3;
                color: white;
                border: none;
                border-radius: 6px;
                padding: 10px 20px;
                font-weight: bold;
            }
            QPushButton:hover {
                background-color: #0077ED;
            }
            QPushButton:pressed {
                background-color: #0068D1;
            }
        """)
        self.save_button.clicked.connect(self.save_config)
        layout.addWidget(self.save_button)
        
        self.setLayout(layout)
    
    def create_settings_card(self, title, description=None):
        """Create a card-like UI for grouping settings."""
        card = QWidget()
        card.setStyleSheet("""
            QWidget {
                background-color: white;
                border-radius: 10px;
                border: 1px solid #E0E0E0;
            }
        """)
        
        card_layout = QVBoxLayout(card)
        card_layout.setContentsMargins(0, 0, 0, 15)
        
        # Title bar
        title_label = QLabel(title)
        title_label.setStyleSheet("""
            background-color: #F5F5F7;
            color: #1D1D1F;
            font-size: 14px;
            font-weight: bold;
            padding: 12px 15px;
            border-top-left-radius: 9px;
            border-top-right-radius: 9px;
        """)
        card_layout.addWidget(title_label)
        
        # Description if provided
        if description:
            desc_label = QLabel(description)
            desc_label.setStyleSheet("""
                color: #666666;
                font-size: 12px;
                padding: 0 15px;
                margin-top: 5px;
            """)
            desc_label.setWordWrap(True)
            card_layout.addWidget(desc_label)
        
        return card
    
    def load_config(self):
        """Load configuration values from config.py into the UI."""
        # Browser settings
        self.headless_checkbox.setChecked(config.HEADLESS)
        self.undetected_chromedriver_checkbox.setChecked(config.USE_UNDETECTED_CHROMEDRIVER)
        self.implicit_wait_spinbox.setValue(config.IMPLICIT_WAIT)
        
        # Scraping settings
        self.max_posts_spinbox.setValue(config.MAX_POSTS_TO_SCRAPE)
        
        # Tweet selection criteria
        self.max_replies_spinbox.setValue(config.MAX_REPLIES_THRESHOLD)
        self.max_hours_spinbox.setValue(config.MAX_HOURS_OLD)
        self.min_length_spinbox.setValue(config.MIN_TWEET_CHAR_LENGTH)
        
        # Auto mode settings
        self.post_frequency_spinbox.setValue(config.POST_FREQUENCY_MINUTES)
        self.frequency_variation_spinbox.setValue(config.POST_FREQUENCY_VARIATION_PERCENT)
        
        # Data management
        self.clear_data_checkbox.setChecked(config.CLEAR_DATA_DIR_ON_START)
    
    def save_config(self):
        """Save configuration values from UI to the config.py file."""
        try:
            with open("config.py", "w") as f:
                f.write('"""\nConfiguration settings for the X automation bot.\nThis file is auto-generated by the GUI. Manual changes may be overwritten.\n"""\n\n')
                
                # Write Browser settings
                f.write("# Browser settings\n")
                f.write(f"HEADLESS = {str(self.headless_checkbox.isChecked())}\n")
                f.write(f"USE_UNDETECTED_CHROMEDRIVER = {str(self.undetected_chromedriver_checkbox.isChecked())}\n")
                f.write(f"IMPLICIT_WAIT = {self.implicit_wait_spinbox.value()}\n\n")
                
                # Write URLs
                f.write("# URLs\n")
                f.write(f"TWITTER_URL = \"https://twitter.com\"\n")
                f.write(f"TWITTER_HOME_URL = \"https://twitter.com/home\"\n\n")
                
                # Write Scraping settings
                f.write("# Scraping settings\n")
                f.write(f"MAX_POSTS_TO_SCRAPE = {self.max_posts_spinbox.value()}\n")
                f.write(f"DATA_DIR = \"data\"\n\n")
                
                # Write Tweet selection criteria
                f.write("# Tweet selection criteria\n")
                f.write(f"MAX_REPLIES_THRESHOLD = {self.max_replies_spinbox.value()}\n")
                f.write(f"MAX_HOURS_OLD = {self.max_hours_spinbox.value()}\n")
                f.write(f"MIN_TWEET_CHAR_LENGTH = {self.min_length_spinbox.value()}\n\n")
                
                # Write Auto mode settings
                f.write("# Auto mode settings\n")
                f.write(f"POST_FREQUENCY_MINUTES = {self.post_frequency_spinbox.value()}\n")
                f.write(f"POST_FREQUENCY_VARIATION_PERCENT = {self.frequency_variation_spinbox.value()}\n\n")
                
                # Write Data management
                f.write("# Data management\n")
                f.write(f"CLEAR_DATA_DIR_ON_START = {str(self.clear_data_checkbox.isChecked())}\n")
            
            # Update config module with new values
            config.HEADLESS = self.headless_checkbox.isChecked()
            config.USE_UNDETECTED_CHROMEDRIVER = self.undetected_chromedriver_checkbox.isChecked()
            config.IMPLICIT_WAIT = self.implicit_wait_spinbox.value()
            config.MAX_POSTS_TO_SCRAPE = self.max_posts_spinbox.value()
            config.MAX_REPLIES_THRESHOLD = self.max_replies_spinbox.value()
            config.MAX_HOURS_OLD = self.max_hours_spinbox.value()
            config.MIN_TWEET_CHAR_LENGTH = self.min_length_spinbox.value()
            config.POST_FREQUENCY_MINUTES = self.post_frequency_spinbox.value()
            config.POST_FREQUENCY_VARIATION_PERCENT = self.frequency_variation_spinbox.value()
            config.CLEAR_DATA_DIR_ON_START = self.clear_data_checkbox.isChecked()
            
            # Show restart message
            restart_box = QMessageBox()
            restart_box.setIcon(QMessageBox.Information)
            restart_box.setWindowTitle("Restart Required")
            restart_box.setText("Settings saved successfully. The application will restart to apply changes.")
            restart_box.setStandardButtons(QMessageBox.Ok)
            restart_box.exec_()
            
            # Restart the application
            import os
            import sys
            import subprocess
            
            # Get the path to the current Python executable and script
            python_exe = sys.executable
            script_path = os.path.join(os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__)))), "run_gui.py")
            
            # Start a new process with the same command line
            subprocess.Popen([python_exe, script_path])
            
            # Exit the current process
            sys.exit(0)
            
        except Exception as e:
            QMessageBox.critical(self, "Error", f"Could not save configuration: {str(e)}") 