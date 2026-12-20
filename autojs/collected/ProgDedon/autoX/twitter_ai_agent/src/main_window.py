import tkinter as tk
from tkinter import ttk, messagebox, scrolledtext
import threading
from config.config import Config
from src.account_manager import AccountManager
from src.twitter_api import TwitterAPI
from src.ai_generator import AIContentGenerator
from src.add_account_window import AddAccountWindow
from src.utils import extract_tweet_id_from_url, validate_twitter_link

class MainWindow(tk.Tk):
    """Main application window"""
    
    def __init__(self):
        super().__init__()
        
        self.title(Config.APP_TITLE)
        self.geometry(f"{Config.WINDOW_WIDTH}x{Config.WINDOW_HEIGHT}")
        self.minsize(800, 600)
        
        # Initialize managers
        self.account_manager = AccountManager()
        self.ai_generator = AIContentGenerator()
        
        # Setup UI
        self.create_widgets()
        self.update_account_list()
    
    def create_widgets(self):
        """Create main UI widgets"""
        # Create notebook (tabs)
        self.notebook = ttk.Notebook(self)
        self.notebook.pack(fill=tk.BOTH, expand=True, padx=5, pady=5)
        
        # Tab 1: Accounts
        self.create_accounts_tab()
        
        # Tab 2: Generate Posts
        self.create_generate_posts_tab()
        
        # Tab 3: Generate Replies
        self.create_generate_replies_tab()
        
        # Tab 4: Settings
        self.create_settings_tab()
    
    def create_accounts_tab(self):
        """Create accounts management tab"""
        accounts_frame = ttk.Frame(self.notebook)
        self.notebook.add(accounts_frame, text="Accounts")
        
        # Header
        header_frame = ttk.Frame(accounts_frame)
        header_frame.pack(fill=tk.X, padx=10, pady=10)
        
        ttk.Label(header_frame, text="Manage Twitter Accounts", 
                 font=("Arial", 12, "bold")).pack(side=tk.LEFT)
        
        ttk.Button(header_frame, text="+ Add Account", 
                  command=self.add_account).pack(side=tk.RIGHT, padx=5)
        ttk.Button(header_frame, text="Refresh", 
                  command=self.update_account_list).pack(side=tk.RIGHT, padx=5)
        
        # Accounts listbox
        list_frame = ttk.Frame(accounts_frame)
        list_frame.pack(fill=tk.BOTH, expand=True, padx=10, pady=10)
        
        # Create Treeview
        columns = ("Username", "Status", "Actions")
        self.accounts_tree = ttk.Treeview(list_frame, columns=columns, height=15)
        self.accounts_tree.column("#0", width=0, stretch=tk.NO)
        self.accounts_tree.column("Username", width=200, anchor=tk.W)
        self.accounts_tree.column("Status", width=150, anchor=tk.W)
        self.accounts_tree.column("Actions", width=150, anchor=tk.CENTER)
        
        self.accounts_tree.heading("#0", text="", anchor=tk.W)
        self.accounts_tree.heading("Username", text="Username", anchor=tk.W)
        self.accounts_tree.heading("Status", text="Status", anchor=tk.W)
        self.accounts_tree.heading("Actions", text="Actions", anchor=tk.CENTER)
        
        # Scrollbar
        scrollbar = ttk.Scrollbar(list_frame, orient=tk.VERTICAL, command=self.accounts_tree.yview)
        self.accounts_tree.configure(yscroll=scrollbar.set)
        
        self.accounts_tree.pack(side=tk.LEFT, fill=tk.BOTH, expand=True)
        scrollbar.pack(side=tk.RIGHT, fill=tk.Y)
        
        # Bind double-click to delete
        self.accounts_tree.bind("<Delete>", self.delete_selected_account)
    
    def create_generate_posts_tab(self):
        """Create post generation tab"""
        posts_frame = ttk.Frame(self.notebook)
        self.notebook.add(posts_frame, text="Generate Posts")
        
        # Header
        ttk.Label(posts_frame, text="Generate AI-Powered Tweets", 
                 font=("Arial", 12, "bold")).pack(padx=10, pady=10)
        
        # Input frame
        input_frame = ttk.LabelFrame(posts_frame, text="Tweet Settings", padding=10)
        input_frame.pack(fill=tk.X, padx=10, pady=10)
        
        ttk.Label(input_frame, text="Topic/Keywords:").pack(anchor=tk.W)
        self.topic_entry = ttk.Entry(input_frame, width=50)
        self.topic_entry.pack(anchor=tk.W, pady=(0, 10))
        
        ttk.Label(input_frame, text="Tone:").pack(anchor=tk.W)
        self.tone_var = tk.StringVar(value="professional")
        tone_combo = ttk.Combobox(input_frame, textvariable=self.tone_var,
                                 values=["professional", "casual", "witty", "inspirational"])
        tone_combo.pack(anchor=tk.W, pady=(0, 10))
        
        ttk.Button(input_frame, text="Generate Tweet", 
                  command=self.generate_tweet).pack(pady=10)
        
        # Output frame
        output_frame = ttk.LabelFrame(posts_frame, text="Generated Tweet", padding=10)
        output_frame.pack(fill=tk.BOTH, expand=True, padx=10, pady=10)
        
        self.tweet_text = scrolledtext.ScrolledText(output_frame, height=8, width=60)
        self.tweet_text.pack(fill=tk.BOTH, expand=True, pady=(0, 10))
        
        # Character count
        self.char_count_label = ttk.Label(output_frame, text="Characters: 0/280")
        self.char_count_label.pack(anchor=tk.W)
        
        self.tweet_text.bind("<<Change>>", self.update_char_count)
        self.tweet_text.bind("<KeyRelease>", self.update_char_count)
        
        # Action buttons
        action_frame = ttk.Frame(output_frame)
        action_frame.pack(fill=tk.X, pady=(10, 0))
        
        ttk.Button(action_frame, text="Post with All Accounts", 
                  command=self.post_tweet_all_accounts).pack(side=tk.LEFT, padx=5)
        ttk.Button(action_frame, text="Copy to Clipboard", 
                  command=self.copy_tweet_to_clipboard).pack(side=tk.LEFT, padx=5)
        ttk.Button(action_frame, text="Clear", 
                  command=lambda: self.tweet_text.delete(1.0, tk.END)).pack(side=tk.LEFT, padx=5)
    
    def create_generate_replies_tab(self):
        """Create reply generation tab"""
        replies_frame = ttk.Frame(self.notebook)
        self.notebook.add(replies_frame, text="Generate Replies")
        
        # Header
        ttk.Label(replies_frame, text="Generate Comments for Tweets", 
                 font=("Arial", 12, "bold")).pack(padx=10, pady=10)
        
        # Tweet link frame
        link_frame = ttk.LabelFrame(replies_frame, text="Twitter Post Link", padding=10)
        link_frame.pack(fill=tk.X, padx=10, pady=10)
        
        ttk.Label(link_frame, text="Paste Twitter Post Link:").pack(anchor=tk.W)
        ttk.Label(link_frame, text="Example: https://twitter.com/username/status/1234567890", 
                 foreground="gray").pack(anchor=tk.W, pady=(0, 5))
        
        self.link_entry = ttk.Entry(link_frame, width=70)
        self.link_entry.pack(anchor=tk.W, pady=(0, 10))
        
        link_button_frame = ttk.Frame(link_frame)
        link_button_frame.pack(fill=tk.X, pady=5)
        
        ttk.Button(link_button_frame, text="Load Tweet from Link", 
                  command=self.load_tweet_from_link).pack(side=tk.LEFT, padx=5)
        
        # Alternative search frame
        search_frame = ttk.LabelFrame(replies_frame, text="OR Search for Tweets", padding=10)
        search_frame.pack(fill=tk.X, padx=10, pady=10)
        
        ttk.Label(search_frame, text="Search Query:").pack(anchor=tk.W)
        self.search_entry = ttk.Entry(search_frame, width=50)
        self.search_entry.pack(anchor=tk.W, pady=(0, 10))
        
        ttk.Button(search_frame, text="Search Tweets", 
                  command=self.search_tweets).pack(pady=5)
        
        # Results frame
        results_frame = ttk.LabelFrame(replies_frame, text="Tweet", padding=10)
        results_frame.pack(fill=tk.BOTH, expand=True, padx=10, pady=10)
        
        self.tweet_display = scrolledtext.ScrolledText(results_frame, height=4, width=80)
        self.tweet_display.pack(fill=tk.BOTH, expand=True, pady=(0, 10))
        
        self.results_tree = ttk.Treeview(results_frame, height=4, columns=("Author", "Engagement"))
        self.results_tree.column("#0", width=300, anchor=tk.W)
        self.results_tree.column("Author", width=100, anchor=tk.W)
        self.results_tree.column("Engagement", width=150, anchor=tk.W)
        
        self.results_tree.heading("#0", text="Search Results", anchor=tk.W)
        self.results_tree.heading("Author", text="Author", anchor=tk.W)
        self.results_tree.heading("Engagement", text="Engagement", anchor=tk.W)
        
        scrollbar = ttk.Scrollbar(results_frame, orient=tk.VERTICAL, command=self.results_tree.yview)
        self.results_tree.configure(yscroll=scrollbar.set)
        
        self.results_tree.pack(side=tk.LEFT, fill=tk.BOTH, expand=True)
        scrollbar.pack(side=tk.RIGHT, fill=tk.Y)
        
        # Generation frame
        gen_frame = ttk.LabelFrame(replies_frame, text="Generate Comments (One per Account)", padding=10)
        gen_frame.pack(fill=tk.X, padx=10, pady=10)
        
        ttk.Button(gen_frame, text="Generate Comments for Each Account", 
                  command=self.generate_comments_per_account).pack(pady=5)
        
        # Comments display with account assignment
        self.comments_text = scrolledtext.ScrolledText(gen_frame, height=8, width=80)
        self.comments_text.pack(fill=tk.BOTH, expand=True, pady=10)
        
        ttk.Button(gen_frame, text="Post All Comments", 
                  command=self.post_all_comments).pack(pady=5)
        
        # Store current tweet
        self.current_tweet = None
    
    def create_settings_tab(self):
        """Create settings tab"""
        settings_frame = ttk.Frame(self.notebook)
        self.notebook.add(settings_frame, text="Settings")
        
        # Title
        ttk.Label(settings_frame, text="Application Settings", 
                 font=("Arial", 12, "bold")).pack(padx=10, pady=10)
        
        # AI Settings
        ai_frame = ttk.LabelFrame(settings_frame, text="AI Settings", padding=10)
        ai_frame.pack(fill=tk.X, padx=10, pady=10)
        
        ttk.Label(ai_frame, text="OpenAI API Key:").pack(anchor=tk.W)
        self.api_key_entry = ttk.Entry(ai_frame, width=50, show="*")
        self.api_key_entry.pack(anchor=tk.W, pady=(0, 10))
        
        ttk.Label(ai_frame, text="Model:").pack(anchor=tk.W)
        self.model_var = tk.StringVar(value=Config.AI_MODEL)
        model_combo = ttk.Combobox(ai_frame, textvariable=self.model_var,
                                  values=["gpt-3.5-turbo", "gpt-4"])
        model_combo.pack(anchor=tk.W, pady=(0, 10))
        
        ttk.Label(ai_frame, text="Temperature (0.0-1.0):").pack(anchor=tk.W)
        self.temp_var = tk.StringVar(value=str(Config.TEMPERATURE))
        temp_spin = ttk.Spinbox(ai_frame, from_=0.0, to=1.0, textvariable=self.temp_var, increment=0.1)
        temp_spin.pack(anchor=tk.W, pady=(0, 10))
        
        ttk.Button(ai_frame, text="Save Settings", 
                  command=self.save_settings).pack(pady=10)
        
        # Info
        info_frame = ttk.LabelFrame(settings_frame, text="Information", padding=10)
        info_frame.pack(fill=tk.BOTH, expand=True, padx=10, pady=10)
        
        info_text = """
Twitter AI Agent v1.0

Features:
- Manage multiple Twitter accounts
- Generate AI-powered tweets
- Create intelligent replies and comments
- Batch post across accounts
- Easy credential management

Setup Instructions:
1. Get Twitter API credentials from developer.twitter.com
2. Get OpenAI API key from platform.openai.com
3. Add your accounts in the Accounts tab
4. Configure API key in Settings
5. Start generating and posting!

Support:
For issues, check the README.md file or documentation.
"""
        info_label = ttk.Label(info_frame, text=info_text, justify=tk.LEFT)
        info_label.pack(fill=tk.BOTH, expand=True)
    
    def add_account(self):
        """Open add account dialog"""
        window = AddAccountWindow(self, self.account_manager)
        self.wait_window(window)
        self.update_account_list()
    
    def update_account_list(self):
        """Update accounts list display"""
        # Clear existing items
        for item in self.accounts_tree.get_children():
            self.accounts_tree.delete(item)
        
        # Add accounts
        accounts = self.account_manager.get_all_accounts()
        for account in accounts:
            status = "Active" if account.is_active else "Inactive"
            self.accounts_tree.insert("", tk.END, 
                                     values=(account.username, status, "Delete (Press Del)"))
    
    def delete_selected_account(self, event=None):
        """Delete selected account"""
        selection = self.accounts_tree.selection()
        if not selection:
            messagebox.showwarning("Warning", "Please select an account to delete")
            return
        
        item = selection[0]
        values = self.accounts_tree.item(item, 'values')
        username = values[0]
        
        if messagebox.askyesno("Confirm", f"Delete account {username}?"):
            # Find account by username
            for acc_id, account in self.account_manager.accounts.items():
                if account.username == username:
                    self.account_manager.remove_account(acc_id)
                    self.update_account_list()
                    messagebox.showinfo("Success", f"Account {username} deleted")
                    break
    
    def generate_tweet(self):
        """Generate a tweet using AI"""
        topic = self.topic_entry.get().strip()
        if not topic:
            messagebox.showwarning("Warning", "Please enter a topic")
            return
        
        tone = self.tone_var.get()
        
        self.tweet_text.delete(1.0, tk.END)
        self.tweet_text.insert(tk.END, "Generating tweet...")
        self.update()
        
        def generate():
            try:
                tweet = self.ai_generator.generate_tweet(topic, tone)
                self.tweet_text.delete(1.0, tk.END)
                if tweet:
                    self.tweet_text.insert(tk.END, tweet)
                    self.update_char_count()
                else:
                    self.tweet_text.insert(tk.END, "Failed to generate tweet. Check API key.")
            except Exception as e:
                self.tweet_text.delete(1.0, tk.END)
                self.tweet_text.insert(tk.END, f"Error: {str(e)}")
        
        thread = threading.Thread(target=generate, daemon=True)
        thread.start()
    
    def update_char_count(self, event=None):
        """Update character count"""
        text = self.tweet_text.get(1.0, tk.END).strip()
        count = len(text)
        color = "red" if count > 280 else "black"
        self.char_count_label.config(text=f"Characters: {count}/280", foreground=color)
    
    def post_tweet_all_accounts(self):
        """Post tweet to all active accounts"""
        tweet_text = self.tweet_text.get(1.0, tk.END).strip()
        
        if not tweet_text:
            messagebox.showwarning("Warning", "Please generate or enter a tweet")
            return
        
        if len(tweet_text) > 280:
            messagebox.showerror("Error", "Tweet exceeds 280 characters")
            return
        
        accounts = self.account_manager.get_active_accounts()
        if not accounts:
            messagebox.showwarning("Warning", "No active accounts found")
            return
        
        def post():
            success_count = 0
            for account in accounts:
                try:
                    twitter_api = TwitterAPI(account.api_key, account.api_secret,
                                           account.access_token, account.access_token_secret,
                                           account.bearer_token)
                    if twitter_api.post_tweet(tweet_text):
                        success_count += 1
                except Exception as e:
                    print(f"Error posting with {account.username}: {e}")
            
            messagebox.showinfo("Complete", f"Posted to {success_count}/{len(accounts)} accounts")
        
        thread = threading.Thread(target=post, daemon=True)
        thread.start()
    
    def copy_tweet_to_clipboard(self):
        """Copy tweet to clipboard"""
        tweet_text = self.tweet_text.get(1.0, tk.END).strip()
        if tweet_text:
            self.clipboard_clear()
            self.clipboard_append(tweet_text)
            messagebox.showinfo("Success", "Tweet copied to clipboard")
    
    def search_tweets(self):
        """Search for tweets"""
        query = self.search_entry.get().strip()
        if not query:
            messagebox.showwarning("Warning", "Please enter a search query")
            return
        
        # Clear existing results
        for item in self.results_tree.get_children():
            self.results_tree.delete(item)
        
        self.results_tree.insert("", tk.END, values=("Searching...", "", ""))
        self.update()
        
        def search():
            try:
                accounts = self.account_manager.get_active_accounts()
                if not accounts:
                    messagebox.showwarning("Warning", "No active accounts found")
                    return
                
                twitter_api = TwitterAPI(accounts[0].api_key, accounts[0].api_secret,
                                        accounts[0].access_token, accounts[0].access_token_secret,
                                        accounts[0].bearer_token)
                
                tweets = twitter_api.search_tweets(query, max_results=10)
                
                # Clear and show results
                for item in self.results_tree.get_children():
                    self.results_tree.delete(item)
                
                for tweet in tweets:
                    engagement = f"❤️ {tweet.like_count} 🔄 {tweet.retweet_count}"
                    self.results_tree.insert("", tk.END, 
                                            values=(tweet.text, tweet.author, engagement),
                                            tags=(tweet.id,))
                
                if not tweets:
                    self.results_tree.insert("", tk.END, values=("No tweets found", "", ""))
            
            except Exception as e:
                messagebox.showerror("Error", f"Error searching tweets: {str(e)}")
        
        thread = threading.Thread(target=search, daemon=True)
        thread.start()
    
    def generate_comments(self):
        """Generate comments for selected tweet"""
        selection = self.results_tree.selection()
        if not selection:
            messagebox.showwarning("Warning", "Please select a tweet")
            return
        
        item = selection[0]
        values = self.results_tree.item(item, 'values')
        tweet_text = values[0]
        
        accounts = self.account_manager.get_active_accounts()
        if not accounts:
            messagebox.showwarning("Warning", "No active accounts found")
            return
        
        self.comments_text.delete(1.0, tk.END)
        self.comments_text.insert(tk.END, "Generating comments...")
        self.update()
        
        def generate():
            try:
                comments = self.ai_generator.generate_multiple_comments(tweet_text, len(accounts))
                
                self.comments_text.delete(1.0, tk.END)
                for i, (account, comment) in enumerate(zip(accounts, comments)):
                    self.comments_text.insert(tk.END, f"Account: @{account.username}\n")
                    self.comments_text.insert(tk.END, f"Comment: {comment['content']}\n")
                    self.comments_text.insert(tk.END, "-" * 60 + "\n\n")
            
            except Exception as e:
                self.comments_text.delete(1.0, tk.END)
                self.comments_text.insert(tk.END, f"Error: {str(e)}")
        
        thread = threading.Thread(target=generate, daemon=True)
        thread.start()
    
    def load_tweet_from_link(self):
        """Load a tweet using the Twitter post link"""
        link = self.link_entry.get().strip()
        
        if not link:
            messagebox.showwarning("Warning", "Please paste a Twitter post link")
            return
        
        if not validate_twitter_link(link):
            messagebox.showerror("Error", "Invalid Twitter link format.\nExample: https://twitter.com/username/status/1234567890")
            return
        
        self.tweet_display.delete(1.0, tk.END)
        self.tweet_display.insert(tk.END, "Loading tweet...")
        self.update()
        
        def load():
            try:
                tweet_id = extract_tweet_id_from_url(link)
                if not tweet_id:
                    self.tweet_display.delete(1.0, tk.END)
                    self.tweet_display.insert(tk.END, "Error: Could not extract tweet ID from link")
                    return
                
                accounts = self.account_manager.get_active_accounts()
                if not accounts:
                    messagebox.showwarning("Warning", "No active accounts found")
                    return
                
                twitter_api = TwitterAPI(accounts[0].api_key, accounts[0].api_secret,
                                        accounts[0].access_token, accounts[0].access_token_secret,
                                        accounts[0].bearer_token)
                
                tweet = twitter_api.get_tweet_by_id(tweet_id)
                
                if not tweet:
                    self.tweet_display.delete(1.0, tk.END)
                    self.tweet_display.insert(tk.END, "Error: Could not load tweet. Check the link and try again.")
                    return
                
                self.current_tweet = tweet
                
                # Display tweet
                self.tweet_display.delete(1.0, tk.END)
                self.tweet_display.insert(tk.END, f"@{tweet.author}\n")
                self.tweet_display.insert(tk.END, f"{tweet.text}\n\n")
                self.tweet_display.insert(tk.END, f"❤️ {tweet.like_count} | 🔄 {tweet.retweet_count}")
                
                messagebox.showinfo("Success", "Tweet loaded successfully!")
            
            except Exception as e:
                self.tweet_display.delete(1.0, tk.END)
                self.tweet_display.insert(tk.END, f"Error: {str(e)}")
        
        thread = threading.Thread(target=load, daemon=True)
        thread.start()
    
    def generate_comments_per_account(self):
        """Generate unique comment for each Twitter account"""
        if not self.current_tweet:
            messagebox.showwarning("Warning", "Please load a tweet first (using link or search)")
            return
        
        accounts = self.account_manager.get_active_accounts()
        if not accounts:
            messagebox.showwarning("Warning", "No active accounts found")
            return
        
        self.comments_text.delete(1.0, tk.END)
        self.comments_text.insert(tk.END, "Generating comments for each account...")
        self.update()
        
        def generate():
            try:
                # Generate unique comments for each account
                account_comments = self.ai_generator.generate_comments_for_accounts(
                    self.current_tweet.text, accounts
                )
                
                self.comments_text.delete(1.0, tk.END)
                
                if not account_comments:
                    self.comments_text.insert(tk.END, "Failed to generate comments. Check your API key.")
                    return
                
                # Store comments for posting
                self.pending_comments = {}
                
                self.comments_text.insert(tk.END, f"Tweet by @{self.current_tweet.author}:\n")
                self.comments_text.insert(tk.END, f"{self.current_tweet.text}\n\n")
                self.comments_text.insert(tk.END, "="*70 + "\n\n")
                
                for i, (account_id, comment_data) in enumerate(account_comments.items(), 1):
                    username = comment_data['username']
                    style = comment_data['style']
                    content = comment_data['content']
                    
                    self.comments_text.insert(tk.END, f"{i}. Account: @{username}\n")
                    self.comments_text.insert(tk.END, f"   Style: {style.capitalize()}\n")
                    self.comments_text.insert(tk.END, f"   Comment: {content}\n")
                    self.comments_text.insert(tk.END, "-"*70 + "\n\n")
                    
                    self.pending_comments[account_id] = {
                        'username': username,
                        'content': content
                    }
                
                self.comments_text.insert(tk.END, f"✓ Generated {len(account_comments)} unique comments\n")
                self.comments_text.insert(tk.END, "Ready to post!")
            
            except Exception as e:
                self.comments_text.delete(1.0, tk.END)
                self.comments_text.insert(tk.END, f"Error: {str(e)}")
        
        thread = threading.Thread(target=generate, daemon=True)
        thread.start()
    
    def post_all_comments(self):
        """Post all generated comments to their assigned accounts"""
        if not self.current_tweet:
            messagebox.showwarning("Warning", "Please load a tweet first")
            return
        
        if not hasattr(self, 'pending_comments') or not self.pending_comments:
            messagebox.showwarning("Warning", "Please generate comments first")
            return
        
        tweet_id = self.current_tweet.id
        
        def post():
            success_count = 0
            failed_count = 0
            
            for account_id, comment_data in self.pending_comments.items():
                try:
                    account = self.account_manager.get_account(account_id)
                    if not account:
                        failed_count += 1
                        continue
                    
                    twitter_api = TwitterAPI(account.api_key, account.api_secret,
                                           account.access_token, account.access_token_secret,
                                           account.bearer_token)
                    
                    # Post the comment as a reply
                    if twitter_api.post_reply(tweet_id, comment_data['content']):
                        success_count += 1
                        print(f"✓ Posted comment from @{account.username}")
                    else:
                        failed_count += 1
                        print(f"✗ Failed to post from @{account.username}")
                
                except Exception as e:
                    failed_count += 1
                    print(f"Error posting with @{comment_data['username']}: {e}")
            
            total = len(self.pending_comments)
            messagebox.showinfo("Complete", 
                              f"Posted {success_count}/{total} comments\n"
                              f"Success: {success_count} | Failed: {failed_count}")
        
        thread = threading.Thread(target=post, daemon=True)
        thread.start()
    
    def save_settings(self):
        """Save application settings"""
        api_key = self.api_key_entry.get().strip()
        if api_key:
            self.ai_generator = AIContentGenerator(api_key)
            messagebox.showinfo("Success", "Settings saved successfully")
        else:
            messagebox.showwarning("Warning", "Please enter an OpenAI API key")


if __name__ == "__main__":
    app = MainWindow()
    app.mainloop()
