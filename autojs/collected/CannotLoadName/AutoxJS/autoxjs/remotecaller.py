#-*-coding:utf-8;-*-
from json import dumps,loads
from os.path import dirname,join
from socket import SocketType,socket
from time import time_ns
from typing import Any,Optional
from .compressor import compressScript
from .runner import CONFIG,bindAvailablePort,runString
REMOTE_CALLER=compressScript(open(join(dirname(__spec__.origin),"remotecaller.js"),"r",encoding="utf-8"))
class Context:
    """This class is used to call JavaScript codes like RPC."""
    _clientSocket:Optional[SocketType]
    def __init__(self)->None:
        """This constructor doesn't initialize the JavaScript context."""
        self._clientSocket=None
    def __enter__(self):
        """The context manager is used to automatically initialize the JavaScript context."""
        self.open()
        return self
    def __setitem__(self,key:str,value:Any)->None:
        """Setting an item of this object will add the property to the "this" object in the JavaScript context."""
        self.set(key,value)
    def __call__(self,script:str)->Any:
        """Calling this object will execute the JavaScript expression in the context and return its value."""
        return self.eval(script)
    def __getitem__(self,key:str)->Any:
        """Getting an item from this object will query the property value from the "this" object in the JavaScript context."""
        return self.get(key)
    def __delitem__(self,key:str)->None:
        """Deleting an item from this object will delete the property or method from the "this" object in the JavaScript context."""
        self.delete(key)
    def __exit__(self,exc_type,exc_val,exc_tb):
        """The context manager is used to automatically close the JavaScript context."""
        self.close()
        return False
    def __del__(self)->None:
        """This finalizer can close the JavaScript context. However, you had better close it manually or use the context manager."""
        tempSocket=self._clientSocket
        if tempSocket is not None:
            try:
                tempSocket.sendall(b"{}\n")
            except OSError:
                pass
            try:
                tempSocket.close()
            except OSError:
                pass
    def open(self)->str:
        """This method must be called before any other methods to initialize the JavaScript context."""
        if self._clientSocket is not None:
            raise AttributeError("The context has already been opened")
        with socket() as serverSocket:
            serverPort=bindAvailablePort(serverSocket,1)
            result=runString(REMOTE_CALLER%(CONFIG["script_host_name"],serverPort),"%s-%d"%(CONFIG["remote_caller_title"],time_ns()))
            self._clientSocket=serverSocket.accept()[0]
        return result
    def set(self,key:str,value:Any)->None:
        """This method is used to add a property to the "this" object in the JavaScript context."""
        if self._clientSocket is None:
            raise AttributeError("The context hasn't been opened yet")
        self._clientSocket.sendall((dumps({"key":str(key),"value":value},ensure_ascii=False,allow_nan=False,separators=(",",":"))+"\n").encode("utf-8"))
    def setMethod(self,name:str,method:str,*args:str)->None:
        """This method is used to add a callable method to the "this" object in the JavaScript context."""
        if self._clientSocket is None:
            raise AttributeError("The context hasn't been opened yet")
        keys=[]
        for i in args:
            keys.append(str(i))
        self._clientSocket.sendall((dumps({"keys":keys,"name":str(name),"target":str(method)},ensure_ascii=False,allow_nan=False,separators=(",",":"))+"\n").encode("utf-8"))
        with self._clientSocket.makefile("r",encoding="utf-8") as socketReader:
            result=loads(socketReader.readline())
        if "error" in result:
            raise ValueError("While registering the method, an error was thrown: %s"%(result["error"],))
    def call(self,function:str,**kwargs:Any)->Any:
        """This method is used to pass a string as an anonymous function, execute it in the JavaScript context and return its value."""
        if self._clientSocket is None:
            raise AttributeError("The context hasn't been opened yet")
        keys=[]
        values=[]
        for i,j in kwargs.items():
            keys.append(str(i))
            values.append(j)
        self._clientSocket.sendall((dumps({"args":values,"keys":keys,"target":str(function)},ensure_ascii=False,allow_nan=False,separators=(",",":"))+"\n").encode("utf-8"))
        with self._clientSocket.makefile("r",encoding="utf-8") as socketReader:
            result=loads(socketReader.readline())
        if "result" in result:
            return result["result"]
        elif "error" in result:
            raise ValueError("The JavaScript function threw an error: %s"%(result["error"],))
    def callMethod(self,name:str,*args:Any)->Any:
        """This method is used to execute a method in the "this" object in the JavaScript context and return its value."""
        if self._clientSocket is None:
            raise AttributeError("The context hasn't been opened yet")
        values=[]
        for i in args:
            values.append(i)
        self._clientSocket.sendall((dumps({"args":values,"name":str(name)},ensure_ascii=False,allow_nan=False,separators=(",",":"))+"\n").encode("utf-8"))
        with self._clientSocket.makefile("r",encoding="utf-8") as socketReader:
            result=loads(socketReader.readline())
        if "result" in result:
            return result["result"]
        elif "error" in result:
            raise ValueError("The JavaScript method threw an error: %s"%(result["error"],))
    def eval(self,script:str)->Any:
        """This method is used to execute a JavaScript expression in the context and return its value."""
        return self.call("return eval(string);",string=str(script))
    def get(self,key:str)->Any:
        """This method is used to query a property value from the "this" object in the JavaScript context."""
        if self._clientSocket is None:
            raise AttributeError("The context hasn't been opened yet")
        self._clientSocket.sendall((dumps({"key":str(key),"query":True},ensure_ascii=False,allow_nan=False,separators=(",",":"))+"\n").encode("utf-8"))
        with self._clientSocket.makefile("r",encoding="utf-8") as socketReader:
            result=loads(socketReader.readline())
        if "result" in result:
            return result["result"]
        elif "error" in result:
            raise KeyError("During the query, an error was thrown: %s"%(result["error"],))
    def delete(self,keyorname:str)->None:
        """This method is used to delete a property or method from the "this" object in the JavaScript context."""
        if self._clientSocket is None:
            raise AttributeError("The context hasn't been opened yet")
        self._clientSocket.sendall((dumps({"key":str(keyorname),"query":False},ensure_ascii=False,allow_nan=False,separators=(",",":"))+"\n").encode("utf-8"))
    def close(self)->None:
        """This method is used to close the JavaScript context."""
        tempSocket=self._clientSocket
        if tempSocket is None:
            raise AttributeError("The context hasn't been opened yet")
        try:
            tempSocket.sendall(b"{}\n")
        except OSError:
            pass
        tempSocket.close()
        self._clientSocket=None
__all__=("CONFIG","Context")