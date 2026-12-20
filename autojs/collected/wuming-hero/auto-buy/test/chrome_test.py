# !/usr/bin/env python
# -*- coding: utf-8 -*-
import datetime
import time

from selenium import webdriver
from selenium.webdriver import ChromeOptions

# 防止网站检测出Selenium的window.navigator.webdriver属性
# 只需在Chromeoptions对象中添加一个属性即可解决
options = ChromeOptions()
options.add_experimental_option('excludeSwitches', ['enable-automation'])
browser = webdriver.Chrome(options=options)
browser.maximize_window()

# 打开淘宝登录页，并进行扫码登录
browser.get("https://www.taobao.com")
time.sleep(3)
if browser.find_element_by_link_text("亲，请登录"):
    browser.find_element_by_link_text("亲，请登录").click()
    print("请在15秒内完成扫码")
    time.sleep(15)
    browser.get("https://cart.taobao.com/cart.htm")
time.sleep(3)

now = datetime.datetime.now()
print('login success:', now.strftime('%Y-%m-%d %H:%M:%S'))

now = datetime.datetime.now().strftime('%Y-%m-%d %H:%M:%S.%f')
# 点击结算按钮
try:
    print('befor settle, %s', now)
    settle_element = browser.find_element_by_id("J_Go")
    if settle_element:
        settle_element.click()
        print("结算成功，%s" % datetime.datetime.now().strftime('%Y-%m-%d %H:%M:%S.%f'))
except:
    pass

order_now = datetime.datetime.now().strftime('%Y-%m-%d %H:%M:%S.%f')
order_price = 50
try:
    print('befer find order element, %s' % datetime.datetime.now().strftime('%Y-%m-%d %H:%M:%S.%f'))
    # order_element = browser.find_element_by_link_text('提交订单')
    order_element = browser.find_element_by_id('submitOrderPC_1').find_element_by_link_text('提交订单')
    print('find order element, %s' % datetime.datetime.now().strftime('%Y-%m-%d %H:%M:%S.%f'))
    if order_element:
        # price_element = browser.find_element_by_class_name('realpay--price')
        price_element = browser.find_element_by_id('realPayPC_1').find_element_by_class_name('realpay--price')
        print('find price element, %s' % datetime.datetime.now().strftime('%Y-%m-%d %H:%M:%S.%f'))
        price = float(price_element.text)
        print("current price: %s, order price: %s, time: %s" % (price, order_price, datetime.datetime.now().strftime('%Y-%m-%d %H:%M:%S.%f')))
        # 如果价格小于指定金额，提交订单，否则休息10ms再提交
        if price <= order_price:
            # order_element.click()
            print("order success price: %s, time：%s" % (price, datetime.datetime.now().strftime('%Y-%m-%d %H:%M:%S.%f')))
except Exception as e:
    print("try order exception, time: %s,  cause: %s" % (datetime.datetime.now().strftime('%Y-%m-%d %H:%M:%S.%f'), e))
