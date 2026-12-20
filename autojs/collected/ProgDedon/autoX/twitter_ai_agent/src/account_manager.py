import tkinter as tk
from tkinter import ttk, messagebox
import json
import os
from src.models import TwitterAccount
from src.twitter_api import TwitterAPI

class AccountManager:
    """Manages Twitter accounts"""
    
    def __init__(self, accounts_file: str = "accounts.json"):
        self.accounts_file = accounts_file
        self.accounts = {}
        self.load_accounts()
    
    def load_accounts(self):
        """Load accounts from file"""
        try:
            if os.path.exists(self.accounts_file):
                with open(self.accounts_file, 'r') as f:
                    data = json.load(f)
                    for acc_id, acc_data in data.items():
                        self.accounts[acc_id] = TwitterAccount(**acc_data)
        except Exception as e:
            print(f"Error loading accounts: {e}")
    
    def save_accounts(self):
        """Save accounts to file"""
        try:
            data = {acc_id: acc.to_dict() for acc_id, acc in self.accounts.items()}
            with open(self.accounts_file, 'w') as f:
                json.dump(data, f, indent=2)
        except Exception as e:
            print(f"Error saving accounts: {e}")
    
    def add_account(self, username: str, api_key: str, api_secret: str,
                   access_token: str, access_token_secret: str, bearer_token: str) -> bool:
        """Add a new account"""
        try:
            # Verify credentials
            twitter_api = TwitterAPI(api_key, api_secret, access_token, 
                                    access_token_secret, bearer_token)
            
            if not twitter_api.verify_credentials():
                return False
            
            user_info = twitter_api.get_user_info()
            if not user_info:
                return False
            
            account_id = f"account_{len(self.accounts) + 1}"
            account = TwitterAccount(
                id=account_id,
                username=username,
                api_key=api_key,
                api_secret=api_secret,
                access_token=access_token,
                access_token_secret=access_token_secret,
                bearer_token=bearer_token
            )
            
            self.accounts[account_id] = account
            self.save_accounts()
            return True
        except Exception as e:
            print(f"Error adding account: {e}")
            return False
    
    def remove_account(self, account_id: str) -> bool:
        """Remove an account"""
        try:
            if account_id in self.accounts:
                del self.accounts[account_id]
                self.save_accounts()
                return True
            return False
        except Exception as e:
            print(f"Error removing account: {e}")
            return False
    
    def get_account(self, account_id: str) -> TwitterAccount:
        """Get account by ID"""
        return self.accounts.get(account_id)
    
    def get_all_accounts(self) -> list:
        """Get all accounts"""
        return list(self.accounts.values())
    
    def get_active_accounts(self) -> list:
        """Get all active accounts"""
        return [acc for acc in self.accounts.values() if acc.is_active]
