import os
import json
import uuid
import asyncio
from io import BytesIO
from dataclasses import dataclass, field

import aiohttp
import aiohttp_cors
import pypdf
import qrcode
from aiohttp import web, WSMessage
from aiohttp.web_request import Request
from aiohttp.web import WebSocketResponse
from pyngrok import ngrok

from idqueue import IDQueue
from lpr import LPR


ngrok.set_auth_token(os.getenv("NGROK_API_KEY"))

ngrok_tunnel = ngrok.connect("1337").public_url

printing: "IDQueue[PrintTask]" = IDQueue()


class Null:
    pass


# add print functions
@dataclass
class PrintTask:
    id: str
    name: str
    pages: int
    colour: bool
    b2b: bool
    file: bytes = field(default_factory = lambda: None)
    socket: WebSocketResponse = field(default_factory = lambda: None)

    async def send(self, data):
        if self.connected and not self.socket._closed:  # noqa
            await self.socket.send_json(data)

    @property
    def connected(self):
        return isinstance(self.socket, WebSocketResponse)

    async def print(self):
        lp = LPR(self.file)
        await asyncio.sleep(min(self.pages, 5) * 3)
        return await lp.print()

    async def print_2(self):
        await asyncio.sleep(min(self.pages, 5) * 5)
        return True


def parsepdf(pdf_bytes):
    inpdf = pypdf.PdfReader(BytesIO(pdf_bytes))
    pages = len(inpdf.pages)
    writer = pypdf.PdfWriter()
    writer.add_page(inpdf.pages[0])
    with BytesIO() as bytes_stream:
        writer.write(bytes_stream)
        return pages, bytes_stream.getvalue()


def generate_qr(url):
    img = qrcode.make(url)
    with BytesIO() as bytes_stream:
        img.save(bytes_stream)
        return bytes_stream.getvalue()


async def http_handler(request):
    return web.FileResponse('./dist/index.html')


async def upload(request: Request):  # verify name,pages,pdf
    try:
        name = request.query["name"]
        colour = request.query["colour"] == "true"
        b2b = request.query["b2b"] == "true"
        pages = int(request.query["pages"])
        print(f"Recived Task : {request.query_string}")
        uid = str(uuid.uuid4().hex)
        _, file = parsepdf(await request.read())
        printing.put(uid, PrintTask(id = uid, pages = pages, name = name[:10], colour = colour, b2b = b2b, file = file))
        await update_queue_positions()
        return web.json_response({"result": "success", "id": uid})
    except Exception as err:
        print(err)
        return web.json_response({"error": "an error occurred"}, status = 503)


def get_task(uid):
    for i, task in enumerate(printing):
        if task.id == uid:
            return task, i
    else:
        return None, None


async def websocket_handler(request):
    ws = WebSocketResponse()
    await ws.prepare(request)
    uid = None
    try:
        async for msg in ws:
            msg: WSMessage = msg
            if msg.type == aiohttp.WSMsgType.TEXT:
                data = json.loads(msg.data)
                if data["id"]:
                    event = data.get("event", None)
                    if event == "subscribe":
                        if uid:
                            await ws.send_json({"status": "error_resubscribe", "message": "already subscribed"})
                            continue
                        task = printing[data["id"]]
                        if not task:
                            await ws.send_json({"status": "error_invalid_id", "message": "invalid ID"})
                            break
                        task.socket = ws
                        await task.send({"status": "configured"})
                        print(data["id"], "connected")
                        uid = data["id"]
                    elif event == "cancel":
                        if data.get("id", Null) != uid:
                            await ws.send_json({"status": "error_not_subscribed", "message": "not subscribed"})
                            continue
                        task, position = get_task(uid)
                        print("cancelled", task.id)
                        if not task:
                            await ws.send_json({"status": "error", "message": "invalid ID"})
                            continue
                        if position == 0:
                            await ws.send_json({"status": "cancel_error", "message": "cannot cancel task while printing"})
                            continue
                        printing.remove(uid)
                        await ws.send_json({"status": "cancel_success", "message": "print cancelled"})
                    else:
                        await ws.send_json({"status": "error_invalid_event", "message": "invalid event"})
                else:
                    await ws.send_json({"status": "error", "message": "ID required"})
                    break
                await update_queue_positions()
            elif msg.type == aiohttp.WSMsgType.ERROR:
                print('ws connection closed with exception %s' % ws.exception())
            else:
                print(msg)
    finally:
        await ws.close()
        print(f"{uid} disconnected")


async def update_queue_positions():
    total = 0
    for pos, task in enumerate(printing, start = 0):  # noqa
        total += task.pages
        await task.send({"position": pos, "status": "queued" if pos != 0 else "printing", "pagesRear": total})


async def print_loop():
    while True:
        if not printing:
            await asyncio.sleep(3)
            continue
        _, task = printing.peek()
        print(task.id, task.pages)
        if await task.print_2():
            await task.send({"status": "completed"})
            print(f"done printing {task.id}")
        else:
            await task.send({"status": "print_error"})
        printing.get()
        await update_queue_positions()
        # task.connected and await task.socket.close()


async def websocket_handler_man(request):
    ws = WebSocketResponse()
    await ws.prepare(request)
    try:
        # async for msg in ws:
        #     pass
        while True:
            response = []
            total = 0
            for task in printing:
                total += task.pages
                response.append({"name": task.name, "pages": task.pages, "pagesBehind": total})
            await ws.send_json(response)
            await asyncio.sleep(3)
    finally:
        await ws.close()


admin_socket: WebSocketResponse = None  # noqa


async def websocket_handler_admin(request):
    global admin_socket
    ws = WebSocketResponse()
    await ws.prepare(request)
    if admin_socket is not None:
        await ws.send_json({"error": "already connected"})
        await ws.close()
        return
    admin_socket = ws
    try:
        async for msg in ws:
            msg: WSMessage = msg
            if msg.type == aiohttp.WSMsgType.TEXT:
                data = json.loads(msg.data)
                if data.get("event", "cancel"):
                    if task := printing.remove(data.get("id", None)):
                        await task.send({"status": "cancel_success", "message": "print cancelled"})

            elif msg.type == aiohttp.WSMsgType.ERROR:
                print('ws connection closed with exception %s' % ws.exception())
            else:
                print(msg)

    finally:
        admin_socket = None
        await ws.close()


async def admin_loop():
    global admin_socket
    while True:
        if admin_socket is None:
            await asyncio.sleep(1)
            continue
        response = []
        total = 0
        for task in printing:
            total += task.pages
            response.append({"name": task.name, "pages": task.pages, "pagesBehind": total, "id": task.id})
        await admin_socket.send_json(response)
        await asyncio.sleep(1)


async def scan_url(_):
    return web.Response(text = ngrok_tunnel)


async def scan_qr(_):
    return web.Response(body = generate_qr(ngrok_tunnel), headers = {'content-type': 'image/png'})


def get_content_type_from_filename(name):
    if name.endswith('.html'):
        return 'text/html'
    if name.endswith('.js'):
        return 'application/javascript'
    if name.endswith(".css"):
        return "text/css"
    return "text/plain"


async def assets(req):
    path = req.url.path
    return web.FileResponse(path = "./dist" + path, headers = {
        "content-type": get_content_type_from_filename(path)
    })


async def favicon(_):
    return web.FileResponse(path = "./dist/favicon.ico", headers = {
        "content-type": "image/x-icon"
    })


def create_runner():
    app = web.Application(client_max_size = 157_286_400)
    app.add_routes([
        web.get('/', http_handler),
        web.get('/ws', websocket_handler),
        web.get('/ws/display', websocket_handler_man),
        web.get('/ws/admin', websocket_handler_admin),
        web.post('/upload', upload),
        web.get('/scan', scan_url),
        web.get('/scan/qr', scan_qr),
        web.get("/assets/{path:.*}", assets),
        web.get("/favicon.ico", favicon)
    ])
    cors = aiohttp_cors.setup(app, defaults = {
        "*": aiohttp_cors.ResourceOptions(
            allow_credentials = True,
            expose_headers = "*",
            allow_headers = "*"
        )
    })
    for route in list(app.router.routes()):
        cors.add(route)

    return web.AppRunner(app)


async def start_server(host = "127.0.0.1", port = 1337):
    runner = create_runner()
    await runner.setup()
    site = web.TCPSite(runner, host, port)
    await site.start()

    print(f"server running on {host}:{port}")
    await asyncio.gather(*map(asyncio.create_task, [print_loop(), admin_loop()]))
    # await asyncio.create_task(print_loop())
    # await asyncio.create_task(admin_loop())


if __name__ == "__main__":
    loop = asyncio.get_event_loop()
    loop.run_until_complete(start_server("0.0.0.0"))
    loop.run_forever()
