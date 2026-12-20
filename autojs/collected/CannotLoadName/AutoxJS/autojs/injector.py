#-*-coding:utf-8;-*-
from . import get_autox_js_client_script
from autoxjs import runString,forceStop
def startServer()->None:
    """This function is used to start running the server script of the "autojs" package."""
    runString(get_autox_js_client_script(),"autox-client")
def stopServer()->None:
    """This function is used to stop running the server script of the "autojs" package."""
    forceStop(("autox-client",),True)
__all__=("startServer","stopServer")