import os
import shutil
import requests
import time
from urllib.parse import urlparse
from selenium import webdriver
from selenium.webdriver.common.by import By

class MediaDownloader:
    def __init__(self):
        """
        初始化媒体下载器
        """
        pass
    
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
        
    def capture_screenshot(self, driver, tweet_element, save_dir, max_retries=3):
        """
        捕获推文的截图并保存到指定目录，带有重试机制和StaleElementReferenceException处理
        :param driver: WebDriver实例
        :param tweet_element: 推文元素
        :param save_dir: 保存目录
        :param max_retries: 最大重试次数
        :return: 截图文件路径
        """
        from selenium.common.exceptions import StaleElementReferenceException, WebDriverException
        from selenium.webdriver.common.by import By
        
        screenshot_path = os.path.join(save_dir, "tweet_screenshot.png")
        
        for attempt in range(max_retries):
            try:
                # 尝试重新获取元素，以防元素已过期
                try:
                    # 首先尝试使用原始元素
                    is_valid = tweet_element.is_displayed()
                except StaleElementReferenceException:
                    # 如果元素已过期，尝试重新查找
                    print("元素已过期，尝试重新查找...")
                    # 尝试通过XPath或其他属性重新定位元素
                    try:
                        # 如果可能，使用元素的ID或其他唯一标识符
                        article_elements = driver.find_elements(By.CSS_SELECTOR, 'article[data-testid="tweet"]')
                        if article_elements:
                            # 使用当前可见的推文元素
                            tweet_element = article_elements[0]
                            for article in article_elements:
                                if article.is_displayed():
                                    tweet_element = article
                                    break
                        else:
                            raise Exception("无法重新定位推文元素")
                    except Exception as find_error:
                        print(f"重新查找元素失败: {str(find_error)}")
                        if attempt < max_retries - 1:
                            time.sleep(2)  # 等待后重试
                            continue
                        else:
                            return None
                
                # 确保元素在视图中可见
                driver.execute_script("arguments[0].scrollIntoView({block: 'center'});", tweet_element)
                # 等待一小段时间确保元素完全加载和渲染
                time.sleep(2)  # 增加等待时间，确保元素完全渲染
                
                # 保存截图
                tweet_element.screenshot(screenshot_path)
                print(f"已保存推文截图到: {screenshot_path}")
                return screenshot_path
                
            except StaleElementReferenceException as stale_error:
                print(f"截图时遇到过期元素错误 (尝试 {attempt+1}/{max_retries}): {str(stale_error)}")
                if attempt < max_retries - 1:
                    time.sleep(2)  # 等待后重试
                else:
                    print("达到最大重试次数，无法捕获截图")
                    return None
            except WebDriverException as wd_error:
                print(f"WebDriver错误 (尝试 {attempt+1}/{max_retries}): {str(wd_error)}")
                if attempt < max_retries - 1:
                    time.sleep(2)  # 等待后重试
                else:
                    print("达到最大重试次数，无法捕获截图")
                    return None
            except Exception as e:
                print(f"捕获推文截图时出错: {str(e)}")
                return None