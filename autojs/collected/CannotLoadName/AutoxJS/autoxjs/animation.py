#-*-coding:utf-8;-*-
from time import time_ns
from typing import Optional
from .runner import CONFIG,runString
from .remotecaller import Context
def requestAutomation(remoteContext:Optional[Context]=None,mode:Optional[str]=None)->Optional[str]:
    """This function can request the automation service."""
    if remoteContext is None:
        if mode is None:
            return runString("auto();","%s-%d"%(CONFIG["auto_permission_title"],time_ns()))
        else:
            return runString("auto(%r);"%(str(mode),),"%s-%d"%(CONFIG["auto_permission_title"],time_ns()))
    elif mode is None:
        remoteContext.call("auto();")
    else:
        remoteContext.call("auto(autoMode);",autoMode=str(mode))
__all__=("CONFIG","requestAutomation")