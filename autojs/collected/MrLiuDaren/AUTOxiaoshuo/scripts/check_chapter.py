#!/usr/bin/env python3
"""
章节自检脚本 — 创作完成后调用

检查：
1. 字数是否在 3000-5000 范围
2. 是否包含"总结""概要"类纪事体标记
3. 是否包含常见AI腔句式
"""

import re
import sys
import os

def check_chapter(filepath):
    with open(filepath, 'r', encoding='utf-8') as f:
        text = f.read()
    
    lines = text.split('\n')
    word_count = len(text)
    issues = []
    
    # 字数检查
    if word_count < 2000:
        issues.append(f"⚠️ 字数偏少：{word_count}字（建议3000-5000）")
    elif word_count > 6000:
        issues.append(f"⚠️ 字数偏多：{word_count}字（建议3000-5000）")
    else:
        print(f"✅ 字数正常：{word_count}字")
    
    # 纪事体标记检查
    bad_patterns = [
        r'接下来是',
        r'首先是.*其次是.*最后是',
        r'第[一二三四五六七八九十]次(失败|尝试)',
        r'与此同时，',
        r'让我们把视线转向',
        r'前[一二三四五六七八九十]天',
    ]
    for pattern in bad_patterns:
        matches = re.findall(pattern, text)
        if matches:
            issues.append(f"⚠️ 发现纪事体标记：「{pattern}」共 {len(matches)} 处")
    
    # AI腔句式检查
    ai_patterns = [
        r'他的心涌起一股',
        r'一股暖流',
        r'不知不觉，时间已经',
        r'心潮澎湃',
        r'热血沸腾',
    ]
    for pattern in ai_patterns:
        matches = re.findall(pattern, text)
        if matches:
            issues.append(f"⚠️ 发现AI腔句式：「{pattern}」共 {len(matches)} 处")
    
    # 句末"了"密度检查
    le_count = len(re.findall(r'。了”|。”了|。了\n', text))
    total_sentences = len(re.findall(r'[。！？]', text))
    if total_sentences > 0 and le_count / total_sentences > 0.15:
        issues.append(f"⚠️ 句末'了'密度偏高：{le_count}/{total_sentences}（{le_count/total_sentences:.0%}）")
    
    # 输出结果
    if issues:
        print(f"\n发现 {len(issues)} 个问题：")
        for issue in issues:
            print(f"  {issue}")
        return False
    else:
        print("✅ 自检通过，无问题")
        return True

if __name__ == '__main__':
    if len(sys.argv) < 2:
        print("用法：python check_chapter.py <章节文件路径>")
        sys.exit(1)
    
    filepath = sys.argv[1]
    if not os.path.exists(filepath):
        print(f"文件不存在：{filepath}")
        sys.exit(1)
    
    success = check_chapter(filepath)
    sys.exit(0 if success else 1)
