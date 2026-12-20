var clientSocket=new java.net.Socket(%r,%d);
try{
    var inputReader=new java.io.BufferedReader(new java.io.InputStreamReader(clientSocket.getInputStream(),"utf-8"));
    try{
        var inputObject=JSON.parse(inputReader.readLine());
        var listenerName=inputObject.listener;
        var outputWriter=new java.io.PrintWriter(new java.io.BufferedWriter(new java.io.OutputStreamWriter(clientSocket.getOutputStream(),"utf-8")),true);
        try{
            var stopEmitter=events.emitter(threads.currentThread());
            stopEmitter.once("stop",function(){
                try{
                    try{
                        try{
                            events.broadcast.removeAllListeners(listenerName);
                        }
                        finally{
                            outputWriter.close();
                        }
                    }
                    finally{
                        inputReader.close();
                    }
                }
                finally{
                    clientSocket.close();
                }
            });
            try{
                events.broadcast.on(listenerName,function(){
                    try{
                        try{
                            try{
                                var outputArray=[];
                                for(var i of arguments){
                                    outputArray.push(i);
                                }
                                var outputString=JSON.stringify(outputArray);
                                try{
                                    outputWriter.println(outputString);
                                }
                                catch(error){
                                    events.broadcast.removeAllListeners(listenerName);
                                    stopEmitter.emit("stop");
                                }
                            }
                            catch(error){
                                events.broadcast.removeAllListeners(listenerName);
                                throw error;
                            }
                        }
                        catch(error){
                            stopEmitter.emit("stop");
                            throw error;
                        }
                    }
                    catch(error){
                        console.error("The event listener threw an error: %%s",String(error));
                    }
                });
                try{
                    var emitterName=inputObject.emitter;
                    threads.start(function(){
                        try{
                            var inputLine,inputArray;
                            while(true){
                                try{
                                    inputLine=inputReader.readLine();
                                }
                                catch(error){
                                    break;
                                }
                                if(inputLine){
                                    inputArray=JSON.parse(inputLine);
                                    if(Array.isArray(inputArray)){
                                        events.broadcast.emit.apply(events.broadcast,[emitterName].concat(inputArray));
                                    }
                                    else{
                                        break;
                                    }
                                }
                                else{
                                    break;
                                }
                            }
                        }
                        finally{
                            stopEmitter.emit("stop");
                        }
                    });
                }
                catch(error){
                    events.broadcast.removeAllListeners(listenerName);
                    throw error;
                }
            }
            catch(error){
                stopEmitter.removeAllListeners("stop");
                throw error;
            }
        }
        catch(error){
            outputWriter.close();
            throw error;
        }
    }
    catch(error){
        inputReader.close();
        throw error;
    }
}
catch(error){
    clientSocket.close();
    throw error;
}