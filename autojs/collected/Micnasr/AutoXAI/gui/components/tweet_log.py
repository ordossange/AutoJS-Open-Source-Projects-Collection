"""
Component for displaying tweets and their activity in a table format.
"""

import webbrowser
from datetime import datetime
from PyQt5.QtWidgets import (QWidget, QVBoxLayout, QHBoxLayout, QLabel, 
                            QPushButton, QTableWidget, QTableWidgetItem, 
                            QHeaderView, QMessageBox)
from PyQt5.QtCore import Qt
from PyQt5.QtGui import QCursor

class TweetLogTable(QWidget):
    """Widget for displaying tweets in a modern table view."""
    
    def __init__(self, parent=None):
        super().__init__(parent)
        self.setup_ui()
    
    def setup_ui(self):
        """Set up the UI for the tweet log table."""
        layout = QVBoxLayout()
        layout.setContentsMargins(20, 20, 20, 20)
        layout.setSpacing(20)
        
        # Header
        header_layout = QHBoxLayout()
        header = QLabel("Post Activity")
        header.setStyleSheet("font-size: 16px; font-weight: bold; color: #333333;")
        header_layout.addWidget(header)
        
        # Add refresh button
        self.refresh_button = QPushButton("Refresh")
        self.refresh_button.setStyleSheet("""
            QPushButton {
                background-color: #EFEFEF;
                color: #333333;
                border: none;
                border-radius: 6px;
                padding: 6px 12px;
                font-weight: bold;
            }
            QPushButton:hover {
                background-color: #E0E0E0;
            }
            QPushButton:pressed {
                background-color: #D0D0D0;
            }
        """)
        self.refresh_button.setFixedWidth(100)
        header_layout.addStretch()
        header_layout.addWidget(self.refresh_button)
        
        layout.addLayout(header_layout)
        
        # Create table view
        self.table = QTableWidget()
        self.table.setColumnCount(4)
        self.table.setHorizontalHeaderLabels(["Time", "Username", "Generated Reply", "Link"])
        
        # Set table properties
        self.table.setAlternatingRowColors(True)
        self.table.setEditTriggers(QTableWidget.NoEditTriggers)
        self.table.setSelectionBehavior(QTableWidget.SelectRows)
        self.table.horizontalHeader().setSectionResizeMode(2, QHeaderView.Stretch)
        
        # Set a larger default row height
        self.table.verticalHeader().setDefaultSectionSize(60)
        
        # Set column widths
        self.table.setColumnWidth(0, 180)  # Time
        self.table.setColumnWidth(1, 120)  # Username
        self.table.setColumnWidth(3, 100)  # Button column
        
        # Style the table
        self.table.setStyleSheet("""
            QTableView {
                border: 1px solid #E0E0E0;
                border-radius: 8px;
                background-color: white;
                gridline-color: #F0F0F0;
            }
            QTableView::item {
                padding: 8px;
                border-bottom: 1px solid #F0F0F0;
            }
            QTableView::item:selected {
                background-color: #E8F0FE;
                color: #333333;
            }
            QHeaderView::section {
                background-color: #F8F8F8;
                padding: 8px;
                border: none;
                border-bottom: 1px solid #E0E0E0;
                font-weight: bold;
            }
        """)
        
        layout.addWidget(self.table)
        self.setLayout(layout)
    
    def add_tweet(self, tweet_info):
        """
        Add a tweet to the log table.
        
        Args:
            tweet_info (dict): Dictionary containing tweet data (username, time, text, url, reply)
        """
        row_position = self.table.rowCount()
        self.table.insertRow(row_position)
        
        # Format the time as exact datetime (YYYY-MM-DD HH:MM:SS)
        time_value = tweet_info.get('time', datetime.now().strftime("%Y-%m-%d %H:%M:%S"))
        # Ensure we have a full datetime format, not relative time like "17h"
        if not (':' in time_value):
            time_value = datetime.now().strftime("%Y-%m-%d %H:%M:%S")
            
        self.table.setItem(row_position, 0, QTableWidgetItem(time_value))
        self.table.setItem(row_position, 1, QTableWidgetItem(tweet_info['username']))
        
        # Get the reply from tweet_info
        if 'reply' in tweet_info and tweet_info['reply']:
            reply_content = tweet_info['reply']
        else:
            reply_content = "No reply generated yet"
            
        # Truncate if too long
        if len(reply_content) > 100:
            reply_content = reply_content[:97] + "..."
            
        self.table.setItem(row_position, 2, QTableWidgetItem(reply_content))
        
        # Create a container widget for better vertical alignment
        button_container = QWidget()
        button_layout = QHBoxLayout(button_container)
        button_layout.setAlignment(Qt.AlignCenter)
        button_layout.setContentsMargins(4, 8, 4, 8)
        
        # Create the Open button
        open_button = QPushButton("Open")
        open_button.setCursor(Qt.PointingHandCursor)
        open_button.setStyleSheet("""
            QPushButton {
                background-color: #0071e3;
                color: white;
                border: none;
                border-radius: 4px;
                padding: 5px 0px;
                font-size: 12px;
                font-weight: bold;
                min-height: 28px;
                min-width: 80px;
            }
            QPushButton:hover {
                background-color: #0077ED;
            }
            QPushButton:pressed {
                background-color: #0068D1;
            }
        """)
        
        # Store the URL in the button's property
        open_button.setProperty("url", tweet_info['url'])
        open_button.clicked.connect(self.open_url)
        
        # Add button to the container
        button_layout.addWidget(open_button)
        
        # Add container to the cell
        self.table.setCellWidget(row_position, 3, button_container)
        
        # Scroll to the new row
        self.table.scrollToBottom()
    
    def open_url(self):
        """Open the URL stored in the button's property."""
        button = self.sender()
        if button:
            url = button.property("url")
            if url:
                try:
                    webbrowser.open(url)
                except Exception as e:
                    QMessageBox.warning(self, "Error Opening URL", f"Could not open URL: {str(e)}") 