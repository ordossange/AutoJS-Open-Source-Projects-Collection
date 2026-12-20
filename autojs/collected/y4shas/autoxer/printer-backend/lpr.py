import asyncio
import subprocess
import re

import async_timeout


class LPR:

    def __init__(self, file_bytes):
        self.file_bytes = file_bytes

    async def print(self, colour = False, b2b = False, timeout_s = 30):
        try:
            args = []
            if not colour:
                args.extend(["-o", "ColorModel=KGray"])
            if b2b:
                args.extend(["-o", "sides=two-sided-long-edge"])

            process = subprocess.Popen(["lp"] + args, stdin = subprocess.PIPE, stdout = subprocess.PIPE, stderr = subprocess.DEVNULL)
            process.stdin.write(self.file_bytes)
            stdout, _ = process.communicate()
            rid = re.match(r'request id is (.+) \(', stdout.decode()).group(1)
            print(f"received job id {rid}")
            async with async_timeout.timeout(timeout_s):
                while True:
                    output = subprocess.check_output(["lpstat", "-W", "all"]).decode()
                    if rid in output:
                        print("done printing {rid}")
                        return True
                    await asyncio.sleep(1)
        except:  # noqa
            return False
