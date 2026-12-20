"""Single-process coordinator. SQLite transactions make enqueue/replay durable."""
import hashlib,json,threading
from collections import defaultdict
from datetime import datetime,timedelta,timezone
from .contracts import canonical,digest,message_key,task_key,timestamp,validate_message,validate_decisions
from .storage import connect

class Pipeline:
    def __init__(self,path,analyzer,notifier,config=None):
        self.db=connect(path);self.analyzer=analyzer;self.notifier=notifier
        self.config=config or {};self.lock=threading.RLock()
        interval=self.config.get('interval_seconds',14400)
        if type(interval) is not int or interval<1:raise ValueError('interval_seconds must be positive integer')
        quiet=self.config.get('quiet_hours',[23,7])
        if len(quiet)!=2 or any(type(h) is not int or not 0<=h<=23 for h in quiet):raise ValueError('invalid quiet hours')
    def close(self):self.db.close()
    def allowed(self,account,conversation=None):
        accounts=self.config.get('allowed_accounts')
        if accounts is not None and account not in accounts:raise PermissionError('account not allowed')
        chats=self.config.get('allowed_conversations',{}).get(account)
        if chats is not None and conversation is not None and conversation not in chats:raise PermissionError('conversation not allowed')
    def ingest(self,items):
        if not isinstance(items,list) or not 1<=len(items)<=500:raise ValueError('batch size must be 1..500')
        messages=[validate_message(m) for m in items]
        for m in messages:self.allowed(m['account'],m['conversation'])
        accepted=duplicates=0
        with self.lock,self.db:
            for m in messages:
                key=message_key(m);fingerprint=digest(m)
                old=self.db.execute('SELECT fingerprint FROM messages WHERE key=?',(key,)).fetchone()
                if old:
                    if old['fingerprint']!=fingerprint:raise ValueError('message identity collision; send edits as new events')
                    duplicates+=1;continue
                self.db.execute('INSERT INTO messages(key,account,source,conversation,event_time,body,fingerprint) VALUES(?,?,?,?,?,?,?)',
                    (key,m['account'],m['source'],m['conversation'],timestamp(m['occurred_at']).timestamp(),canonical(m),fingerprint));accepted+=1
        return {'accepted':accepted,'duplicates':duplicates}
    def ingest_raw_report(self,raw,account):
        self.allowed(account)
        # Raw UI fragments are not normalized messages. Retain for a future parser.
        from .inputs import valid_report
        value=json.loads(raw)
        if not valid_report(value):raise ValueError('invalid phone report')
        self.allowed(account,value['chat'])
        key=hashlib.sha256(raw).hexdigest()
        scoped=digest([account,key])
        with self.lock,self.db:self.db.execute('INSERT OR IGNORE INTO raw_reports(id,account,body) VALUES(?,?,?)',(scoped,account,raw))
        return {'accepted':True,'report_id':key,'processing':'needs_parser'}
    def analyze_pending(self):
        processed=fallbacks=0
        with self.lock:
            groups=defaultdict(list)
            rows=self.db.execute('SELECT * FROM messages WHERE processed=0 ORDER BY event_time,key LIMIT 500').fetchall()
            for row in rows:groups[(row['source'],row['account'],row['conversation'])].append(row)
            for (source,account,chat),batch in groups.items():
                pending=[json.loads(r['body']) for r in batch]
                history=self.db.execute('SELECT body FROM messages WHERE source=? AND account=? AND conversation=? ORDER BY event_time DESC,key DESC LIMIT 50',(source,account,chat)).fetchall()
                context={m['id']:m for m in [json.loads(r['body']) for r in history]+pending}
                tasks=[json.loads(r['body']) for r in self.db.execute('SELECT body FROM tasks WHERE source=? AND account=? AND conversation=?',(source,account,chat))]
                analyzer_name=self.analyzer.name
                try:decisions=validate_decisions(self.analyzer.analyze(pending,list(context.values()),tasks),pending,list(context.values()))
                except Exception:
                    fallbacks+=len(pending);analyzer_name+=':fallback-review'
                    decisions=[{'message_id':m['id'],'topic_key':'review-'+m['id'],'action':'review','title':m['text'][:300],
                        'reason':'分析失败或输出不合法，保留原文待确认','priority':'normal','confidence':0,'due_at':None,'evidence_ids':[m['id']]} for m in pending]
                by_id={d['message_id']:d for d in decisions}
                with self.db:
                    for row,m in zip(batch,pending):
                        d=by_id[m['id']]
                        self._apply(m,d,context)
                        self.db.execute('UPDATE messages SET processed=1,decision=?,analyzer=? WHERE key=?',(canonical(d),analyzer_name,row['key']));processed+=1
        return {'processed':processed,'fallback_reviews':fallbacks}
    def _apply(self,m,d,context):
        action=d['action']
        if action=='ignore':return
        if d['confidence']<0.75:action='review'
        # Review candidates never overwrite confirmed tasks with the same topic.
        topic=('review-'+m['id']) if action=='review' else d['topic_key']
        key=task_key(m,topic)
        previous=self.db.execute('SELECT * FROM tasks WHERE key=?',(key,)).fetchone()
        if not previous and action in ('complete','cancel'):
            d={**d,'action':'review','confidence':0,'reason':'未找到对应事项，不能凭空确认完成或取消'}
            return self._apply(m,d,context)
        event_time=timestamp(m['occurred_at']).timestamp()
        if previous and (event_time,m['id']) <= (previous['event_time'],previous['event_id']):return
        before=json.loads(previous['body']) if previous else {}
        status={'upsert':'open','complete':'completed','cancel':'cancelled','review':'review'}[action]
        task={'id':key,'topic_key':topic,'account':m['account'],'source':m['source'],'conversation':m['conversation'],
            'title':before.get('title',d['title']) if action in ('complete','cancel') else d['title'],
            'status':status,'priority':d['priority'],'due_at':d.get('due_at') or before.get('due_at'),
            'reason':d['reason'],'updated_at':m['occurred_at'],
            'evidence':[{'message_id':ref,'text':context[ref]['text'],'sender':context[ref]['sender'],'occurred_at':context[ref]['occurred_at']} for ref in d['evidence_ids']]}
        self.db.execute('INSERT INTO tasks(key,account,source,conversation,body,event_time,event_id) VALUES(?,?,?,?,?,?,?) ON CONFLICT(key) DO UPDATE SET body=excluded.body,event_time=excluded.event_time,event_id=excluded.event_id',
            (key,m['account'],m['source'],m['conversation'],canonical(task),event_time,m['id']))
        self.db.execute('INSERT INTO changes(account,task_key,body) VALUES(?,?,?)',(m['account'],key,canonical(task)))
    def _meta(self,key,default='0'):
        row=self.db.execute('SELECT value FROM metadata WHERE key=?',(key,)).fetchone();return row[0] if row else default
    def _set_meta(self,key,value):self.db.execute('INSERT INTO metadata VALUES(?,?) ON CONFLICT(key) DO UPDATE SET value=excluded.value',(key,str(value)))
    def enqueue_digests(self,now):
        epoch=now.timestamp();interval=self.config.get('interval_seconds',14400)
        local=now.astimezone(timezone(timedelta(minutes=self.config.get('timezone_offset_minutes',480))))
        start,end=self.config.get('quiet_hours',[23,7]);hour=local.hour
        quiet=(start<=hour<end) if start<end else (hour>=start or hour<end) if start>end else False
        if quiet:return {'queued':0,'quiet':True}
        queued=0
        with self.lock,self.db:
            accounts=[r[0] for r in self.db.execute('SELECT DISTINCT account FROM changes')]
            for account in accounts:
                if epoch<float(self._meta('next:'+account)):continue
                cursor=int(self._meta('cursor:'+account))
                changes=self.db.execute('SELECT * FROM changes WHERE account=? AND seq>? ORDER BY seq',(account,cursor)).fetchall()
                if not changes:continue
                # Only the latest state of each changed task is shown in this digest.
                latest={r['task_key']:json.loads(r['body']) for r in changes}
                items=sorted(latest.values(),key=lambda t:(t['priority']!='high',timestamp(t['due_at']).timestamp() if t['due_at'] else float('inf'),t['id']))
                identifier=digest([account,cursor,changes[-1]['seq']])
                titles={'open':'待处理','completed':'已完成','cancelled':'已取消','review':'待确认'}
                lines=['拾讯定期摘要','采集覆盖范围：未知；未出现消息不表示没有消息。']
                for task in items:lines.append(f"- [{titles[task['status']]}] {task['title']} | {task['conversation']} | 截止：{task['due_at'] or '待确认'}")
                notification={'schema':1,'id':identifier,'account':account,'created_at':now.isoformat(),'title':f'{len(items)} 项新增或更新','coverage':'unknown','items':items,'text':'\n'.join(lines)}
                self.db.execute('INSERT OR IGNORE INTO outbox(id,account,body) VALUES(?,?,?)',(identifier,account,canonical(notification)))
                self._set_meta('cursor:'+account,changes[-1]['seq']);self._set_meta('next:'+account,epoch+interval);queued+=1
        return {'queued':queued,'quiet':False}
    def deliver_pending(self,now):
        sent=failed=0;epoch=now.timestamp()
        with self.lock:
            with self.db:self.db.execute("UPDATE outbox SET status='pending' WHERE status='sending' AND lease_until<=?",(epoch,))
            rows=self.db.execute("SELECT * FROM outbox WHERE status='pending' AND next_attempt<=? ORDER BY rowid LIMIT 20",(epoch,)).fetchall()
            for row in rows:
                with self.db:self.db.execute("UPDATE outbox SET status='sending',lease_until=? WHERE id=?",(epoch+120,row['id']))
                try:self.notifier.deliver(json.loads(row['body']))
                except Exception as error:
                    attempts=row['attempts']+1
                    with self.db:self.db.execute("UPDATE outbox SET status='pending',attempts=?,next_attempt=?,error=? WHERE id=?",(attempts,epoch+min(3600,30*2**min(attempts-1,7)),type(error).__name__,row['id']))
                    failed+=1
                else:
                    with self.db:self.db.execute("UPDATE outbox SET status='sent',attempts=attempts+1,error=NULL WHERE id=?",(row['id'],))
                    sent+=1
        return {'sent':sent,'failed':failed}
    def run_once(self,now=None):
        now=now or datetime.now(timezone.utc)
        if now.tzinfo is None:raise ValueError('now requires timezone')
        with self.lock:
            result={**self.analyze_pending(),**self.enqueue_digests(now)}
            # Quiet hours also suppress retries, not just new digests.
            result.update({'sent':0,'failed':0} if result['quiet'] else self.deliver_pending(now));return result
    def state(self):
        with self.lock:
            return {'schema':1,'tasks':[json.loads(r['body']) for r in self.db.execute('SELECT body FROM tasks ORDER BY account,key')],
                'messages':self.db.execute('SELECT COUNT(*) FROM messages').fetchone()[0],
                'pending_messages':self.db.execute('SELECT COUNT(*) FROM messages WHERE processed=0').fetchone()[0],
                'raw_reports_needing_parser':self.db.execute('SELECT COUNT(*) FROM raw_reports').fetchone()[0],
                'outbox':[dict(r) for r in self.db.execute('SELECT id,account,status,attempts,error FROM outbox')],
                'coverage':'unknown'}
