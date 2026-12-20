#-*-coding:utf-8;-*-
from copy import deepcopy
from json import dumps,loads
from os.path import dirname,join
from socket import SocketType,socket
from threading import Lock,Thread
from time import time_ns
from typing import Any,Callable,Dict,List,Optional
from warnings import warn
from .compressor import compressScript
from .runner import CONFIG,bindAvailablePort,runString
from .remotecaller import Context
EVENT_PROXY=compressScript(open(join(dirname(__spec__.origin),"eventproxy.js"),"r",encoding="utf-8"))
def eventProxyMain(callbackLock:Lock,endCallbackLock:Lock,callback:List[Callable[...,None]],endCallback:List[Callable[[],None]],tempSocket:SocketType,arguments:Dict[str,str])->None:
    """This function is used inside the EventProxy class for the thread."""
    tempCallback=[]
    tempList=[]
    with tempSocket as clientSocket:
        clientSocket.sendall((dumps(arguments,ensure_ascii=False,allow_nan=False,separators=(",",":"))+"\n").encode("utf-8"))
        with clientSocket.makefile("r",encoding="utf-8") as socketReader:
            while True:
                try:
                    inputLine=socketReader.readline()
                except OSError:
                    break
                else:
                    if inputLine.endswith("\n"):
                        inputList=loads(inputLine)
                        with callbackLock:
                            tempCallback.extend(callback)
                        for i in tempCallback:
                            for j in inputList:
                                tempList.append(deepcopy(j))
                            try:
                                i(*tempList)
                            except Exception as error:
                                warn("A callback function raised a %s: %s"%(type(error).__name__,str(error)))
                            tempList.clear()
                        tempCallback.clear()
                    else:
                        break
    with endCallbackLock:
        tempCallback.extend(endCallback)
    for i in tempCallback:
        try:
            i()
        except Exception as error:
            warn("An end callback function raised a %s: %s"%(type(error).__name__,str(error)))
class EventProxy:
    """This class is used to emit and listen to broadcasts in Auto.js and AutoX.js."""
    _mainLock:Lock
    _callbackLock:Lock
    _endCallbackLock:Lock
    _callback:List[Callable[...,None]]
    _endCallback:List[Callable[[],None]]
    _clientSocket:Optional[SocketType]
    def __init__(self)->None:
        """This constructor doesn't start the event proxy."""
        self._mainLock=Lock()
        self._callbackLock=Lock()
        self._endCallbackLock=Lock()
        self._callback=[]
        self._endCallback=[]
        self._clientSocket=None
    def __del__(self)->None:
        """This finalizer can close the event proxy. However, you had better close it manually."""
        tempSocket=self._clientSocket
        if tempSocket is not None:
            try:
                tempSocket.sendall(b"{}\n")
            except OSError:
                pass
    def addCallback(self,callback:Callable[...,None])->Callable[...,None]:
        """This method is used to add event listener callbacks."""
        with self._callbackLock:
            self._callback.append(callback)
        return callback
    def clearCallbacks(self)->None:
        """This method is used to remove all event listener callbacks."""
        with self._callbackLock:
            self._callback.clear()
    def addEndCallback(self,endCallback:Callable[[],None])->Callable[[],None]:
        """This method is used to add callbacks executed after closing the event proxy."""
        with self._endCallbackLock:
            self._endCallback.append(endCallback)
        return endCallback
    def clearEndCallbacks(self)->None:
        """This method is used to remove all callbacks executed after closing the event proxy."""
        with self._endCallbackLock:
            self._endCallback.clear()
    def start(self,listenerName:str=CONFIG["default_listener_name"],emitterName:str=CONFIG["default_emitter_name"])->str:
        """This method is used to start the event proxy."""
        with self._mainLock:
            if self._clientSocket is not None:
                raise AttributeError("The event proxy has already been started")
            with socket() as serverSocket:
                serverPort=bindAvailablePort(serverSocket,1)
                result=runString(EVENT_PROXY%(CONFIG["script_host_name"],serverPort),"%s-%d"%(CONFIG["event_proxy_title"],time_ns()))
                clientSocket=serverSocket.accept()[0]
            try:
                Thread(target=eventProxyMain,args=(self._callbackLock,self._endCallbackLock,self._callback,self._endCallback,clientSocket,{"emitter":str(emitterName),"listener":str(listenerName)})).start()
            except Exception as error:
                clientSocket.close()
                raise error
            self._clientSocket=clientSocket
        return result
    def emit(self,*args:Any)->None:
        """This method is used to emit events into Auto.js and AutoX.js."""
        sendArgs=[]
        for i in args:
            sendArgs.append(i)
        with self._mainLock:
            tempSocket=self._clientSocket
            if tempSocket is None:
                raise AttributeError("The event proxy hasn't been started yet")
            tempSocket.sendall((dumps(sendArgs,ensure_ascii=False,allow_nan=False,separators=(",",":"))+"\n").encode("utf-8"))
    def stop(self)->None:
        """This method is used to close the event proxy."""
        with self._mainLock:
            tempSocket=self._clientSocket
            if tempSocket is None:
                raise AttributeError("The event proxy hasn't been started yet")
            try:
                tempSocket.sendall(b"{}\n")
            except OSError:
                pass
            self._clientSocket=None
def emitEvent(remoteContext:Context,name:str,*args:Any)->None:
    """This function is used to simply emit broadcasts into Auto.js and AutoX.js."""
    sendArgs=[str(name)]
    for i in args:
        sendArgs.append(i)
    remoteContext.call("events.broadcast.emit.apply(events.broadcast,emitArgs);",emitArgs=sendArgs)
__all__=("CONFIG","EventProxy","emitEvent")