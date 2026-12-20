# !/usr/bin/env python
# -*- coding: utf-8 -*-
from datetime import datetime

buy_time_str = '2020-04-17 23:00:00'
# 当前时间
now = datetime.now()
# 抢购时间
buy_time = datetime.strptime(buy_time_str, '%Y-%m-%d %H:%M:%S')
seconds = (buy_time - now).total_seconds()
print('seconds: %s, int second: %s' % (seconds, int(seconds)))