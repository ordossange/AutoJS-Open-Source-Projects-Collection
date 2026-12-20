"""Replay a simulated day immediately; no real clock wait or external services."""
import argparse,json
from pathlib import Path
from shixun.analyzers import RulesAnalyzer
from shixun.notifiers import FileNotifier,SmtpNotifier
from shixun.pipeline import Pipeline
from shixun.inputs import load_messages
from shixun.contracts import timestamp

def main():
    parser=argparse.ArgumentParser();parser.add_argument('--output',default='runtime/demo');args=parser.parse_args()
    path=Path(args.output);path.mkdir(parents=True,exist_ok=True)
    if (path/'demo.sqlite3').exists():raise SystemExit('Use a new output directory for a reproducible fresh replay.')
    pipeline=Pipeline(path/'demo.sqlite3',RulesAnalyzer(),FileNotifier(path/'deliveries'),{'allowed_accounts':['demo'],'quiet_hours':[23,7]})
    history=[]
    def event(mid,text,at,chat='项目测试群'):
        return {'id':mid,'source':'fixture','account':'demo','conversation':chat,'sender':'测试同事','occurred_at':at,'text':text}
    def tick(at,note,items=None):
        ingestion=pipeline.ingest(items) if items else None
        result=pipeline.run_once(timestamp(at))
        history.append({'at':at,'note':note,'input':ingestion,'result':result,'tasks':pipeline.state()['tasks']})
    initial=load_messages(Path(__file__).parent/'examples/messages.json')
    try:
        tick('2026-09-07T09:00:00+08:00','首次摘要：两个明确事项，一个待确认，闲聊忽略',initial)
        tick('2026-09-07T10:00:00+08:00','重放相同输入，不新增消息或摘要',initial)
        tick('2026-09-07T12:00:00+08:00','改期和取消先保存，尚未到四小时间隔',[
            event('p2','[事项:proposal] 改期 提交方案 截止=2026-09-10T17:00:00+08:00','2026-09-07T11:50:00+08:00'),
            event('m2','[事项:meeting] 取消 今天评审取消','2026-09-07T11:55:00+08:00')])
        tick('2026-09-07T13:00:00+08:00','第二份摘要只汇总已变化事项')
        tick('2026-09-07T14:00:00+08:00','迟到的旧安排不能覆盖更新的截止日期',[
            event('late','[事项:proposal] 改期 旧安排 截止=2026-09-09T17:00:00+08:00','2026-09-07T10:30:00+08:00')])
        tick('2026-09-07T17:00:00+08:00','明确完成更新到原事项',[
            event('p3','[事项:proposal] 完成 已提交方案','2026-09-07T16:40:00+08:00')])
        tick('2026-09-07T23:30:00+08:00','夜间新事项入库，静默时段不发摘要',[
            event('n1','[事项:tomorrow] 新增 明早确认材料 截止=2026-09-08T10:00:00+08:00','2026-09-07T23:20:00+08:00')])
        tick('2026-09-08T08:00:00+08:00','白天补发夜间积累的一份摘要')
        notifications=[json.loads(p.read_text(encoding='utf-8')) for p in sorted((path/'deliveries').glob('*.json'))]
        mail=SmtpNotifier({'from':'demo@example.invalid','to':'demo@example.invalid'},path/'email-previews')
        for notification in notifications:mail.deliver(notification)
        state=pipeline.state()
        report={'version':'0.2.0','mode':'synthetic-clock-replay','real_wechat_used':False,'real_model_used':False,'real_notification_sent':False,'events':history,'final_state':state,'notifications':notifications}
        (path/'run-report.json').write_text(json.dumps(report,ensure_ascii=False,indent=2),encoding='utf-8')
        lines=['# 拾讯后端试运行结果','','模式：合成消息 + 模拟时钟；规则分析器；本地通知文件和邮件预览。没有读取真实微信或发送真实邮件。','',f"唯一消息：{state['messages']}；当前事项：{len(state['tasks'])}；摘要：{len(notifications)}。",'']
        for row in history:lines += [f"- {row['at']}：{row['note']}。处理 {row['result']['processed']} 条，排队 {row['result']['queued']} 份，输出 {row['result']['sent']} 份。"]
        lines+=['','## 最后状态','']
        for task in state['tasks']:lines += [f"- {task['topic_key']}：{task['status']}；{task['title']}；截止 {task['due_at'] or '待确认'}。"]
        lines+=['','## 摘要样例','']
        for item in sorted(notifications,key=lambda n:n['created_at']):lines += [item['created_at'],'',item['text'],'']
        (path/'run-report.md').write_text('\n'.join(lines),encoding='utf-8')
        print(json.dumps({'messages':state['messages'],'tasks':len(state['tasks']),'digests':len(notifications),'real_messages_sent':0,'output':str(path)},ensure_ascii=False))
    finally:pipeline.close()

if __name__=='__main__':main()
