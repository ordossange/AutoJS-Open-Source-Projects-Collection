# -*- coding: utf-8 -*-
"""样例 App 元信息（高德地图）— 由设备探索采样导出

本数据用于系统初始化时写入一个可用的示例 App（幂等：已存在则跳过）。
页面探针基于真实设备采样，字段含 app/page/fun/experience。
"""

SAMPLE_APP = {
  "app_id": "高德地图",
  "l1_name": "高德地图",
  "l2_default_page_id": "amap_home",
  "l2_app_probe": "packageName(\"com.autonavi.minimap\").findOne(3000)!=null",
  "l2_explore_status": "done"
}

SAMPLE_PAGES = [
  {
    "page_id": "amap_home",
    "app_id": "高德地图",
    "l1_name": "高德首页",
    "l1_description": "地图首页：功能入口+通勤卡片+搜索定位",
    "l2_explore_status": "verified",
    "l2_probe": "text(\"回家·\").findOne(2000)!=null || text(\"去单位·\").findOne(2000)!=null",
    "l2_ui_elements": "[]",
    "l2_page_popups": "[]"
  },
  {
    "page_id": "amap_plan",
    "app_id": "高德地图",
    "l1_name": "路线方案页",
    "l1_description": "路线规划方案：偏好/备选方案/开始导航/起终点",
    "l2_explore_status": "verified",
    "l2_probe": "text(\"备选二\").findOne(2000)!=null || text(\"开始导航\").findOne(2000)!=null",
    "l2_ui_elements": "[]",
    "l2_page_popups": "[]"
  },
  {
    "page_id": "amap_plan_input",
    "app_id": "高德地图",
    "l1_name": "路线规划输入页",
    "l1_description": "路线规划前置：输入终点/我的位置/历史路线/回家去公司快捷",
    "l2_explore_status": "verified",
    "l2_probe": "text(\"历史路线\").findOne(2000)!=null || text(\"输入终点\").findOne(2000)!=null",
    "l2_ui_elements": "[]",
    "l2_page_popups": "[]"
  },
  {
    "page_id": "amap_taxi",
    "app_id": "高德地图",
    "l1_name": "打车叫车页",
    "l1_description": "打车公共容器页：你要去哪儿+拼车/顺风车/企业用车/代驾等公共入口",
    "l2_explore_status": "verified",
    "l2_probe": "text(\"帮人叫车\").findOne(2000)!=null || text(\"接送机\").findOne(2000)!=null",
    "l2_ui_elements": "[]",
    "l2_page_popups": "[]"
  },
  {
    "page_id": "amap_navigation",
    "app_id": "高德地图",
    "l1_name": "导航界面",
    "l1_description": "实时导航：路线/剩余距离/道路名/卫星信号",
    "l2_explore_status": "verified",
    "l2_probe": "textContains(\"卫星信号\").findOne(2000)!=null",
    "l2_ui_elements": "[]",
    "l2_page_popups": "[]"
  },
  {
    "page_id": "amap_taxi_input",
    "app_id": "高德地图",
    "l1_name": "叫车终点输入页",
    "l1_description": "打车终点输入：请输入终点/途经点/收藏夹/地图选点",
    "l2_explore_status": "verified",
    "l2_probe": "text(\"途经点\").findOne(2000)!=null",
    "l2_ui_elements": "[]",
    "l2_page_popups": "[]"
  },
  {
    "page_id": "amap_hotel",
    "app_id": "高德地图",
    "l1_name": "酒店民宿页",
    "l1_description": "酒店民宿首页：国内/国际酒店/民宿/短租+城市日期选择",
    "l2_explore_status": "verified",
    "l2_probe": "text(\"酒店民宿\").findOne(2000)!=null && text(\"国际酒店\").findOne(2000)!=null",
    "l2_ui_elements": "[]",
    "l2_page_popups": "[]"
  }
]

SAMPLE_FUNS = [
  {
    "l1_name": "打开高德地图",
    "l1_description": "打开高德地图进入首页",
    "fun_type": "app_open",
    "l2_action": "(function(){var pkg=\"com.autonavi.minimap\";app.launch(pkg);sleep(3000);var inApp=packageName(pkg).findOne(2000)!=null;if(inApp){$p.__result__={ok:true,data:{result:\"已打开高德地图\"},error:null};}else{$p.__result__={ok:false,data:null,error:\"打开失败，不在app内\"};}})();",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "discovered",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "l1_name": "关闭高德地图",
    "l1_description": "关闭高德地图回桌面",
    "fun_type": "app_close",
    "l2_action": "(function(){var pkg=\"com.autonavi.minimap\";var inApp=packageName(pkg).findOne(3000);if(!inApp){$p.__result__={ok:true,data:{result:\"app未运行，无需关闭\"},error:null};return;}app.openAppSetting(pkg);sleep(2000);var stop=text(\"强行停止\").findOne(5000);if(stop){click(stop.bounds().centerX(),stop.bounds().centerY());sleep(1000);var confirm=text(\"强行停止\").findOne(3000);if(confirm){click(confirm.bounds().centerX(),confirm.bounds().centerY());sleep(1500);}}back();sleep(1500);var stillIn=packageName(pkg).findOne(2000);if(stillIn){$p.__result__={ok:false,error:\"关闭失败，仍在app内\",data:{package:pkg}};}else{$p.__result__={ok:true,data:{result:\"已关闭高德地图回桌面\"},error:null};}})();",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "discovered",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "page_id": "amap_home",
    "l1_name": "去单位进路线方案",
    "l1_description": "点击去单位通勤卡片进入路线方案页",
    "fun_type": "operation",
    "l2_action": "(function(){var n=text(\"去单位·\").findOne(2000);if(!n){$p.__result__={ok:false,error:\"未找到去单位入口\",data:null};return;}var p=n.parent();click(p.bounds().centerX(),p.bounds().centerY());sleep(3000);$p.__result__={ok:true,data:{result:\"已点击去单位\"},error:null};})();",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "verified",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "page_id": "amap_home",
    "l1_name": "驾车进路线",
    "l1_description": "点击驾车入口进驾车路线页",
    "fun_type": "operation",
    "l2_action": "(function(){var n=text(\"驾车\").findOne(2000);if(!n){$p.__result__={ok:false,error:\"未找到驾车入口\",data:null};return;}var p=n.parent();var d=0;while(p&&!p.clickable()&&d<5){p=p.parent();d++;}if(!p||!p.clickable()){$p.__result__={ok:false,error:\"无可点父级\",data:null};return;}click(p.bounds().centerX(),p.bounds().centerY());sleep(3000);$p.__result__={ok:true,data:{result:\"已点击驾车\"},error:null};})();",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "verified",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "page_id": "amap_home",
    "l1_name": "公交进出行页",
    "l1_description": "点击公交入口进公交出行页",
    "fun_type": "operation",
    "l2_action": "(function(){var n=text(\"公交\").findOne(2000);if(!n){$p.__result__={ok:false,error:\"未找到公交入口\",data:null};return;}var p=n.parent();var d=0;while(p&&!p.clickable()&&d<5){p=p.parent();d++;}if(!p||!p.clickable()){$p.__result__={ok:false,error:\"无可点父级\",data:null};return;}click(p.bounds().centerX(),p.bounds().centerY());sleep(3000);$p.__result__={ok:true,data:{result:\"已点击公交\"},error:null};})();",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "verified",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "page_id": "amap_home",
    "l1_name": "打车进叫车页",
    "l1_description": "点击打车入口进叫车页",
    "fun_type": "operation",
    "l2_action": "(function(){var n=text(\"打车\").findOne(2000);if(!n){$p.__result__={ok:false,error:\"未找到打车入口\",data:null};return;}var p=n.parent();var d=0;while(p&&!p.clickable()&&d<5){p=p.parent();d++;}if(!p||!p.clickable()){$p.__result__={ok:false,error:\"无可点父级\",data:null};return;}click(p.bounds().centerX(),p.bounds().centerY());sleep(3000);$p.__result__={ok:true,data:{result:\"已点击打车\"},error:null};})();",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "verified",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "page_id": "amap_plan",
    "l1_name": "开始导航",
    "l1_description": "点击开始导航进入导航页",
    "fun_type": "operation",
    "l2_action": "(function(){var n=text(\"开始导航\").findOne(2000);if(!n){$p.__result__={ok:false,error:\"未找到开始导航\",data:null};return;}var p=n.parent();var d=0;while(p&&!p.clickable()&&d<5){p=p.parent();d++;}if(!p||!p.clickable()){$p.__result__={ok:false,error:\"无可点父级\",data:null};return;}click(p.bounds().centerX(),p.bounds().centerY());sleep(3000);$p.__result__={ok:true,data:{result:\"已点击开始导航\"},error:null};})();",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "verified",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "page_id": "amap_home",
    "l1_name": "订酒店进酒店页",
    "l1_description": "点击订酒店入口进酒店页",
    "fun_type": "operation",
    "l2_action": "(function(){var n=text(\"订酒店\").findOne(2000);if(!n){$p.__result__={ok:false,error:\"未找到订酒店入口\",data:null};return;}var p=n.parent();var d=0;while(p&&!p.clickable()&&d<5){p=p.parent();d++;}if(!p||!p.clickable()){$p.__result__={ok:false,error:\"无可点父级\",data:null};return;}click(p.bounds().centerX(),p.bounds().centerY());sleep(3000);$p.__result__={ok:true,data:{result:\"已点击订酒店\"},error:null};})();",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "verified",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "page_id": "amap_plan_input",
    "l1_name": "点击“输入终点”文本框，进入终点输入状态",
    "l1_description": "点击“输入终点”文本框，进入终点输入状态",
    "fun_type": "operation",
    "l2_action": "var target = text(\"输入终点\").findOnce();\nif (target == null) {\n    throw new Error(\"未找到“输入终点”控件\");\n}\ntarget.click();\nsleep(800);\nvar after = text(\"输入终点\").findOnce();\nif (after == null || !after.isFocused()) {\n    throw new Error(\"点击后未进入终点输入状态\");\n}",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "verified",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "page_id": "amap_plan_input",
    "l1_name": "点击“输入终点”文本框，进入终点输入状态，可输入“深圳市”",
    "l1_description": "点击“输入终点”文本框，进入终点输入状态，可输入“深圳市”",
    "fun_type": "operation",
    "l2_action": "// 前置验证：确保“输入终点”存在\nvar target = text(\"输入终点\").findOne(3000);\nif (!target) {\n    toast(\"未找到输入终点\");\n    exit();\n}\n// 核心操作：坐标点击控件中心进入输入状态（高德自绘控件需坐标点击聚焦）\nvar b = target.bounds();\nclick(b.centerX(), b.centerY());\nsleep(800);\n// 结果验证：检查任意输入框已聚焦，确认已进入终点输入状态\nvar edits = className(\"android.widget.EditText\").find();\nvar focused = false;\nfor (var i = 0; i < edits.length; i++) {\n    if (edits[i].isFocused()) {\n        focused = true;\n        break;\n    }\n}\nif (!focused) {\n    // 兜底：再点击一次\n    click(b.centerX(), b.centerY());\n    sleep(800);\n    edits = className(\"android.widget.EditText\").find();\n    for (var i = 0; i < edits.length; i++) {\n        if (edits[i].isFocused()) {\n            focused = true;\n            break;\n        }\n    }\n}\nif (!focused) {\n    toast(\"未能进入输入状态\");\n    exit();\n}\ntoast(\"已进入输入状态\");",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "verified",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "page_id": "amap_plan_input",
    "l1_name": "点击“输入终点”文本框",
    "l1_description": "点击“输入终点”文本框",
    "fun_type": "operation",
    "l2_action": "// 前置验证：查找“输入终点”文本框\nvar target = text(\"输入终点\").findOne(5000);\nif (!target) { return false; }\n\n// 若目标不可点击，向上查找可点击父节点\nif (!target.clickable()) {\n  var parent = target.parent();\n  while (parent && !parent.clickable()) {\n    parent = parent.parent();\n  }\n  if (parent) { target = parent; }\n}\n\n// 核心操作：坐标点击目标中心（自绘控件有效）\nvar b = target.bounds();\nclick(b.centerX(), b.centerY());\n\n// 结果验证：等待并确认目标已聚焦\nsleep(800);\nvar recheck = text(\"输入终点\").findOne(1000);\nvar ok = false;\nif (recheck) { ok = recheck.isFocused(); }\n\nreturn ok;",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "verified",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "page_id": "amap_plan_input",
    "l1_name": "点击“输入终点”文本框",
    "l1_description": "点击“输入终点”文本框",
    "fun_type": "operation",
    "l2_action": "auto.waitFor();\nvar placeholder = text(\"输入终点\").findOne(3000);\nif (!placeholder) {\n    return {ok: false, error: \"未找到输入终点\"};\n}\nvar pB = placeholder.bounds();\nvar box = placeholder;\nvar edits = className(\"android.widget.EditText\").enabled(true).find();\nfor (var i = 0; i < edits.length; i++) {\n    var eb = edits[i].bounds();\n    if (eb.centerX() >= pB.left && eb.centerX() <= pB.right && eb.centerY() >= pB.top && eb.centerY() <= pB.bottom) {\n        box = edits[i];\n        break;\n    }\n}\nvar b = box.bounds();\nclick(b.centerX(), b.centerY());\nsleep(800);\nvar focused = false;\nvar editList = className(\"android.widget.EditText\").find();\nfor (var j = 0; j < editList.length; j++) {\n    var ab = editList[j].bounds();\n    if (editList[j].focused() && ab.centerX() >= pB.left && ab.centerX() <= pB.right && ab.centerY() >= pB.top && ab.centerY() <= pB.bottom) {\n        focused = true;\n        break;\n    }\n}\nreturn {ok: focused, focused: focused};",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "verified",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  },
  {
    "page_id": "amap_plan_input",
    "l1_name": "点击'输入终点'文本框（坐标点击聚焦），setText('深",
    "l1_description": "点击'输入终点'文本框（坐标点击聚焦），setText('深圳市')，点击'搜索'按钮触发搜索联想",
    "fun_type": "operation",
    "l2_action": "// 前置验证：检查输入终点框是否存在\nvar target = text('输入终点').findOne(3000);\nif (!target) {\n    toast('未找到输入终点框');\n    return;\n}\n// 核心操作：坐标点击聚焦（element.click()不聚焦，必须用bounds中心点击）\nvar b = target.bounds();\nclick(b.centerX(), b.centerY());\nsleep(1000);\n// 查找可输入的EditText（enabled过滤，避免占位节点）\nvar edit = className('android.widget.EditText').enabled(true).findOne(3000);\nif (!edit) {\n    toast('未找到可输入框');\n    return;\n}\nedit.setText('深圳市');\nsleep(800);\n// 点击搜索按钮触发搜索联想（替代press回车，press本设备不适配）\nvar searchBtn = text('搜索').findOne(2000);\nif (!searchBtn) {\n    toast('未找到搜索按钮');\n    return;\n}\nclick(searchBtn.bounds().centerX(), searchBtn.bounds().centerY());\nsleep(2500);\n// 结果验证：检查联想结果是否出现（输入框+联想候选至少两个匹配）\nvar matches = textContains('深圳市').find();\nif (matches.size() >= 2) {\n    toast('搜索联想已出现');\n} else {\n    toast('未检测到搜索联想');\n}",
    "l2_speed_time": 3,
    "l2_steps": "[]",
    "l2_params": "[]",
    "l2_explore_status": "verified",
    "app_id": "高德地图",
    "l2_return_schema": "[]"
  }
]

SAMPLE_EXPERIENCES = [
  {
    "category": "操作经验",
    "content": "导航页退出是两步确认+倒计时窗口：点'退出'→弹'退出导航'确认框(带倒计时,几秒后自动消失)。两步必须在同一脚本内连贯: text('退出').findOne→点击→text('退出导航').findOne阻塞等弹出→立即点击。禁止跨步感知二次点击(先点→感知→再下发第二步会错过倒计时)。倒计时窗口用 findOne 阻塞等弹出框出现再立即点击,不在中间插长sleep。",
    "scene": "高德导航页退出",
    "app_id": "高德地图",
    "source": "探索排查-退出导航倒计时"
  }
]

# ── 种子写入 ──


def seed_sample_app(conn):
    """系统初始化时写入样例 App（高德地图）元信息。

    幂等：meta_app 已存在「高德地图」则整体跳过。
    conn: init_db 的 sqlite3 连接（须已建表；内部提交 + 生成 nav_map）。
    返回 True=已写入 / False=已存在跳过。
    """
    app_id = SAMPLE_APP["app_id"]
    exists = conn.execute("SELECT 1 FROM meta_app WHERE app_id=?", (app_id,)).fetchone()
    if exists:
        return False

    a = SAMPLE_APP
    conn.execute(
        "INSERT INTO meta_app (app_id, l1_name, l1_description, l2_package, l2_default_page_id, l2_app_probe, l2_explore_status) "
        "VALUES (?,?,?,?,?,?,?)",
        (a["app_id"], a.get("l1_name", ""), a.get("l1_description", ""), a.get("l2_package", ""),
         a.get("l2_default_page_id", ""), a.get("l2_app_probe", ""), a.get("l2_explore_status", "created")))
    for p in SAMPLE_PAGES:
        conn.execute(
            "INSERT INTO meta_page (page_id, app_id, l1_name, l1_description, l2_explore_status, l2_probe, l2_ui_elements, l2_page_popups) "
            "VALUES (?,?,?,?,?,?,?,?)",
            (p["page_id"], p["app_id"], p.get("l1_name", ""), p.get("l1_description", ""),
             p.get("l2_explore_status", "discovered"), p.get("l2_probe", ""),
             p.get("l2_ui_elements", "[]"), p.get("l2_page_popups", "[]")))
    for f in SAMPLE_FUNS:
        conn.execute(
            "INSERT INTO meta_fun (page_id, app_id, l1_name, l1_description, fun_type, l2_action, l2_speed_time, "
            "l2_steps, l2_params, l2_return_schema, l2_explore_status) VALUES (?,?,?,?,?,?,?,?,?,?,?)",
            (f.get("page_id"), f["app_id"], f.get("l1_name", ""), f.get("l1_description", ""),
             f.get("fun_type", "operation"), f.get("l2_action", ""), f.get("l2_speed_time", 3),
             f.get("l2_steps", "[]"), f.get("l2_params", "[]"), f.get("l2_return_schema", "[]"),
             f.get("l2_explore_status", "discovered")))
    for e in SAMPLE_EXPERIENCES:
        conn.execute("INSERT INTO experience (category, content, scene, app_id, source) VALUES (?,?,?,?,?)",
                     (e.get("category", "经验"), e.get("content", ""), e.get("scene", ""),
                      e.get("app_id", ""), e.get("source", "")))
    conn.commit()

    # 生成 nav_map（含每页 funs_desc，回写 meta_app.l1_nav_map / meta_page.l1_funs_desc）
    try:
        import sys as _sys
        from pathlib import Path as _Path
        _pyw = str(_Path(__file__).resolve().parent.parent)
        if _pyw not in _sys.path:
            _sys.path.insert(0, _pyw)
        from domain.infrastructure.db import meta_repo
        meta_repo.regenerate_nav_map(app_id, conn=conn)
    except Exception as _e:
        print(f"[init_db] 样例 nav_map 生成失败: {_e}")
    return True
