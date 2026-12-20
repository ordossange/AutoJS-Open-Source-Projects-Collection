import requests
import time
import random
import re
import json
import os
import shutil
import datetime
from urllib.parse import urlparse
from bs4 import BeautifulSoup
from selenium import webdriver
from selenium.webdriver.chrome.options import Options
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.common.exceptions import TimeoutException, NoSuchElementException

class TwitterScraper:
    def __init__(self, headless=True, cookie_file=None):
        """
        初始化Twitter爬虫
        :param headless: 是否使用无头模式（不显示浏览器窗口）
        :param cookie_file: 可选的cookie文件路径，用于登录Twitter账号
        """
        self.base_url = "https://twitter.com/"
        self.options = Options()
        if headless:
            self.options.add_argument('--headless')
        self.options.add_argument('--no-sandbox')
        self.options.add_argument('--disable-dev-shm-usage')
        self.options.add_argument('--disable-gpu')
        self.options.add_argument('--lang=en')
        # 添加随机User-Agent
        user_agent = 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36'
        self.options.add_argument(f'user-agent={user_agent}')
        
        # 加载cookie（如果提供了cookie文件）
        self.cookies = None
        if cookie_file:
            self.cookies = self.load_cookies_from_file(cookie_file)
        
    def get_driver(self, cookies=None):
        """
        获取WebDriver实例
        :param cookies: 可选的cookie列表，用于登录Twitter账号
        :return: WebDriver实例
        """
        driver = webdriver.Chrome(options=self.options)
        
        # 如果提供了cookies，则加载它们以实现登录
        if cookies:
            # 首先访问Twitter域名，然后才能设置cookie
            driver.get("https://twitter.com")
            # 等待页面加载
            time.sleep(2)
            
            # 添加所有cookie
            for cookie in cookies:
                try:
                    driver.add_cookie(cookie)
                except Exception as e:
                    print(f"添加cookie时出错: {str(e)}")
            
            # 刷新页面以应用cookie
            driver.refresh()
            print("已加载cookie并刷新页面")
            
            # 验证登录状态
            if self.is_logged_in(driver):
                print("成功通过cookie登录Twitter")
            else:
                print("警告: 通过cookie登录可能失败，将以未登录状态继续")
        
        return driver
    
    def determine_tweet_type(self, tweet_element):        
        """
        确定推文类型：普通、回复、转发或媒体
        :param tweet_element: 推文元素
        :return: 推文类型字符串
        """
        tweet_type = "normal"  # 默认为普通推文
        
        try:
            # 检查是否为回复推文
            reply_to = tweet_element.find_elements(By.CSS_SELECTOR, 'div[data-testid="reply"]')
            if reply_to and len(reply_to) > 0:
                tweet_type = "reply"
                
            # 检查是否为转发推文 - 增强版识别逻辑
            # 方法1：检查socialContext元素
            retweet = tweet_element.find_elements(By.CSS_SELECTOR, 'div[data-testid="socialContext"]')
            if retweet and len(retweet) > 0:
                context_text = retweet[0].text.lower()
                if any(keyword in context_text for keyword in ["retweeted", "转发", "reposted", "retweet"]):
                    tweet_type = "retweet"
                    
            # 方法2：检查是否有引用推文的标记
            if tweet_type != "retweet":
                quote_tweet = tweet_element.find_elements(By.CSS_SELECTOR, 'div[data-testid="QuoteTweet"], div[data-testid="quoteTweet"]')
                if quote_tweet and len(quote_tweet) > 0:
                    tweet_type = "retweet"
            
            # 方法3：检查是否有转发图标
            if tweet_type != "retweet":
                retweet_icon = tweet_element.find_elements(By.CSS_SELECTOR, 'svg[aria-label*="Retweet"], svg[aria-label*="转发"]')
                if retweet_icon and len(retweet_icon) > 0:
                    tweet_type = "retweet"
                
            # 检查是否包含媒体（图片或视频）
            media = tweet_element.find_elements(By.CSS_SELECTOR, 'div[data-testid="tweetPhoto"], div[data-testid="videoPlayer"]')
            if media and len(media) > 0:
                tweet_type = "media"
                
        except Exception as e:
            print(f"确定推文类型时出错: {str(e)}")
            
        return tweet_type
    
    def download_media(self, tweet_element, save_dir):
        """
        下载推文中的媒体文件（图片和视频）
        注意：该功能已被禁用，不再下载媒体文件
        :param tweet_element: 推文元素
        :param save_dir: 保存目录
        :return: 空列表（不再下载媒体文件）
        """
        print("媒体下载功能已禁用，不再下载图片和视频")
        return []
        
    def capture_tweet_screenshot(self, driver, tweet_element, save_dir):
        """
        捕获推文的截图并保存到指定目录
        :param driver: WebDriver实例
        :param tweet_element: 推文元素
        :param save_dir: 保存目录
        :return: 截图文件路径
        """
        try:
            # 确保元素在视图中可见
            driver.execute_script("arguments[0].scrollIntoView(true);", tweet_element)
            # 等待一小段时间确保元素完全加载和渲染
            import time
            time.sleep(1)
            
            # 保存截图
            screenshot_path = os.path.join(save_dir, "tweet_screenshot.png")
            tweet_element.screenshot(screenshot_path)
            print(f"已保存推文截图到: {screenshot_path}")
            return screenshot_path
        except Exception as e:
            print(f"捕获推文截图时出错: {str(e)}")
            return None
    
    def create_tweet_directory(self, username, tweet_data):
        """
        为推文创建目录结构
        :param username: 用户名
        :param tweet_data: 推文数据
        :return: 推文保存目录路径
        """
        # 创建用户目录
        user_dir = os.path.join(os.getcwd(), username)
        if not os.path.exists(user_dir):
            os.makedirs(user_dir)
            
        # 使用时间戳创建一级目录
        timestamp = datetime.datetime.fromisoformat(tweet_data['time'].replace('Z', '+00:00')).strftime('%Y%m%d_%H%M%S')
        timestamp_dir = os.path.join(user_dir, f"{timestamp}_{tweet_data['id']}")
        if not os.path.exists(timestamp_dir):
            os.makedirs(timestamp_dir)
            
        # 创建推文类型作为二级目录
        tweet_dir = os.path.join(timestamp_dir, tweet_data['type'])
        if not os.path.exists(tweet_dir):
            os.makedirs(tweet_dir)
            
        return tweet_dir
    
    def save_tweet_data(self, tweet_data, save_dir):
        """
        保存推文数据到JSON文件
        :param tweet_data: 推文数据
        :param save_dir: 保存目录
        """
        json_file = os.path.join(save_dir, "tweet_data.json")
        with open(json_file, 'w', encoding='utf-8') as f:
            json.dump(tweet_data, f, ensure_ascii=False, indent=4)
        print(f"已保存推文数据到: {json_file}")
        
    def is_logged_in(self, driver):
        """
        检查是否已登录Twitter
        :param driver: WebDriver实例
        :return: 是否已登录
        """
        try:
            # 尝试查找登录状态的元素，如个人资料图标或导航栏中的特定元素
            # 这些选择器可能需要根据Twitter界面的变化进行调整
            logged_in_indicators = [
                'a[data-testid="AppTabBar_Profile_Link"]',  # 个人资料链接
                'a[aria-label*="Profile"]',  # 个人资料按钮
                'div[data-testid="SideNav_AccountSwitcher_Button"]',  # 账号切换按钮
                'a[href="/home"]'  # 首页链接（登录后可见）
            ]
            
            for indicator in logged_in_indicators:
                elements = driver.find_elements(By.CSS_SELECTOR, indicator)
                if elements and len(elements) > 0:
                    return True
            
            # 检查是否存在登录按钮（未登录状态）
            login_buttons = driver.find_elements(By.CSS_SELECTOR, 'a[data-testid="login"], a[href="/login"]')
            if login_buttons and len(login_buttons) > 0:
                return False
                
            return False  # 如果没有找到明确的指标，默认为未登录
            
        except Exception as e:
            print(f"检查登录状态时出错: {str(e)}")
            return False  # 出错时默认为未登录
            
    def load_cookies_from_file(self, cookie_file):
        """
        从文件加载Twitter的cookie
        :param cookie_file: cookie文件路径（JSON格式）
        :return: cookie列表或None（如果加载失败）
        """
        try:
            if not os.path.exists(cookie_file):
                print(f"Cookie文件不存在: {cookie_file}")
                return None
                
            with open(cookie_file, 'r', encoding='utf-8') as f:
                cookies = json.load(f)
                
            if not cookies or not isinstance(cookies, list):
                print(f"Cookie文件格式不正确: {cookie_file}")
                return None
                
            print(f"已从文件加载 {len(cookies)} 个cookie: {cookie_file}")
            return cookies
            
        except Exception as e:
            print(f"加载cookie文件时出错: {str(e)}")
            return None
    
    def scrape_user_tweets(self, username, max_tweets=10):
        """
        抓取指定用户的推文
        :param username: Twitter用户名（不包含@符号）
        :param max_tweets: 最大抓取推文数量
        :return: 包含推文信息的列表
        """
        # 使用cookie登录（如果有）
        driver = self.get_driver(cookies=self.cookies)
        tweets = []
        
        try:
            # 访问用户主页
            user_url = f"{self.base_url}{username}"
            print(f"正在访问: {user_url}")
            driver.get(user_url)
            
            # 等待页面加载
            wait = WebDriverWait(driver, 20)
            wait.until(EC.presence_of_element_located((By.CSS_SELECTOR, 'article[data-testid="tweet"]')))
            
            # 先尝试获取页面顶部的推文（最新的）
            print("正在获取最新推文...")
            
            # 确保页面完全加载
            time.sleep(5)
            
            # 滚动页面以加载更多推文
            last_height = driver.execute_script("return document.body.scrollHeight")
            tweet_count = 0
            consecutive_no_new_tweets = 0  # 连续没有新推文的次数
            max_consecutive_no_new_tweets = 3  # 最大连续没有新推文的次数
            
            while tweet_count < max_tweets and consecutive_no_new_tweets < max_consecutive_no_new_tweets:
                # 滚动到页面底部
                driver.execute_script("window.scrollTo(0, document.body.scrollHeight);")
                
                # 等待页面加载
                time.sleep(random.uniform(1.5, 3))
                
                # 计算新的滚动高度并与上一个滚动高度进行比较
                new_height = driver.execute_script("return document.body.scrollHeight")
                if new_height == last_height:
                    # 如果高度没有变化，增加连续没有新推文的计数
                    consecutive_no_new_tweets += 1
                    print(f"没有加载新内容，尝试再次滚动 ({consecutive_no_new_tweets}/{max_consecutive_no_new_tweets})")
                else:
                    # 如果高度有变化，重置连续没有新推文的计数
                    consecutive_no_new_tweets = 0
                last_height = new_height
                
                # 提取推文
                tweet_elements = driver.find_elements(By.CSS_SELECTOR, 'article[data-testid="tweet"]')
                
                # 打印找到的推文数量
                print(f"找到 {len(tweet_elements)} 条推文，当前已处理 {tweet_count} 条")
                
                for tweet_element in tweet_elements[tweet_count:]:
                    try:
                        # 提取推文内容
                        tweet_text_element = tweet_element.find_element(By.CSS_SELECTOR, 'div[data-testid="tweetText"]')
                        tweet_text = tweet_text_element.text
                        
                        # 提取推文时间
                        time_element = tweet_element.find_element(By.CSS_SELECTOR, 'time')
                        tweet_time = time_element.get_attribute('datetime')
                        
                        # 提取推文ID
                        tweet_link = tweet_element.find_element(By.CSS_SELECTOR, 'a[href*="/status/"]')
                        tweet_url = tweet_link.get_attribute('href')
                        tweet_id = re.search(r'/status/(\d+)', tweet_url).group(1)
                        
                        # 提取互动数据（点赞、转发、评论）
                        stats = {}
                        try:
                            reply_element = tweet_element.find_element(By.CSS_SELECTOR, 'div[data-testid="reply"]')
                            reply_count = reply_element.text
                            stats['replies'] = reply_count if reply_count else '0'
                        except NoSuchElementException:
                            stats['replies'] = '0'
                            
                        try:
                            retweet_element = tweet_element.find_element(By.CSS_SELECTOR, 'div[data-testid="retweet"]')
                            retweet_count = retweet_element.text
                            stats['retweets'] = retweet_count if retweet_count else '0'
                        except NoSuchElementException:
                            stats['retweets'] = '0'
                            
                        try:
                            like_element = tweet_element.find_element(By.CSS_SELECTOR, 'div[data-testid="like"]')
                            like_count = like_element.text
                            stats['likes'] = like_count if like_count else '0'
                        except NoSuchElementException:
                            stats['likes'] = '0'
                        
                        # 确定推文类型
                        tweet_type = self.determine_tweet_type(tweet_element)
                        
                        tweet_data = {
                            'id': tweet_id,
                            'text': tweet_text,
                            'time': tweet_time,
                            'url': tweet_url,
                            'stats': stats,
                            'type': tweet_type
                        }
                        
                        # 创建推文目录结构
                        tweet_dir = self.create_tweet_directory(username, tweet_data)
                        
                        # 保存推文数据
                        self.save_tweet_data(tweet_data, tweet_dir)
                        
                        # 捕获推文截图
                        screenshot_path = self.capture_tweet_screenshot(driver, tweet_element, tweet_dir)
                        if screenshot_path:
                            tweet_data['screenshot'] = screenshot_path
                        
                        # 如果是媒体推文，下载媒体文件
                        if tweet_type == "media":
                            media_files = self.download_media(tweet_element, tweet_dir)
                            tweet_data['media_files'] = media_files
                        
                        tweets.append(tweet_data)
                        tweet_count += 1
                        
                        if tweet_count >= max_tweets:
                            break
                            
                    except Exception as e:
                        print(f"提取推文时出错: {str(e)}")
                        continue
                        
        except Exception as e:
            print(f"抓取过程中出错: {str(e)}")
        finally:
            driver.quit()
            
        return tweets
    
    def save_tweets_to_json(self, tweets, filename):
        """
        将推文保存为JSON文件
        :param tweets: 推文列表
        :param filename: 文件名
        """
        with open(filename, 'w', encoding='utf-8') as f:
            json.dump(tweets, f, ensure_ascii=False, indent=4)
        print(f"已将{len(tweets)}条推文保存到 {filename}")
        
    def organize_tweets_by_type(self, tweets, username):
        """
        按类型组织推文
        :param tweets: 推文列表
        :param username: 用户名
        :return: 按类型组织的推文字典
        """
        organized_tweets = {
            "normal": [],
            "reply": [],
            "retweet": [],
            "media": []
        }
        
        for tweet in tweets:
            tweet_type = tweet.get('type', 'normal')
            organized_tweets[tweet_type].append(tweet)
            
        # 保存按类型组织的推文统计信息
        stats_file = os.path.join(os.getcwd(), username, "tweet_stats.json")
        stats = {
            "total": len(tweets),
            "normal": len(organized_tweets["normal"]),
            "reply": len(organized_tweets["reply"]),
            "retweet": len(organized_tweets["retweet"]),
            "media": len(organized_tweets["media"])
        }
        
        with open(stats_file, 'w', encoding='utf-8') as f:
            json.dump(stats, f, ensure_ascii=False, indent=4)
        print(f"已保存推文统计信息到 {stats_file}")
        
        return organized_tweets

# 使用示例
def main():
    username = input("请输入要抓取的Twitter用户名（不包含@符号）: ")
    max_tweets = int(input("请输入要抓取的最大推文数量: "))
    headless = input("是否使用无头模式（y/n，默认y）: ").lower() != 'n'
    
    print(f"开始抓取用户 {username} 的推文，最大数量: {max_tweets}")
    print(f"无头模式: {'开启' if headless else '关闭'}")
    
    scraper = TwitterScraper(headless=headless)
    tweets = scraper.scrape_user_tweets(username, max_tweets)
    
    if tweets:
        # 保存所有推文到JSON文件
        output_file = f"{username}_tweets.json"
        scraper.save_tweets_to_json(tweets, output_file)
        
        # 按类型组织推文
        organized_tweets = scraper.organize_tweets_by_type(tweets, username)
        
        # 打印统计信息
        print("\n推文抓取完成，统计信息:")
        print(f"总推文数: {len(tweets)}")
        print(f"普通推文: {len(organized_tweets['normal'])}")
        print(f"回复推文: {len(organized_tweets['reply'])}")
        print(f"转发推文: {len(organized_tweets['retweet'])}")
        print(f"媒体推文: {len(organized_tweets['media'])}")
        print(f"\n推文已保存到用户目录: {os.path.join(os.getcwd(), username)}")
    else:
        print("未抓取到任何推文")

if __name__ == "__main__":
    main()