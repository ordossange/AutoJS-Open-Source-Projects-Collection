

from selenium import webdriver
from selenium.webdriver.chrome.service import Service
from webdriver_manager.chrome import ChromeDriverManager
import time
from extraction import extract_source_code_of_webpage
from rag_model import ai_xpath_generator,build_dom_index
import json
from selenium.webdriver.common.by import By
# Automatically downloads correct chromedriver
service = Service(ChromeDriverManager().install())
driver = webdriver.Chrome(service=service)

driver.get("https://shop.polymer-project.org/")
extract_source_code_of_webpage(driver)
ab_xpth = '''<a href="/list/mens_outerwear" aria-label="Men's Outerwear Shop Now">Shop Now</a>'''
ai_xpath_generator(ab_xpth)


with open("generated_locators.json", "r", encoding="utf-8") as f:
    data = json.load(f)

locators = data[0]

print("\n--- XPath Match Count ---\n")

for key, value in locators.items():

    if "xpath" in key and value != "Not available":

        try:
            elements = driver.find_elements(By.XPATH, value)
            print(f"{key} -> {value} -> Matches: {len(elements)}")

        except Exception as e:
            print(f"{key} -> Invalid XPath")

driver.quit()
