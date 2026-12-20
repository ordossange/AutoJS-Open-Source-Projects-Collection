import time
import json
import os
from selenium import webdriver
from selenium.webdriver.chrome.options import Options
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.common.exceptions import TimeoutException, NoSuchElementException

class TwitterPasswordLogin:
    def __init__(self, headless=False):
        """
        初始化Twitter密码登录类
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
        
    def login(self, username, password):
        """
        使用账号密码登录Twitter
        :param username: Twitter用户名/邮箱/手机号
        :param password: Twitter密码
        :return: 登录成功返回cookies，失败返回None
        """
        driver = None
        try:
            print("正在启动浏览器...")
            driver = webdriver.Chrome(options=self.options)
            driver.set_page_load_timeout(10)
            driver.set_script_timeout(10)
            driver.implicitly_wait(20)
            
            # 访问Twitter登录页面
            print("正在访问Twitter登录页面...")
            driver.get("https://twitter.com/login")
            time.sleep(3)
            
            # 等待登录表单加载
            print("等待登录表单加载...")
            wait = WebDriverWait(driver, 30)
            
            # 输入用户名
            print("正在输入用户名...")
            username_field = wait.until(EC.presence_of_element_located((By.CSS_SELECTOR, 'input[autocomplete="username"]')))
            username_field.clear()
            username_field.send_keys(username)
            
            # 点击下一步按钮
            next_button = wait.until(EC.element_to_be_clickable((By.XPATH, '//span[text()="Next"]')))
            next_button.click()
            time.sleep(2)
            
            # 检查是否需要输入验证码或其他验证
            try:
                # 检查是否出现验证码或其他验证页面
                verification_elements = driver.find_elements(By.XPATH, '//span[contains(text(), "Verify") or contains(text(), "验证")]')
                if verification_elements and len(verification_elements) > 0:
                    print("检测到需要验证，请在浏览器中完成验证步骤...")
                    # 等待用户手动完成验证
                    input("请在浏览器中完成验证后按Enter继续...")
            except Exception as e:
                print(f"检查验证步骤时出错: {str(e)}")
            
            # 输入密码
            print("正在输入密码...")
            password_field = wait.until(EC.presence_of_element_located((By.CSS_SELECTOR, 'input[autocomplete="current-password"]')))
            password_field.clear()
            password_field.send_keys(password)
            
            # 点击登录按钮
            login_button = wait.until(EC.element_to_be_clickable((By.XPATH, '//span[text()="Log in"]')))
            login_button.click()
            
            # 等待登录完成
            print("等待登录完成...")
            time.sleep(5)
            
            # 检查是否登录成功
            if self.is_logged_in(driver):
                print("登录成功!")
                # 获取cookies
                cookies = driver.get_cookies()
                # 保存cookies到文件
                self.save_cookies_to_file(cookies)
                return cookies
            else:
                print("登录失败，请检查用户名和密码是否正确")
                return None
                
        except Exception as e:
            print(f"登录过程中出错: {str(e)}")
            return None
        finally:
            if driver:
                driver.quit()
    
    def is_logged_in(self, driver):
        """
        检查是否已登录Twitter
        :param driver: WebDriver实例
        :return: 是否已登录
        """
        try:
            # 尝试查找登录状态的元素，如个人资料图标或导航栏中的特定元素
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
    
    def save_cookies_to_file(self, cookies, filename=None):
        """
        保存cookies到文件
        :param cookies: cookies列表
        :param filename: 文件名，默认为twitter_cookies.json
        """
        if filename is None:
            filename = os.path.join(os.getcwd(), 'twitter_cookies.json')
            
        try:
            with open(filename, 'w', encoding='utf-8') as f:
                json.dump(cookies, f, ensure_ascii=False, indent=4)
            print(f"已保存cookies到文件: {filename}")
            return True
        except Exception as e:
            print(f"保存cookies到文件时出错: {str(e)}")
            return False

# 使用示例
def main():
    print("=== Twitter账号密码登录工具 ===")
    username = input("请输入Twitter用户名/邮箱/手机号: ")
    password = input("请输入Twitter密码: ")
    headless = input("是否使用无头模式? (y/n, 默认n): ").lower() == 'y'
    
    login_tool = TwitterPasswordLogin(headless=headless)
    cookies = login_tool.login(username, password)
    
    if cookies:
        print("\n登录成功! 已保存cookies到文件")
    else:
        print("\n登录失败! 请检查用户名和密码是否正确")

if __name__ == "__main__":
    main()