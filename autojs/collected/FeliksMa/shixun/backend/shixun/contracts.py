"""Versioned boundaries shared by sources, analyzers and outputs."""
import hashlib
import json
from datetime import datetime, timezone

def canonical(value):
    return json.dumps(value, ensure_ascii=False, sort_keys=True, separators=(',', ':'))

def digest(value):
    return hashlib.sha256(canonical(value).encode()).hexdigest()

def timestamp(value):
    if not isinstance(value, str): raise ValueError('timestamp must be a string')
    parsed = datetime.fromisoformat(value.replace('Z', '+00:00'))
    if parsed.tzinfo is None: raise ValueError('timestamp requires timezone')
    return parsed.astimezone(timezone.utc)

def validate_message(value):
    required = {'id', 'source', 'account', 'conversation', 'sender', 'text', 'occurred_at'}
    if not isinstance(value, dict) or not required <= value.keys() or value.keys() - required - {'direction'}:
        raise ValueError('invalid message fields')
    for key in required:
        limit = 12000 if key == 'text' else 200
        if not isinstance(value[key], str) or not 0 < len(value[key]) <= limit:
            raise ValueError('invalid message field: '+key)
    if value.get('direction', 'received') not in ('received', 'sent'): raise ValueError('invalid direction')
    timestamp(value['occurred_at'])
    return {**value, 'direction': value.get('direction', 'received')}

def message_key(message):
    return digest([message[k] for k in ('source', 'account', 'conversation', 'id')])

def task_key(message, topic):
    return digest([message[k] for k in ('source', 'account', 'conversation')]+[topic])

def validate_decisions(decisions, pending, context):
    if not isinstance(decisions, list) or len(decisions) != len(pending): raise ValueError('one decision per pending message required')
    expected = {m['id'] for m in pending}
    available = {m['id'] for m in context}
    seen = set()
    for decision in decisions:
        if not isinstance(decision, dict): raise ValueError('decision must be object')
        mid = decision.get('message_id')
        if not isinstance(mid, str) or mid not in expected or mid in seen: raise ValueError('invalid decision message')
        seen.add(mid)
        if decision.get('action') not in ('upsert','complete','cancel','ignore','review'): raise ValueError('invalid action')
        confidence = decision.get('confidence')
        if type(confidence) not in (float,int) or not 0 <= confidence <= 1: raise ValueError('invalid confidence')
        refs=decision.get('evidence_ids')
        if not isinstance(refs,list) or not refs or any(not isinstance(x,str) for x in refs) or mid not in refs or not set(refs) <= available:
            raise ValueError('invalid evidence')
        for key in ('title','reason','topic_key'):
            if not isinstance(decision.get(key),str) or not 0<len(decision[key]) <= (1000 if key!='topic_key' else 200): raise ValueError('invalid '+key)
        if decision.get('priority') not in ('normal','high'): raise ValueError('invalid priority')
        if decision.get('due_at') is not None: timestamp(decision['due_at'])
    return decisions
