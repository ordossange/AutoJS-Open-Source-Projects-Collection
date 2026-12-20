# !/usr/bin/env python
# -*- coding: utf-8 -*-
import datetime
import time

now = datetime.datetime.now()
print(now)
off_set = datetime.timedelta(hours=1)
print(off_set)
print((now + off_set).strftime('%Y-%m-%d %H:00:00'))

d1 = datetime.datetime(2005, 2, 16)
d2 = datetime.datetime(2004, 12, 31)
tdelta = d2 - d1
print(tdelta.seconds, tdelta.days)

starttime = datetime.datetime.now()
time.sleep(10)
endtime = datetime.datetime.now()
print((endtime - starttime).seconds)

d1 = datetime.datetime.now()
d2 = d1 + datetime.timedelta(hours=10)
print(d2.ctime())
