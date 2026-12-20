import os
import json
import datetime

class FileManager:
    def __init__(self):
        """
        初始化文件管理器
        """
        pass
    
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
    
    def save_tweets_to_json(self, tweets, filename):
        """
        将推文保存为JSON文件
        :param tweets: 推文列表
        :param filename: 文件名
        """
        with open(filename, 'w', encoding='utf-8') as f:
            json.dump(tweets, f, ensure_ascii=False, indent=4)
        print(f"已将{len(tweets)}条推文保存到 {filename}")
        
    def save_latest_tweets_to_json(self, tweets, username):
        """
        将最新推文保存为JSON文件
        :param tweets: 推文列表
        :param username: 用户名
        """
        filename = f"{username}_latest_tweets.json"
        with open(filename, 'w', encoding='utf-8') as f:
            json.dump(tweets, f, ensure_ascii=False, indent=4)
        print(f"已将{len(tweets)}条最新推文保存到 {filename}")
    
    def save_tweet_stats(self, username, stats):
        """
        保存推文统计信息
        :param username: 用户名
        :param stats: 统计信息
        """
        stats_file = os.path.join(os.getcwd(), username, "tweet_stats.json")
        with open(stats_file, 'w', encoding='utf-8') as f:
            json.dump(stats, f, ensure_ascii=False, indent=4)
        print(f"已保存推文统计信息到 {stats_file}")