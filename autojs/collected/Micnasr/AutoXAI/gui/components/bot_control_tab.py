"""
Component for controlling the X bot operations.
"""

import time
from datetime import datetime, timedelta
from PyQt5.QtWidgets import (QWidget, QVBoxLayout, QHBoxLayout, QLabel, 
                            QPushButton, QTextEdit, QCheckBox, QSpinBox, QSizePolicy,
                            QFrame, QRadioButton, QButtonGroup)
from PyQt5.QtCore import Qt, QTimer, QSize
from PyQt5.QtGui import QFont, QColor

from gui.worker import TwitterBotWorker

class BotControlTab(QWidget):
    """Tab for controlling the X bot."""
    
    def __init__(self, parent=None):
        super().__init__(parent)
        self.main_window = parent
        self.bot_worker = None
        self.bot_running = False
        self.setup_ui()
    
    def setup_ui(self):
        """Set up the UI for the bot control tab."""
        layout = QVBoxLayout()
        layout.setContentsMargins(20, 20, 20, 20)
        layout.setSpacing(20)
        
        # --- Status Card ---
        status_card = QFrame()
        status_card.setStyleSheet("""
            QFrame {
                background-color: white;
                border-radius: 10px;
                border: 1px solid #E0E0E0;
            }
        """)
        status_layout = QVBoxLayout(status_card)
        status_layout.setContentsMargins(15, 15, 15, 15)
        status_layout.setSpacing(15)
        
        # Status Card Header
        status_header = QHBoxLayout()
        status_title = QLabel("Bot Status")
        status_title.setStyleSheet("font-size: 14px; font-weight: bold; color: #1D1D1F;")
        status_header.addWidget(status_title)
        status_header.addStretch()
        status_layout.addLayout(status_header)
        
        # Status Indicator
        status_indicator_layout = QHBoxLayout()
        
        # Current status
        status_label = QLabel("Status:")
        status_label.setStyleSheet("color: #666666; font-size: 13px;")
        self.status_value = QLabel("Idle")
        self.status_value.setStyleSheet("color: #333333; font-size: 13px; font-weight: bold;")
        status_indicator_layout.addWidget(status_label)
        status_indicator_layout.addWidget(self.status_value)
        status_indicator_layout.addStretch()
        
        # Runtime counter
        runtime_label = QLabel("Runtime:")
        runtime_label.setStyleSheet("color: #666666; font-size: 13px;")
        self.runtime_value = QLabel("00:00:00")
        self.runtime_value.setStyleSheet("color: #333333; font-size: 13px; font-weight: bold;")
        status_indicator_layout.addWidget(runtime_label)
        status_indicator_layout.addWidget(self.runtime_value)
        
        status_layout.addLayout(status_indicator_layout)
        
        # Add status card to main layout
        layout.addWidget(status_card)
        
        # --- Control Buttons ---
        control_layout = QHBoxLayout()
        control_layout.setSpacing(15)
        
        # Start button
        self.start_button = QPushButton("Start Bot")
        self.start_button.setStyleSheet("""
            QPushButton {
                background-color: #34C759;
                color: white;
                border: none;
                border-radius: 6px;
                padding: 10px 20px;
                font-weight: bold;
            }
            QPushButton:hover {
                background-color: #40D066;
            }
            QPushButton:pressed {
                background-color: #2EB750;
            }
        """)
        self.start_button.clicked.connect(self.start_bot)
        
        # Stop button
        self.stop_button = QPushButton("Stop")
        self.stop_button.setStyleSheet("""
            QPushButton {
                background-color: #FF3B30;
                color: white;
                border: none;
                border-radius: 6px;
                padding: 10px 20px;
                font-weight: bold;
            }
            QPushButton:hover {
                background-color: #FF483E;
            }
            QPushButton:pressed {
                background-color: #F0352A;
            }
        """)
        self.stop_button.clicked.connect(self.stop_bot)
        self.stop_button.setEnabled(False)
        
        control_layout.addWidget(self.start_button)
        control_layout.addWidget(self.stop_button)
        
        layout.addLayout(control_layout)
        
        # --- Testing Options ---
        options_card = QFrame()
        options_card.setStyleSheet("""
            QFrame {
                background-color: white;
                border-radius: 10px;
                border: 1px solid #E0E0E0;
            }
        """)
        options_layout = QVBoxLayout(options_card)
        options_layout.setContentsMargins(15, 15, 15, 15)
        options_layout.setSpacing(10)
        
        # Header with HBoxLayout to add lock icon
        options_header_layout = QHBoxLayout()
        self.options_header = QLabel("Bot Options")
        self.options_header.setStyleSheet("font-size: 14px; font-weight: bold; color: #1D1D1F;")
        options_header_layout.addWidget(self.options_header)
        options_header_layout.addStretch()
        options_layout.addLayout(options_header_layout)
        
        # Mode options
        options_content_layout = QHBoxLayout()
        
        # Testing mode checkbox
        self.testing_mode_checkbox = QCheckBox("Testing Mode")
        self.testing_mode_checkbox.setChecked(True)  # Default to testing mode for safety
        self.testing_mode_checkbox.setStyleSheet("""
            QCheckBox {
                font-size: 13px;
                color: #333333;
            }
        """)
        self.testing_mode_checkbox.setToolTip("When checked, responses are generated but not posted to X")
        
        # Verbose mode checkbox
        self.verbose_mode_checkbox = QCheckBox("Verbose Logging")
        self.verbose_mode_checkbox.setChecked(False)  # Default to non-verbose mode
        self.verbose_mode_checkbox.setStyleSheet("""
            QCheckBox {
                font-size: 13px;
                color: #333333;
            }
        """)
        self.verbose_mode_checkbox.setToolTip(
            "When checked, shows detailed [DEBUG] messages in the log.\n"
            "These will appear in blue with additional technical information.\n"
            "Useful for troubleshooting issues or understanding the bot's internal processes."
        )
        
        # Cycles spinbox
        cycles_label = QLabel("Cycles:")
        cycles_label.setStyleSheet("font-size: 13px; color: #666666;")
        self.cycles_spinbox = QSpinBox()
        self.cycles_spinbox.setRange(0, 1000)
        self.cycles_spinbox.setValue(0)
        self.cycles_spinbox.setSpecialValueText("∞")  # Show infinity symbol for 0
        self.cycles_spinbox.setToolTip("0 = Run indefinitely")
        self.cycles_spinbox.setFixedWidth(80)
        
        # Note label explaining mode - changes when checkbox state changes
        self.mode_note = QLabel()
        self.mode_note.setStyleSheet("font-size: 13px; color: #666666;")
        self.mode_note.setWordWrap(True)
        
        # Update mode note when checkbox changes
        self.testing_mode_checkbox.stateChanged.connect(self.update_mode_note)
        self.update_mode_note()  # Initialize text
        
        # First row of options
        options_first_row = QHBoxLayout()
        options_first_row.addWidget(self.testing_mode_checkbox)
        options_first_row.addWidget(self.verbose_mode_checkbox)
        options_first_row.addStretch()
        options_first_row.addWidget(cycles_label)
        options_first_row.addWidget(self.cycles_spinbox)
        
        options_layout.addLayout(options_first_row)
        options_layout.addWidget(self.mode_note)
        layout.addWidget(options_card)
        
        # --- Log Area ---
        log_area_layout = QVBoxLayout()
        
        # Log header
        log_header = QLabel("Activity Log")
        log_header.setStyleSheet("font-size: 14px; font-weight: bold; color: #333333;")
        log_area_layout.addWidget(log_header)
        
        # Log text area
        self.log_text = QTextEdit()
        self.log_text.setReadOnly(True)
        self.log_text.setAcceptRichText(True)
        self.log_text.setLineWrapMode(QTextEdit.WidgetWidth)
        self.log_text.setStyleSheet("""
            QTextEdit {
                background-color: white;
                border: 1px solid #E0E0E0;
                border-radius: 6px;
                padding: 10px;
                font-family: 'Consolas', 'Courier New', monospace;
                font-size: 12px;
            }
        """)
        log_area_layout.addWidget(self.log_text)
        
        layout.addLayout(log_area_layout, 1)  # 1 = stretch factor
        
        self.setLayout(layout)
        
        # Setup runtime timer
        self.runtime_timer = QTimer()
        self.runtime_timer.timeout.connect(self.update_runtime)
        self.runtime_timer.setInterval(1000)  # Update every second
        
        # Bot start time
        self.start_time = None
    
    def set_options_locked(self, locked):
        """Show or hide the lock icon on the Bot Options header."""
        if locked:
            self.options_header.setText("Bot Options 🔒")
            self.options_header.setStyleSheet("font-size: 14px; font-weight: bold; color: #AAAAAA;")
        else:
            self.options_header.setText("Bot Options")
            self.options_header.setStyleSheet("font-size: 14px; font-weight: bold; color: #1D1D1F;")
    
    def start_bot(self):
        """Start the bot worker thread."""
        if self.bot_running:
            # Already running
            return
            
        # Clear the log before starting a new session
        self.log_text.clear()
        
        # Update status first to handle button states
        self.update_status("Starting...") 
        
        # Disable settings tab while bot is running
        if self.main_window and hasattr(self.main_window, 'set_settings_tab_locked'):
            self.main_window.set_settings_tab_locked(True)
            
        # Show lock icon on options header
        self.set_options_locked(True)
        
        # Disable option controls
        self.cycles_spinbox.setEnabled(False)
        self.testing_mode_checkbox.setEnabled(False)
        self.verbose_mode_checkbox.setEnabled(False)
        
        # Get settings
        max_cycles = self.cycles_spinbox.value()
        testing_mode = self.testing_mode_checkbox.isChecked()
        verbose_mode = self.verbose_mode_checkbox.isChecked()
        
        # Create and start worker thread
        self.bot_worker = TwitterBotWorker(testing_mode=testing_mode, max_cycles=max_cycles, verbose_mode=verbose_mode)
        
        # Connect signals
        self.bot_worker.status_update.connect(self.update_status)
        self.bot_worker.log_message.connect(self.add_log_message)
        self.bot_worker.tweet_added.connect(self.add_tweet_to_log)
        self.bot_worker.cycle_complete.connect(lambda success: self.cycle_completed(success))
        self.bot_worker.error_occurred.connect(self.handle_error)
        self.bot_worker.finished.connect(self.on_worker_finished)
        
        # Start the thread
        self.bot_worker.start()
        
        # Set internal running state AFTER starting worker
        self.bot_running = True 
        
        # Start runtime timer
        self.start_time = datetime.now()
        self.runtime_timer.start()
        
        # Log message
        mode_str = "Testing Mode" if testing_mode else "Live Mode"
        cycles_str = f"for {max_cycles} cycles" if max_cycles > 0 else "indefinitely"
        
        # Add separator line before starting new cycle
        self.add_log_message("━━━━━━━━━━━━━━━━━━ BOT STARTED ━━━━━━━━━━━━━━━━━━")
        self.add_log_message(f"🚀 Starting X bot in {mode_str} {cycles_str}")
    
    def stop_bot(self):
        """Stop the bot worker thread."""
        # Check if we are in a state where stopping is allowed (i.e., actually running)
        # Use self.stop_button state as a proxy for "running or waiting"
        if not self.stop_button.isEnabled():
            return # Do nothing if stop isn't enabled

        # Set internal state first
        self.bot_running = False 
        # Update status and disable BOTH buttons immediately
        self.update_status("Stopping...") 
        
        # Signal the worker thread to stop
        if self.bot_worker and self.bot_worker.isRunning():
            self.add_log_message("🛑 Stopping bot gracefully...")
            self.bot_worker.stop()
        else:
            # If worker wasn't running/doesn't exist, ensure UI resets fully
            # Directly call update_status with the final state
            self.update_status("Idle") 
    
    def update_status(self, status_text):
        """Update the status display and button states."""
        # Update label text
        self.status_value.setText(status_text)
        if status_text == "Idle":
            color = "#666666"
        elif status_text == "Bot stopped":
            color = "#FF3B30"  # Red
        elif "Error" in status_text:
            color = "#FF3B30"  # Red
        else: # Running, Waiting, Starting, Stopping etc.
            color = "#34C759"  # Green for running states
        self.status_value.setStyleSheet(f"color: {color}; font-size: 13px; font-weight: bold;")
        
        # --- Button State Logic ---
        if status_text == "Idle" or status_text == "Bot stopped":
            self.bot_running = False # Ensure internal state matches
            self.start_button.setEnabled(True)
            self.stop_button.setEnabled(False)
            # --- UI Reset from original on_worker_finished ---
            self.cycles_spinbox.setEnabled(True)
            self.testing_mode_checkbox.setEnabled(True)
            self.verbose_mode_checkbox.setEnabled(True)
            self.set_options_locked(False)
            if self.main_window and hasattr(self.main_window, 'set_settings_tab_locked'):
                self.main_window.set_settings_tab_locked(False)
            if self.runtime_timer.isActive():
                self.runtime_timer.stop()
            # --- End UI Reset ---
        elif status_text == "Starting..." or status_text == "Stopping...":
            # Intermediate states: disable both buttons
            self.start_button.setEnabled(False)
            self.stop_button.setEnabled(False)
        else: # Any other active state (Running cycle, Waiting, etc.)
            self.bot_running = True # Ensure internal state matches
            self.start_button.setEnabled(False)
            self.stop_button.setEnabled(True)
            # Keep options disabled and tabs locked (should already be set by start_bot)
            if not self.runtime_timer.isActive() and self.start_time:
                self.runtime_timer.start() # Ensure timer is running
        # --- End Button State Logic ---
    
    def add_log_message(self, message):
        """Add a message to the log area."""
        timestamp = datetime.now().strftime("%H:%M:%S")
        
        # Check for log level prefixes and apply appropriate color
        if "[DEBUG]" in message:
            html_message = f'<span style="color: #1DA1F2;">[{timestamp}] {message}</span>'
        elif "[WARNING]" in message:
            html_message = f'<span style="color: #FF9500;">[{timestamp}] {message}</span>'
        elif "[ERROR]" in message:
            html_message = f'<span style="color: #FF3B30;">[{timestamp}] {message}</span>'
        else:
            html_message = f'<span style="color: #555555;">[{timestamp}] {message}</span>'
        
        self.log_text.append(html_message)
        
        # Auto-scroll to bottom
        self.log_text.verticalScrollBar().setValue(
            self.log_text.verticalScrollBar().maximum()
        )
    
    def add_tweet_to_log(self, tweet_info):
        """Add the tweet to the tweet log table."""
        # Access the tweet_tab in the main window to add the tweet
        if self.main_window and hasattr(self.main_window, 'tweet_tab'):
            self.main_window.tweet_tab.add_tweet(tweet_info)
    
    def cycle_completed(self, success):
        """Handle cycle completion."""
        # Cycle completion is now handled in the worker class with separators
        pass
    
    def handle_error(self, error_message):
        """Handle errors from the worker thread."""
        self.add_log_message(f"❌ Error: {error_message}")
    
    def update_runtime(self):
        """Update the runtime display."""
        if not self.start_time:
            return
            
        runtime = datetime.now() - self.start_time
        
        # Format runtime as HH:MM:SS
        hours, remainder = divmod(runtime.total_seconds(), 3600)
        minutes, seconds = divmod(remainder, 60)
        
        runtime_str = f"{int(hours):02d}:{int(minutes):02d}:{int(seconds):02d}"
        self.runtime_value.setText(runtime_str)
    
    def update_mode_note(self):
        """Update the mode note text based on checkbox state."""
        if self.testing_mode_checkbox.isChecked():
            self.mode_note.setText(
                "📝 TESTING MODE: The bot will analyze tweets and generate responses, but will not post them. "
                "Use this mode to safely test the bot's behavior."
            )
            self.mode_note.setStyleSheet("font-size: 13px; color: #FF9500; font-weight: bold;")
        else:
            self.mode_note.setText(
                "⚠️ LIVE MODE: The bot will analyze tweets, generate responses, AND POST THEM to X. "
                "Make sure you want to post publicly before using this mode."
            )
            self.mode_note.setStyleSheet("font-size: 13px; color: #FF3B30; font-weight: bold;")
            
        # Add note about verbose mode
        if self.verbose_mode_checkbox.isChecked():
            verbose_note = "\n🔍 VERBOSE LOGGING: All log messages including debug information will be shown."
            self.mode_note.setText(self.mode_note.text() + verbose_note)
    
    def on_worker_finished(self):
        """Handle worker thread completion (auto-stop)."""
        # This is called when the worker thread itself finishes (QThread.finished signal)
        # It might happen because max_cycles was reached OR if stop_bot was called and the worker exited.
        was_running = self.bot_running # Capture state before potentially changing it
        
        # Ensure the final state is "Idle" which triggers the full UI reset in update_status
        # Call update_status directly to centralize the final UI reset logic
        self.update_status("Idle") 
        
        # Add log messages only if it stopped automatically (was running before this function call)
        if was_running:
            self.add_log_message("🏁 Bot has automatically stopped.") # Simplified message
            self.add_log_message("━━━━━━━━━━━━━━━━━━ BOT STOPPED ━━━━━━━━━━━━━━━━━━")
        
        # Clean up worker reference AFTER ensuring UI is updated
        self.bot_worker = None 
    
    def __del__(self):
        """Destructor to ensure thread cleanup."""
        try:
            if hasattr(self, 'bot_worker') and self.bot_worker is not None:
                # Stop the thread if it's still running
                self.bot_worker.stop()
                
                # Wait for a short time for thread to terminate
                if not self.bot_worker.wait(1000):
                    print("Warning: QThread still running during cleanup")
                    
                # Ensure thread is destroyed by removing reference
                self.bot_worker = None
                
            # Stop timer if it's running
            if hasattr(self, 'runtime_timer') and self.runtime_timer.isActive():
                self.runtime_timer.stop()
        except:
            pass  # Ignore any errors during cleanup 