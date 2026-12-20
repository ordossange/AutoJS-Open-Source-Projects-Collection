import argparse,json,os,threading
from datetime import datetime,timezone
from pathlib import Path
from . import __version__
from .analyzers import create_analyzer
from .notifiers import create_notifier
from .pipeline import Pipeline
from .inputs import load_messages
from .contracts import timestamp
from .api import make_server

def main():
    parser=argparse.ArgumentParser(description='拾讯模块化消息整理实验后端')
    parser.add_argument('--version',action='version',version=__version__)
    parser.add_argument('--config',default='config.example.json')
    parser.add_argument('--data',default='runtime')
    parser.add_argument('--enable-live-delivery',action='store_true',help='Explicitly enable configured webhook/SMTP delivery; file output remains local')
    commands=parser.add_subparsers(dest='command',required=True)
    ingest=commands.add_parser('ingest');ingest.add_argument('file')
    once=commands.add_parser('once');once.add_argument('--now')
    commands.add_parser('state')
    serve=commands.add_parser('serve');serve.add_argument('--bind',default='127.0.0.1');serve.add_argument('--port',type=int,default=8765)
    args=parser.parse_args();config=json.loads(Path(args.config).read_text(encoding='utf-8'))
    data=Path(args.data);pipeline=Pipeline(data/'shixun.sqlite3',create_analyzer(config.get('analyzer',{})),create_notifier(config.get('notifier',{}),data/'deliveries',args.enable_live_delivery),config)
    try:
        if args.command=='ingest':result=pipeline.ingest(load_messages(args.file))
        elif args.command=='once':result=pipeline.run_once(timestamp(args.now) if args.now else None)
        elif args.command=='state':result=pipeline.state()
        else:
            server=make_server(pipeline,os.environ.get('SHIXUN_API_TOKEN',''),config.get('raw_report_account','demo'),args.bind,args.port)
            stop=threading.Event()
            def work():
                while not stop.is_set():
                    try:pipeline.run_once()
                    except Exception as e:print(json.dumps({'worker_error':type(e).__name__}))
                    stop.wait(10)
            worker=threading.Thread(target=work,daemon=True);worker.start()
            print(json.dumps({'listening':f'{args.bind}:{args.port}','version':__version__,'coverage':'unknown','live_delivery':args.enable_live_delivery}))
            try:server.serve_forever()
            except KeyboardInterrupt:pass
            finally:server.server_close();stop.set();worker.join()
            return
        print(json.dumps(result,ensure_ascii=False,indent=2))
    finally:pipeline.close()

if __name__=='__main__':main()
