# python3.6.5
# coding:utf-8

import datetime
import os
import platform
import time

from selenium import webdriver

'''
淘宝/天猫抢购小助手
27 star
项目地址： https://github.com/codyi96/auto-buy

使用：

安装Python3、Pip3
运行pip install selenium
运行python3 auto_buy.py
根据脚本提示输入对应信息

参考环境：

Python 3.7
Chrome 77.0.3865.90
Win/Mac/Linux
'''


def get_driver():
    os_type = platform.system()
    root_dir = os.path.dirname(os.path.abspath(__file__))
    drivers_dir = os.path.join(root_dir, 'drivers')
    if os_type == 'Darwin':
        # return os.path.join(drivers_dir, 'chromedriver')
        return '/Library/Chromedriver-78.0.3904.105/chromedriver'
    elif os_type == 'Windows':
        return os.path.join(drivers_dir, 'chromedriver_win32.exe')
    elif os_type == 'Linux':
        return os.path.join(drivers_dir, 'chromedriver_linux64')
    else:
        return None


def open_website(chrome, url):
    """
    显示调用等待浏览器加载10ms
    :param chrome: 浏览器
    :param url: 网址url
    :return:
    """
    chrome.get(url)
    chrome.implicitly_wait(10)


def buy(chrome, store, buy_time):
    """
    抢购
    :param chrome: 浏览器
    :param store: 店铺类型 1. 淘宝\n2. 天猫\n3. 天猫超市
    :param buy_time: 抢购时间
    :return:
    """
    btn_buy, btn_order = '', ''
    # 淘宝
    if store == '1':
        # "立即购买"的css_selector
        btn_buy = '#J_juValid > div.tb-btn-buy > a'
        # "立即下单"的css_selector
        btn_order = '#submitOrderPC_1 > div.wrapper > a'
    # 天猫
    elif store == '2':
        btn_buy = '#J_LinkBuy'
        btn_order = '#submitOrderPC_1 > div > a'
    # 天猫超市
    elif store == '3':
        btn_buy = '#J_Go'
        btn_order = '#submitOrderPC_1 > div > a.go-btn'

    while True:
        # 现在时间大于预设时间则开售抢购
        if datetime.datetime.now().strftime('%Y-%m-%d %H:%M:%S.%f') > buy_time:
            try:
                # 找到"立即购买" 点击
                if chrome.find_element_by_css_selector(btn_buy):
                    chrome.find_element_by_css_selector(btn_buy).click()
                    break
                time.sleep(0.1)
            except:
                time.sleep(0.3)

    while True:
        try:
            # 找到"立即下单" 点击
            if chrome.find_element_by_css_selector(btn_order):
                chrome.find_element_by_css_selector(btn_order).click()
                # 下单成功，跳转至支付页面
                print('购买成功')
                break
        except:
            time.sleep(0.5)


if __name__ == "__main__":
    driver_location = get_driver()
    if driver_location is None:
        print('不支持的系统类型！')
        exit(-1)
    # TODO 构建浏览器地方优化，参与auto_buy.py
    chrome = webdriver.Chrome(driver_location)
    # chrome.maximize_window()
    url = input('请输入链接\n - 淘宝/天猫：输入商品链接；\n - 天猫超市：输入购物车链接并勾选预购商品;\n')
    store = input('请输入商城序号:\n1. 淘宝\n2. 天猫\n3. 天猫超市\n')
    buy_time = input('请输入抢购时间:\neg. 2019-10-15 00:00:00\n')
    print('请手动登录（务必在抢购时间前完成）')
    open_website(chrome, url)
    buy(chrome, store, buy_time)
