var clientSocket=new java.net.Socket(%r,%d);
try{
    var inputReader=new java.io.BufferedReader(new java.io.InputStreamReader(clientSocket.getInputStream(),"utf-8"));
    try{
        var inputObject=new org.json.JSONObject(inputReader.readLine());
        var locationManager=context.getSystemService(context.LOCATION_SERVICE);
        var locationProvider=android.location.LocationManager[inputObject.getString("provider")+"_PROVIDER"];
        if(locationManager.isProviderEnabled(locationProvider)){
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
                var locationListener=new android.location.LocationListener({
                    onLocationChanged:function(location){
                        try{
                            try{
                                try{
                                    try{
                                        try{
                                            outputObject.put("accuracy",replaceInfinite(location.getAccuracy()));
                                            outputObject.put("altitude",replaceInfinite(location.getAltitude()));
                                            outputObject.put("bearing",replaceInfinite(location.getBearing()));
                                            outputObject.put("bearing_accuracy",replaceInfinite(location.getBearingAccuracyDegrees()));
                                            outputObject.put("latitude",replaceInfinite(location.getLatitude()));
                                            outputObject.put("longitude",replaceInfinite(location.getLongitude()));
                                            var providerValue=location.getProvider();
                                            if(providerValue==null){
                                                outputObject.put("provider",outputObject.NULL);
                                            }
                                            else{
                                                outputObject.put("provider",providerValue);
                                            }
                                            var extrasValue=location.getExtras();
                                            var satellitesValue;
                                            try{
                                                satellitesValue=extrasValue.getInt("satellites");
                                            }
                                            catch(error){
                                                satellitesValue=outputObject.NULL;
                                            }
                                            outputObject.put("satellites",satellitesValue);
                                            outputObject.put("speed",replaceInfinite(location.getSpeed()));
                                            outputObject.put("speed_accuracy",replaceInfinite(location.getSpeedAccuracyMetersPerSecond()));
                                            outputObject.put("time",location.getTime());
                                            outputObject.put("vertical_accuracy",replaceInfinite(location.getVerticalAccuracyMeters()));
                                            var outputString=outputObject.toString();
                                            try{
                                                outputWriter.println(outputString);
                                            }
                                            catch(error){
                                                stopEmitter.emit("stop");
                                            }
                                        }
                                        catch(error){
                                            locationManager.removeUpdates(locationListener);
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
                                locationManager.removeUpdates(locationListener);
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
                    locationManager.requestLocationUpdates(locationProvider,inputObject.getLong("delay"),inputObject.getDouble("distance"),locationListener,android.os.Looper.myLooper());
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
                        locationManager.removeUpdates(locationListener);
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
        else{
            throw new Error("The location provider isn't enabled.");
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