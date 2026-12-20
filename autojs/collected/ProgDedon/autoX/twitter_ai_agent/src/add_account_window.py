import tkinter as tk
from tkinter import ttk, messagebox
from src.account_manager import AccountManager
from src.twitter_api import TwitterAPI

class AddAccountWindow(tk.Toplevel):
    """Window for adding new Twitter accounts"""
    
    def __init__(self, parent, account_manager: AccountManager):
        super().__init__(parent)
        self.title("Add Twitter Account")
        self.geometry("500x600")
        self.account_manager = account_manager
        self.result = False
        
        self.create_widgets()
    
    def create_widgets(self):
        """Create form widgets"""
        main_frame = ttk.Frame(self, padding="20")
        main_frame.pack(fill=tk.BOTH, expand=True)
        
        # Title
        title_label = ttk.Label(main_frame, text="Add New Twitter Account", 
                               font=("Arial", 14, "bold"))
        title_label.pack(pady=10)
        
        # Username
        ttk.Label(main_frame, text="Username:").pack(anchor=tk.W, pady=(10, 0))
        self.username_entry = ttk.Entry(main_frame, width=40)
        self.username_entry.pack(anchor=tk.W, pady=(0, 10))
        
        # API Key
        ttk.Label(main_frame, text="API Key:").pack(anchor=tk.W, pady=(10, 0))
        self.api_key_entry = ttk.Entry(main_frame, width=40, show="*")
        self.api_key_entry.pack(anchor=tk.W, pady=(0, 10))
        
        # API Secret
        ttk.Label(main_frame, text="API Secret:").pack(anchor=tk.W, pady=(10, 0))
        self.api_secret_entry = ttk.Entry(main_frame, width=40, show="*")
        self.api_secret_entry.pack(anchor=tk.W, pady=(0, 10))
        
        # Access Token
        ttk.Label(main_frame, text="Access Token:").pack(anchor=tk.W, pady=(10, 0))
        self.access_token_entry = ttk.Entry(main_frame, width=40, show="*")
        self.access_token_entry.pack(anchor=tk.W, pady=(0, 10))
        
        # Access Token Secret
        ttk.Label(main_frame, text="Access Token Secret:").pack(anchor=tk.W, pady=(10, 0))
        self.access_token_secret_entry = ttk.Entry(main_frame, width=40, show="*")
        self.access_token_secret_entry.pack(anchor=tk.W, pady=(0, 10))
        
        # Bearer Token
        ttk.Label(main_frame, text="Bearer Token:").pack(anchor=tk.W, pady=(10, 0))
        self.bearer_token_entry = ttk.Entry(main_frame, width=40, show="*")
        self.bearer_token_entry.pack(anchor=tk.W, pady=(0, 20))
        
        # Buttons
        button_frame = ttk.Frame(main_frame)
        button_frame.pack(pady=20)
        
        ttk.Button(button_frame, text="Verify & Add Account", 
                  command=self.verify_and_add).pack(side=tk.LEFT, padx=5)
        ttk.Button(button_frame, text="Cancel", 
                  command=self.cancel).pack(side=tk.LEFT, padx=5)
        
        # Info label
        self.info_label = ttk.Label(main_frame, text="", foreground="blue", wraplength=400)
        self.info_label.pack(pady=10)
    
    def verify_and_add(self):
        """Verify credentials and add account"""
        username = self.username_entry.get().strip()
        api_key = self.api_key_entry.get().strip()
        api_secret = self.api_secret_entry.get().strip()
        access_token = self.access_token_entry.get().strip()
        access_token_secret = self.access_token_secret_entry.get().strip()
        bearer_token = self.bearer_token_entry.get().strip()
        
        if not all([username, api_key, api_secret, access_token, access_token_secret, bearer_token]):
            messagebox.showerror("Error", "All fields are required")
            return
        
        self.info_label.config(text="Verifying credentials...", foreground="blue")
        self.update()
        
        try:
            # Verify credentials
            twitter_api = TwitterAPI(api_key, api_secret, access_token,
                                    access_token_secret, bearer_token)
            
            if not twitter_api.verify_credentials():
                messagebox.showerror("Error", "Invalid Twitter credentials")
                self.info_label.config(text="")
                return
            
            user_info = twitter_api.get_user_info()
            if not user_info:
                messagebox.showerror("Error", "Could not fetch user information")
                self.info_label.config(text="")
                return
            
            # Add account
            if self.account_manager.add_account(username, api_key, api_secret,
                                               access_token, access_token_secret, bearer_token):
                messagebox.showinfo("Success", f"Account {username} added successfully!")
                self.result = True
                self.destroy()
            else:
                messagebox.showerror("Error", "Failed to add account")
                self.info_label.config(text="")
        
        except Exception as e:
            messagebox.showerror("Error", f"Error verifying credentials: {str(e)}")
            self.info_label.config(text="")
    
    def cancel(self):
        """Cancel and close"""
        self.result = False
        self.destroy()
