"""Delivery plug-ins. Default is a file; live transports require explicit enablement."""
import json,os,smtplib,ssl,tempfile
from pathlib import Path
from email.message import EmailMessage
from typing import Protocol
from .transport import post_json

class Notifier(Protocol):
    def deliver(self, notification): ...

def atomic_write(path,data):
    path=Path(path);path.parent.mkdir(parents=True,exist_ok=True)
    fd,tmp=tempfile.mkstemp(dir=path.parent)
    try:
        with os.fdopen(fd,'wb') as f:f.write(data);f.flush();os.fsync(f.fileno())
        os.replace(tmp,path)
    finally:
        if os.path.exists(tmp):os.unlink(tmp)

class FileNotifier:
    def __init__(self,directory):self.directory=Path(directory)
    def deliver(self,notification):
        atomic_write(self.directory/(notification['id']+'.json'),json.dumps(notification,ensure_ascii=False,indent=2).encode())

class WebhookNotifier:
    def __init__(self,url,token_env='SHIXUN_WEBHOOK_TOKEN',enabled=False,allow_loopback=False):
        self.url=url;self.token_env=token_env;self.enabled=enabled;self.allow_loopback=allow_loopback
    def deliver(self,n):
        if not self.enabled:raise RuntimeError('live_delivery_disabled')
        token=os.environ.get(self.token_env,'')
        post_json(self.url,n,{'Idempotency-Key':n['id'],**({'Authorization':'Bearer '+token} if token else {})},self.allow_loopback)

class SmtpNotifier:
    def __init__(self,config,directory,enabled=False):self.config=config;self.directory=Path(directory);self.enabled=enabled
    def deliver(self,n):
        cfg=self.config;mail=EmailMessage()
        mail['Subject']='拾讯：'+n['title'];mail['From']=cfg['from'];mail['To']=cfg['to']
        mail['Message-ID']='<'+n['id']+'@shixun.local>'
        mail.set_content(n['text'])
        if not self.enabled:
            atomic_write(self.directory/(n['id']+'.eml'),mail.as_bytes());return
        with smtplib.SMTP_SSL(cfg['host'],int(cfg.get('port',465)),timeout=10,context=ssl.create_default_context()) as smtp:
            username=os.environ.get(cfg.get('username_env','SHIXUN_SMTP_USERNAME'),'')
            password=os.environ.get(cfg.get('password_env','SHIXUN_SMTP_PASSWORD'),'')
            if username:smtp.login(username,password)
            smtp.send_message(mail)

def create_notifier(config,directory,enable_live=False):
    kind=config.get('type','file')
    if kind=='file':return FileNotifier(directory)
    if kind=='webhook':return WebhookNotifier(config['url'],config.get('token_env','SHIXUN_WEBHOOK_TOKEN'),enable_live,config.get('allow_loopback',False))
    if kind=='smtp':return SmtpNotifier(config,directory,enable_live)
    raise ValueError('unknown notifier: '+kind)
