#-*-coding:utf-8;-*-
from typing import Iterable
def compressScript(originScript:Iterable[str])->str:
    """This function can be used to compress long JavaScript codes, making RPC calling faster."""
    result=[]
    for i in originScript:
        result.append(i.strip())
    return "".join(result)
__all__=("compressScript",)