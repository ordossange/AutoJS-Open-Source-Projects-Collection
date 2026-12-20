import re
from selenium.webdriver.common.by import By
from selenium.common.exceptions import NoSuchElementException

class TweetParser:
    def __init__(self):
        """
        初始化推文解析器
        """
        pass
    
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
    
    def extract_tweet_data(self, tweet_element):
        """
        提取推文数据，带有更多的异常处理和备用选择器
        :param tweet_element: 推文元素
        :return: 推文数据字典
        """
        try:
            # 提取推文内容（使用多个备用选择器）
            tweet_text = ""
            try:
                tweet_text_element = tweet_element.find_element(By.CSS_SELECTOR, 'div[data-testid="tweetText"]')
                tweet_text = tweet_text_element.text
            except NoSuchElementException:
                try:
                    # 备用选择器1
                    tweet_text_element = tweet_element.find_element(By.CSS_SELECTOR, 'div[lang]')
                    tweet_text = tweet_text_element.text
                except NoSuchElementException:
                    # 备用选择器2
                    tweet_text_elements = tweet_element.find_elements(By.CSS_SELECTOR, 'span')
                    for element in tweet_text_elements:
                        if element.text and len(element.text) > 5:
                            tweet_text = element.text
                            break
            
            # 提取推文时间（使用多个备用选择器）
            tweet_time = ""
            try:
                time_element = tweet_element.find_element(By.CSS_SELECTOR, 'time')
                tweet_time = time_element.get_attribute('datetime')
            except NoSuchElementException:
                # 如果找不到时间元素，使用当前时间
                from datetime import datetime
                tweet_time = datetime.utcnow().isoformat() + 'Z'
                print("无法找到推文时间，使用当前时间代替")
            
            # 提取推文ID（使用多个备用方法）
            tweet_id = ""
            tweet_url = ""
            try:
                tweet_link = tweet_element.find_element(By.CSS_SELECTOR, 'a[href*="/status/"]')
                tweet_url = tweet_link.get_attribute('href')
                tweet_id_match = re.search(r'/status/(\d+)', tweet_url)
                if tweet_id_match:
                    tweet_id = tweet_id_match.group(1)
                else:
                    # 如果无法从URL提取ID，生成一个基于时间的唯一ID
                    import hashlib
                    tweet_id = hashlib.md5(f"{tweet_text}{tweet_time}".encode()).hexdigest()[:16]
            except NoSuchElementException:
                # 如果找不到链接元素，生成一个基于时间和内容的唯一ID
                import hashlib
                tweet_id = hashlib.md5(f"{tweet_text}{tweet_time}".encode()).hexdigest()[:16]
                tweet_url = f"https://twitter.com/status/{tweet_id}"
                print("无法找到推文链接，生成临时ID和URL")
            
            # 提取互动数据（点赞、转发、评论）
            stats = self.extract_tweet_stats(tweet_element)
            
            # 确定推文类型
            tweet_type = self.determine_tweet_type(tweet_element)
            
            return {
                'id': tweet_id,
                'text': tweet_text,
                'time': tweet_time,
                'url': tweet_url,
                'stats': stats,
                'type': tweet_type
            }
            
        except Exception as e:
            print(f"提取推文数据时出错: {str(e)}")
            # 即使出错，也尝试返回部分数据而不是None
            import hashlib
            from datetime import datetime
            partial_id = hashlib.md5(str(datetime.now()).encode()).hexdigest()[:16]
            return {
                'id': f"error_{partial_id}",
                'text': "[提取失败]",
                'time': datetime.utcnow().isoformat() + 'Z',
                'url': "",
                'stats': {'replies': '0', 'retweets': '0', 'likes': '0'},
                'type': "error"
            }
    
    def extract_tweet_stats(self, tweet_element):
        """
        提取推文互动数据
        :param tweet_element: 推文元素
        :return: 互动数据字典
        """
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
            
        return stats