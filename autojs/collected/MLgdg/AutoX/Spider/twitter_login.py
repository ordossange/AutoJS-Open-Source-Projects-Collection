import os
import json
from twitter_scraper import TwitterScraper
from twitter_password_login import TwitterPasswordLogin

def main():
    # 获取当前目录
    current_dir = os.getcwd()
    
    # 默认cookie文件路径
    default_cookie_file = os.path.join(current_dir, 'twitter_cookies.json')
    
    # 询问用户是否使用默认cookie文件
    print(f"默认cookie文件路径: {default_cookie_file}")
    use_default = input("是否使用默认cookie文件? (y/n, 默认y): ").lower() != 'n'
    
    if use_default:
        cookie_file = default_cookie_file
    else:
        # 让用户输入自定义cookie文件路径
        cookie_file = input("请输入cookie文件的完整路径: ")
    
    # 检查cookie文件是否存在
    if not os.path.exists(cookie_file):
        print(f"错误: Cookie文件不存在: {cookie_file}")
        return
    
    # 询问用户是否使用无头模式
    headless = input("是否使用无头模式? (y/n, 默认y): ").lower() != 'n'
    
    # 创建TwitterScraper实例，传入cookie文件路径
    print(f"正在使用cookie文件: {cookie_file}")
    scraper = TwitterScraper(headless=headless, cookie_file=cookie_file)
    
    # 获取WebDriver实例，传入cookies
    driver = scraper.get_driver(cookies=scraper.cookies)
    
    try:
        # 访问Twitter首页
        print("正在访问Twitter首页...")
        driver.get("https://twitter.com/home")
        
        # 等待页面加载
        import time
        time.sleep(5)
        
        # 检查是否成功登录
        if scraper.is_logged_in(driver):
            print("\n登录成功! 您已通过cookie成功登录Twitter账号")
            
            # 询问用户是否要抓取推文
            scrape_tweets = input("\n是否要抓取用户推文? (y/n, 默认n): ").lower() == 'y'
            
            if scrape_tweets:
                username = input("请输入要抓取的Twitter用户名(不包含@符号): ")
                max_tweets = int(input("请输入要抓取的最大推文数量: "))
                
                print(f"\n开始抓取用户 {username} 的推文，最大数量: {max_tweets}")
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
            else:
                print("您已选择不抓取推文，程序将退出")
        else:
            print("\n登录失败! 请检查cookie文件是否有效")
            
    except Exception as e:
        print(f"发生错误: {str(e)}")
    finally:
        # 关闭浏览器
        print("\n正在关闭浏览器...")
        driver.quit()

if __name__ == "__main__":
    main()