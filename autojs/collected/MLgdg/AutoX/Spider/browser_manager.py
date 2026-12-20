import time
import random
from selenium import webdriver
from selenium.webdriver.chrome.options import Options
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.common.exceptions import TimeoutException, NoSuchElementException, WebDriverException

class BrowserManager:
    def __init__(self, headless=True):
        """
        初始化浏览器管理器
        :param headless: 是否使用无头模式（不显示浏览器窗口）
        """
        self.options = Options()
        if headless:
            self.options.add_argument('--headless=new')
        self.options.add_argument('--no-sandbox')
        self.options.add_argument('--disable-dev-shm-usage')
        self.options.add_argument('--disable-gpu')
        self.options.add_argument('--lang=en')
        self.options.add_argument('--disable-extensions')
        self.options.add_argument('--disable-software-rasterizer')
        self.options.add_argument('--ignore-certificate-errors')
        self.options.add_argument('--log-level=3')
        # 添加随机User-Agent
        user_agent = 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36'
        self.options.add_argument(f'user-agent={user_agent}')
        # 添加实验性选项
        self.options.add_experimental_option('excludeSwitches', ['enable-automation', 'enable-logging'])
        self.options.add_experimental_option('useAutomationExtension', False)
        
    def get_driver(self):
        """
        获取WebDriver实例
        """
        try:
            driver = webdriver.Chrome(options=self.options)
            # 设置页面加载超时（增加到60秒）
            driver.set_page_load_timeout(60)
            # 设置脚本执行超时（增加到60秒）
            driver.set_script_timeout(60)
            # 设置隐式等待时间
            driver.implicitly_wait(20)
            return driver
        except Exception as e:
            print(f"创建WebDriver实例时出错: {str(e)}")
            raise
    
    def wait_for_element(self, driver, selector, timeout=30, retries=3):
        """
        等待元素加载，带重试机制
        :param driver: WebDriver实例
        :param selector: CSS选择器
        :param timeout: 超时时间（秒）
        :param retries: 重试次数
        :return: 找到的元素或None
        """
        for attempt in range(retries):
            try:
                wait = WebDriverWait(driver, timeout)
                element = wait.until(EC.presence_of_element_located((By.CSS_SELECTOR, selector)))
                return element
            except Exception as e:
                if attempt < retries - 1:
                    print(f"等待元素 {selector} 失败，正在重试 ({attempt+1}/{retries})...")
                    # 刷新页面并等待
                    try:
                        driver.refresh()
                        time.sleep(2)
                    except:
                        pass
                else:
                    print(f"等待元素 {selector} 失败: {str(e)}")
                    return None
    
    def load_page_safely(self, driver, url, max_retries=3, retry_delay=5):
        """
        安全加载页面，带重试机制和超时处理
        :param driver: WebDriver实例
        :param url: 要访问的URL
        :param max_retries: 最大重试次数
        :param retry_delay: 重试间隔（秒）
        :return: 是否成功加载页面
        """
        for attempt in range(max_retries):
            try:
                print(f"正在加载页面: {url} (尝试 {attempt+1}/{max_retries})")
                # 使用JavaScript清除页面，减少内存使用
                if attempt > 0:
                    try:
                        driver.execute_script("document.body.innerHTML = '';")  
                        driver.execute_script("window.history.go(0);")  # 刷新页面但使用缓存
                    except:
                        pass
                
                # 设置更长的超时时间
                driver.set_page_load_timeout(90)  # 设置更长的页面加载超时
                driver.set_script_timeout(90)  # 设置更长的脚本执行超时
                
                # 尝试加载页面
                driver.get(url)
                
                # 等待页面加载完成
                WebDriverWait(driver, 10).until(
                    lambda d: d.execute_script('return document.readyState') == 'complete'
                )
                
                # 等待一段时间，让JavaScript完全加载
                time.sleep(3)
                
                return True
            except TimeoutException as e:
                print(f"页面加载超时: {str(e)}")
                if attempt < max_retries - 1:
                    print(f"等待 {retry_delay} 秒后重试...")
                    time.sleep(retry_delay)
                    # 增加重试延迟，避免连续快速重试
                    retry_delay += 2
            except WebDriverException as e:
                print(f"WebDriver错误: {str(e)}")
                if attempt < max_retries - 1:
                    print(f"等待 {retry_delay} 秒后重试...")
                    time.sleep(retry_delay)
                    retry_delay += 2
            except Exception as e:
                print(f"加载页面时出现未知错误: {str(e)}")
                if attempt < max_retries - 1:
                    print(f"等待 {retry_delay} 秒后重试...")
                    time.sleep(retry_delay)
                    retry_delay += 2
        
        print(f"在 {max_retries} 次尝试后仍未能加载页面: {url}")
        return False
        
    def scroll_page(self, driver, pause_time=None, max_retries=3):
        """
        滚动页面，带重试机制
        :param driver: WebDriver实例
        :param pause_time: 暂停时间（秒）
        :param max_retries: 最大重试次数
        :return: 是否到达页面底部
        """
        for retry in range(max_retries):
            try:
                # 获取当前滚动高度
                last_height = driver.execute_script("return document.body.scrollHeight")
                
                # 平滑滚动，减少被检测为机器人的可能性
                driver.execute_script("""
                    window.scrollBy({
                        top: document.body.scrollHeight / 2,
                        behavior: 'smooth'
                    });
                """)
                
                # 等待一小段时间
                time.sleep(1)
                
                # 继续滚动到底部
                driver.execute_script("window.scrollTo(0, document.body.scrollHeight);")
                
                # 设置随机等待时间，模拟人类行为
                if pause_time is None:
                    pause_time = random.uniform(2, 5)  # 增加等待时间
                time.sleep(pause_time)
                
                # 检查是否到达页面底部
                new_height = driver.execute_script("return document.body.scrollHeight")
                return new_height == last_height
                
            except Exception as e:
                if retry < max_retries - 1:
                    print(f"滚动页面时出错，正在重试 ({retry+1}/{max_retries}): {str(e)}")
                    time.sleep(2)
                else:
                    print(f"滚动页面失败: {str(e)}")
                    return True  # 返回True表示停止滚动
        
        return True  # 如果所有重试都失败，返回True表示停止滚动