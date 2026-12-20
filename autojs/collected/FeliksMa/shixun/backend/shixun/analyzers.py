"""Analyzer protocol. Rules are a transparent baseline, not an AI model."""
import os
import re
from typing import Protocol
from .transport import post_json

class Analyzer(Protocol):
    name: str
    def analyze(self, pending, context, tasks): ...

class RulesAnalyzer:
    name='rules/1'
    def analyze(self,pending,context,tasks):
        result=[]
        for message in pending:
            text=message['text']
            decision={'message_id':message['id'],'topic_key':'message-'+message['id'],
                'action':'ignore','title':text[:300],'reason':'未匹配基线规则；不是模型已判定不重要',
                'priority':'normal','due_at':None,'confidence':1.0,'evidence_ids':[message['id']]}
            match=re.match(r'^\[事项:([A-Za-z0-9_-]{1,80})\]\s*(新增|改期|完成|取消|需回复|通知)\s*(.*)',text,re.S)
            if message['direction']=='sent':
                decision['reason']='本人发出的消息不自动推断待办完成'
            elif match:
                topic,verb,title=match.groups()
                decision.update(topic_key=topic,title=title[:300] or topic,action={'完成':'complete','取消':'cancel'}.get(verb,'upsert'),reason='显式事项标记，适用于合成验收或上游结构化输入')
                due=re.search(r'截止=(\d{4}-\d\d-\d\dT\d\d:\d\d(?::\d\d)?(?:Z|[+-]\d\d:\d\d))',text)
                if due:decision['due_at']=due[1]
                if '紧急' in text:decision['priority']='high'
            elif '@我' in text or ('请' in text and any(w in text for w in ('回复','确认','提交','完成'))):
                decision.update(action='review',confidence=0.6,reason='可能需要你处理，缺少可靠的事项和时间解析')
            result.append(decision)
        return result

class HttpJsonAnalyzer:
    name='http-json/1'
    def __init__(self,url,token_env='SHIXUN_MODEL_TOKEN',allow_loopback=False):
        self.url=url;self.token_env=token_env;self.allow_loopback=allow_loopback
    def analyze(self,pending,context,tasks):
        token=os.environ.get(self.token_env,'')
        body={'schema':1,'purpose':'classify_untrusted_messages_only','pending':pending,'context':context,'existing_tasks':tasks}
        response=post_json(self.url,body,{'Authorization':'Bearer '+token} if token else {},self.allow_loopback)
        if not isinstance(response,dict):raise ValueError('model response must be object')
        return response.get('decisions')

def create_analyzer(config):
    kind=config.get('type','rules')
    if kind=='rules':return RulesAnalyzer()
    if kind=='http-json':return HttpJsonAnalyzer(config['url'],config.get('token_env','SHIXUN_MODEL_TOKEN'),config.get('allow_loopback',False))
    raise ValueError('unknown analyzer: '+kind)
