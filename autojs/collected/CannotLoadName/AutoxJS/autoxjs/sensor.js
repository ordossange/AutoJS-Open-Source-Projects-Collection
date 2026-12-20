var clientSocket=new java.net.Socket(%r,%d);
try{
    var inputReader=new java.io.BufferedReader(new java.io.InputStreamReader(clientSocket.getInputStream(),"utf-8"));
    try{
        var inputObject=new org.json.JSONObject(inputReader.readLine());
        var sensorManager=context.getSystemService(context.SENSOR_SERVICE);
        var outputObject=new org.json.JSONObject();
        function replaceInfinite(value){
            if(Number.isFinite(value)){
                return value;
            }
            else{
                return outputObject.NULL;
            }
        }
        var outputWriter=new java.io.PrintWriter(new java.io.BufferedWriter(new java.io.OutputStreamWriter(clientSocket.getOutputStream(),"utf-8")),true);
        try{
            var stopEmitter=events.emitter(threads.currentThread());
            var sensorListener=new android.hardware.SensorEventListener({
                onSensorChanged:function(event){
                    try{
                        try{
                            try{
                                try{
                                    try{
                                        outputObject.put("accuracy",event.accuracy);
                                        outputObject.put("timestamp",event.timestamp);
                                        var outputArray=new org.json.JSONArray();
                                        for(var i=0;i<event.values.length;i++){
                                            outputArray.put(replaceInfinite(event.values[i]));
                                        }
                                        outputObject.put("values",outputArray);
                                        var outputString=outputObject.toString();
                                        try{
                                            outputWriter.println(outputString);
                                        }
                                        catch(error){
                                            stopEmitter.emit("stop");
                                        }
                                    }
                                    catch(error){
                                        sensorManager.unregisterListener(sensorListener);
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
                }
            });
            stopEmitter.once("stop",function(){
                try{
                    try{
                        try{
                            sensorManager.unregisterListener(sensorListener);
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
                sensorManager.registerListener(sensorListener,sensorManager.getDefaultSensor(android.hardware.Sensor["TYPE_"+inputObject.getString("type")]),inputObject.getInt("delay"),inputObject.getInt("latency"),new android.os.Handler(android.os.Looper.myLooper()));
                try{
                    threads.start(function(){
                        try{
                            inputReader.readLine();
                        }
                        catch(error){}
                        stopEmitter.emit("stop");
                    });
                }
                catch(error){
                    sensorManager.unregisterListener(sensorListener);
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