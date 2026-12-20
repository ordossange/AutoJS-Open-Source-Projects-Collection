# Twitter爬虫工具

这是一个使用Python实现的Twitter爬虫工具，可以根据用户名爬取Twitter发布的消息，无需使用Twitter的API。

## 功能特点

- 根据用户名抓取Twitter用户发布的推文
- 提取推文内容、发布时间、推文ID和URL
- 获取推文的互动数据（点赞数、转发数、评论数）
- 不下载媒体文件（图片和视频）
- 将抓取结果保存为JSON格式文件
- 支持设置最大抓取推文数量
- 可选择是否使用无头模式（不显示浏览器窗口）

## 环境要求

- Python 3.6+
- Chrome浏览器
- ChromeDriver（与Chrome浏览器版本匹配）

## 安装依赖

```bash
pip install -r requirements.txt
```

## 使用方法

1. 确保已安装所有依赖包
2. 确保已安装Chrome浏览器和对应版本的ChromeDriver
3. 运行程序：

```bash
python main.py
```

4. 按照提示输入要抓取的Twitter用户名（不包含@符号）
5. 选择模式：
   - 模式1：抓取指定数量的推文
   - 模式2：只获取最新推文
6. 根据选择的模式，输入要抓取的推文数量
7. 程序会自动抓取并将结果保存为JSON文件

### 获取最新推文

选择模式2时，程序会按照时间戳排序，获取用户发布的最新推文，并将结果保存为`{用户名}_latest_tweets.json`文件。

## 注意事项

- Twitter可能会更改其网页结构，如果爬虫失效，可能需要更新选择器
- 频繁抓取可能会导致IP被Twitter临时限制，建议合理控制抓取频率
- 请遵守Twitter的使用条款和相关法律法规，不要过度抓取数据
- 本工具仅供学习和研究使用

## 代码结构

- `twitter_scraper.py`: 主程序文件，包含Twitter爬虫的核心功能
- `requirements.txt`: 依赖包列表

## 自定义配置

如果需要自定义配置，可以修改代码中的以下参数：

- `headless`: 是否使用无头模式（True/False）
- `max_tweets`: 最大抓取推文数量

## 可能的问题及解决方案

1. **ChromeDriver版本不匹配**：确保下载与Chrome浏览器版本匹配的ChromeDriver
2. **页面加载超时**：可能是网络问题或Twitter结构变化，可以尝试增加等待时间
3. **无法找到元素**：Twitter可能更改了页面结构，需要更新CSS选择器