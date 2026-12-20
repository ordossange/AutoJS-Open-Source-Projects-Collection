from browser_manager import BrowserManager
from tweet_parser import TweetParser
from media_downloader import MediaDownloader
from file_manager import FileManager
import os
from selenium.webdriver.common.by import By

class TwitterScraper:
    def __init__(self, headless=True):
        """
        初始化Twitter爬虫
        :param headless: 是否使用无头模式（不显示浏览器窗口）
        """
        self.base_url = "https://twitter.com/"
        self.browser_manager = BrowserManager(headless)
        self.tweet_parser = TweetParser()
        self.media_downloader = MediaDownloader()
        self.file_manager = FileManager()
    
    def scrape_user_tweets(self, username, max_tweets=10, max_retries=3):
        """
        抓取指定用户的推文，带重试机制
        :param username: Twitter用户名（不包含@符号）
        :param max_tweets: 最大抓取推文数量
        :param max_retries: 最大重试次数
        :return: 包含推文信息的列表
        """
        tweets = []
        retry_count = 0
        
        while retry_count < max_retries:
            driver = None
            try:
                # 获取WebDriver实例
                driver = self.browser_manager.get_driver()
                
                # 访问用户主页
                user_url = f"{self.base_url}{username}"
                print(f"正在访问: {user_url} (尝试 {retry_count + 1}/{max_retries})")
                
                # 使用安全加载页面方法
                if not self.browser_manager.load_page_safely(driver, user_url, max_retries=3):
                    print(f"无法加载页面，正在重试整个抓取过程")
                    if driver:
                        driver.quit()
                    retry_count += 1
                    continue
                
                # 等待页面加载，使用改进的等待方法
                tweet_element = self.browser_manager.wait_for_element(driver, 'article[data-testid="tweet"]')
                if not tweet_element:
                    print("无法找到推文元素，可能是页面结构变化或加载失败")
                    if driver:
                        driver.quit()
                    retry_count += 1
                    continue
                
                # 滚动页面以加载更多推文
                tweet_count = 0
                consecutive_failures = 0  # 连续失败计数
                max_consecutive_failures = 3  # 最大连续失败次数
                
                while tweet_count < max_tweets:
                    # 滚动到页面底部，使用改进的滚动方法
                    if self.browser_manager.scroll_page(driver, pause_time=3):
                        print("已到达页面底部或无法继续滚动")
                        break
                    
                    # 提取推文，使用try-except包装
                    try:
                        tweet_elements = driver.find_elements(By.CSS_SELECTOR, 'article[data-testid="tweet"]')
                        
                        # 如果没有找到任何推文，增加连续失败计数
                        if not tweet_elements or len(tweet_elements) == 0:
                            consecutive_failures += 1
                            print(f"未找到推文元素，连续失败: {consecutive_failures}/{max_consecutive_failures}")
                            if consecutive_failures >= max_consecutive_failures:
                                print("连续多次未找到推文，停止抓取")
                                break
                            # 等待一段时间后继续
                            import time
                            time.sleep(3)
                            continue
                        else:
                            # 找到推文，重置连续失败计数
                            consecutive_failures = 0
                        
                        # 处理找到的推文
                        new_tweets_found = False
                        for tweet_element in tweet_elements[tweet_count:]:
                            try:
                                # 使用改进的推文解析方法
                                tweet_data = self.tweet_parser.extract_tweet_data(tweet_element)
                                if tweet_data:
                                    # 创建推文目录结构
                                    tweet_dir = self.file_manager.create_tweet_directory(username, tweet_data)
                                    
                                    # 保存推文数据
                                    self.file_manager.save_tweet_data(tweet_data, tweet_dir)
                                    
                                    # 捕获推文截图
                                    screenshot_path = self.media_downloader.capture_screenshot(driver, tweet_element, tweet_dir)
                                    if screenshot_path:
                                        tweet_data['screenshot'] = screenshot_path
                                    
                                    # 媒体下载功能已禁用
                                    if tweet_data['type'] == "media":
                                        print("媒体下载功能已禁用，不再下载图片和视频")
                                        tweet_data['media_files'] = []
                                    
                                    tweets.append(tweet_data)
                                    tweet_count += 1
                                    new_tweets_found = True
                                    print(f"已抓取 {tweet_count}/{max_tweets} 条推文")
                                    
                                    if tweet_count >= max_tweets:
                                        break
                            except Exception as tweet_error:
                                print(f"处理单条推文时出错: {str(tweet_error)}")
                                continue
                        
                        # 如果没有找到新推文，可能已经到底或出现问题
                        if not new_tweets_found:
                            consecutive_failures += 1
                            print(f"未找到新推文，连续失败: {consecutive_failures}/{max_consecutive_failures}")
                            if consecutive_failures >= max_consecutive_failures:
                                print("连续多次未找到新推文，停止抓取")
                                break
                    
                    except Exception as e:
                        print(f"提取推文列表时出错: {str(e)}")
                        consecutive_failures += 1
                        if consecutive_failures >= max_consecutive_failures:
                            break
                
                # 如果成功抓取了推文，跳出重试循环
                if tweets:
                    break
                    
            except Exception as e:
                print(f"抓取过程中出错: {str(e)}")
            finally:
                if driver:
                    try:
                        driver.quit()
                    except:
                        pass
            
            # 如果没有抓取到推文，增加重试计数
            if not tweets:
                retry_count += 1
                print(f"未抓取到推文，将进行第 {retry_count + 1}/{max_retries} 次尝试")
                # 在重试前等待一段时间
                import time
                time.sleep(2)
            else:
                break
        
        if not tweets:
            print(f"在 {max_retries} 次尝试后仍未能抓取到推文")
            
        return tweets
    
    def get_latest_tweets(self, username, count=5, max_retries=3):
        """
        获取用户的最新推文
        :param username: Twitter用户名（不包含@符号）
        :param count: 要获取的最新推文数量
        :param max_retries: 最大重试次数
        :return: 按时间排序的最新推文列表
        """
        # 首先获取推文，但设置较大的max_tweets以确保能获取到足够的推文进行筛选
        # 增加获取的推文数量，以提高获取最新推文的概率
        all_tweets = self.scrape_user_tweets(username, max_tweets=count*3, max_retries=max_retries)
        
        if not all_tweets:
            print(f"未能获取到用户 {username} 的任何推文")
            return []
        
        # 确保时间格式正确，处理可能的异常格式
        for tweet in all_tweets:
            if 'time' not in tweet or not tweet['time']:
                from datetime import datetime
                tweet['time'] = datetime.utcnow().isoformat() + 'Z'
                print(f"警告: 推文 {tweet.get('id', '未知')} 没有时间戳，使用当前时间代替")
        
        # 按时间戳排序，最新的在前面
        sorted_tweets = sorted(all_tweets, key=lambda x: x['time'], reverse=True)
        
        # 只返回指定数量的最新推文
        latest_tweets = sorted_tweets[:count]
        
        if latest_tweets:
            print(f"已获取用户 {username} 的 {len(latest_tweets)} 条最新推文")
            print(f"最新推文时间: {latest_tweets[0]['time']}")
        else:
            print(f"未能获取到用户 {username} 的最新推文")
            
        return latest_tweets
    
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
        stats = {
            "total": len(tweets),
            "normal": len(organized_tweets["normal"]),
            "reply": len(organized_tweets["reply"]),
            "retweet": len(organized_tweets["retweet"]),
            "media": len(organized_tweets["media"])
        }
        
        self.file_manager.save_tweet_stats(username, stats)
        return organized_tweets

def main():
    username = input("请输入要抓取的Twitter用户名（不包含@符号）: ")
    mode = input("请选择模式（1: 抓取指定数量推文, 2: 只获取最新推文）: ")
    
    if mode == "2":
        count = int(input("请输入要获取的最新推文数量: "))
        headless = input("是否使用无头模式（y/n，默认y）: ").lower() != 'n'
        
        print(f"开始获取用户 {username} 的 {count} 条最新推文")
        print(f"无头模式: {'开启' if headless else '关闭'}")
        
        scraper = TwitterScraper(headless=headless)
        tweets = scraper.get_latest_tweets(username, count)
    else:
        max_tweets = int(input("请输入要抓取的最大推文数量: "))
        headless = input("是否使用无头模式（y/n，默认y）: ").lower() != 'n'
        
        print(f"开始抓取用户 {username} 的推文，最大数量: {max_tweets}")
        print(f"无头模式: {'开启' if headless else '关闭'}")
        
        scraper = TwitterScraper(headless=headless)
        tweets = scraper.scrape_user_tweets(username, max_tweets)
    
    if tweets:
        if mode == "2":
            # 保存最新推文到JSON文件
            scraper.file_manager.save_latest_tweets_to_json(tweets, username)
            
            # 打印最新推文信息
            print("\n最新推文获取完成:")
            print(f"获取到的最新推文数: {len(tweets)}")
            if tweets:
                print(f"最新推文时间: {tweets[0]['time']}")
            print(f"\n推文已保存到文件: {username}_latest_tweets.json")
        else:
            # 保存所有推文到JSON文件
            output_file = f"{username}_tweets.json"
            scraper.file_manager.save_tweets_to_json(tweets, output_file)
            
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