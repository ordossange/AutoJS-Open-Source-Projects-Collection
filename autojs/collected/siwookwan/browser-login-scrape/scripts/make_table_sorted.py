import json, csv, re, sys, os

# 用法: python make_table_sorted.py <输入JSON> <输出前缀> [排序字段=点赞]
# 把抓取得到的 JSON 按任意数值字段降序出 xlsx(表头样式/冻结首行/自动换行) + csv(UTF-8 BOM)。
# 依赖: pip install openpyxl
if len(sys.argv) < 3:
    print("用法: python make_table_sorted.py <输入JSON> <输出前缀> [排序字段=点赞]")
    sys.exit(1)

src = sys.argv[1]
prefix = sys.argv[2]
sort_field = sys.argv[3] if len(sys.argv) > 3 else "点赞"

out_xlsx = prefix + ".xlsx"
out_csv = prefix + ".csv"

with open(src, encoding="utf-8") as f:
    data = json.load(f)

# 把 "1.2w"/"1.2万"/"3,456" 之类转为可比较的数值
def to_num(v):
    s = str(v or "").strip().replace(",", "")
    if s == "":
        return 0.0
    m = re.match(r"^([\d.]+)\s*([w万wW])?$", s)
    if m:
        n = float(m.group(1))
        if m.group(2):
            n *= 10000
        return n
    # 兜底：抽取数字
    m2 = re.search(r"[\d.]+", s)
    return float(m2.group()) if m2 else 0.0

def fix_date(s):
    m = re.match(r"(\d{2})/(\d{2})\s+(\d{2}:\d{2})", s or "")
    if m:
        mo, da, tm = m.groups()
        return f"2026-{mo}-{da} {tm}"
    return s or ""

# 按排序字段降序
data_sorted = sorted(data, key=lambda d: to_num(d.get(sort_field, "")), reverse=True)

rows = []
for i, d in enumerate(data_sorted, 1):
    rows.append({
        "排名": i,
        "视频标题": d.get("视频标题", ""),
        "视频时长": d.get("视频时长", ""),
        "达人": d.get("达人", ""),
        "粉丝数": d.get("粉丝数", ""),
        "传播指数": d.get("传播指数", ""),
        "点赞": to_num(d.get("点赞", "")),
        "评论": to_num(d.get("评论", "")),
        "分享": to_num(d.get("分享", "")),
        "收藏": to_num(d.get("收藏", "")),
        "发布时间": fix_date(d.get("发布时间", "")),
        "视频链接": d.get("链接", ""),
    })

headers = list(rows[0].keys())

with open(out_csv, "w", encoding="utf-8-sig", newline="") as f:
    w = csv.DictWriter(f, fieldnames=headers)
    w.writeheader()
    w.writerows(rows)

from openpyxl import Workbook
from openpyxl.styles import Font, Alignment, PatternFill
from openpyxl.utils import get_column_letter
wb = Workbook()
ws = wb.active
ws.title = "数据排行"
ws.append(headers)
hdr_fill = PatternFill("solid", fgColor="C00000")  # 红色表头
hdr_font = Font(color="FFFFFF", bold=True)
for c in ws[1]:
    c.fill = hdr_fill
    c.font = hdr_font
    c.alignment = Alignment(horizontal="center", vertical="center")
for r in rows:
    ws.append([r[h] for h in headers])
widths = {"排名":6,"视频标题":58,"视频时长":10,"达人":18,"粉丝数":10,"传播指数":10,"点赞":8,"评论":8,"分享":8,"收藏":8,"发布时间":18,"视频链接":42}
for idx, h in enumerate(headers, 1):
    ws.column_dimensions[get_column_letter(idx)].width = widths.get(h, 15)
# 标题列自动换行
for row in ws.iter_rows(min_row=2, max_row=ws.max_row, min_col=2, max_col=2):
    for cell in row:
        cell.alignment = Alignment(wrap_text=True, vertical="top")
# 数值列居中
num_cols = ["排名","传播指数","点赞","评论","分享","收藏"]
for h in num_cols:
    ci = headers.index(h) + 1
    for row in ws.iter_rows(min_row=2, max_row=ws.max_row, min_col=ci, max_col=ci):
        for cell in row:
            cell.alignment = Alignment(horizontal="center", vertical="center")
ws.freeze_panes = "A2"
wb.save(out_xlsx)

print("ROWS", len(rows), "SORT_BY", sort_field, "(降序)")
print("XLSX", out_xlsx)
print("CSV", out_csv)
print("TOP3:", [(r["排名"], int(r["点赞"]), r["视频标题"][:14]) for r in rows[:3]])
