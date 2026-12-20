var clientSocket=new java.net.Socket(%r,%d);
try{
    var inputReader=new java.io.BufferedReader(new java.io.InputStreamReader(clientSocket.getInputStream(),"utf-8"));
    try{
        var inputObject=new org.json.JSONObject(inputReader.readLine());
        var sampleRate=inputObject.getInt("samplerate");
        var audioChannel=android.media.AudioFormat["CHANNEL_"+inputObject.getString("channel")];
        var audioFormat=android.media.AudioFormat["ENCODING_"+inputObject.getString("format")];
        var bufferSize=Math.ceil(inputObject.getDouble("buffermulti")*android.media.AudioRecord.getMinBufferSize(sampleRate,audioChannel,audioFormat));
        var audioRecorder=new android.media.AudioRecord(android.media.MediaRecorder.AudioSource[inputObject.getString("source")],sampleRate,audioChannel,audioFormat,bufferSize);
        try{
            audioRecorder.setPositionNotificationPeriod(Math.floor(inputObject.getDouble("bufferratio")*audioRecorder.getBufferSizeInFrames()));
            var outputBytes=java.nio.ByteBuffer.allocateDirect(bufferSize);
            var outputStream=java.nio.channels.Channels.newChannel(clientSocket.getOutputStream());
            try{
                var stopEmitter=events.emitter(threads.currentThread());
                var recorderListener=new android.media.AudioRecord.OnRecordPositionUpdateListener({
                    onPeriodicNotification:function(recorder){
                        try{
                            try{
                                try{
                                    try{
                                        try{
                                            try{
                                                var outputLength=recorder.read(outputBytes,bufferSize,recorder.READ_NON_BLOCKING);
                                                if(outputLength>0){
                                                    outputBytes.position(0);
                                                    outputBytes.limit(outputLength);
                                                    try{
                                                        outputStream.write(outputBytes);
                                                    }
                                                    catch(error){
                                                        stopEmitter.emit("stop");
                                                    }
                                                }
                                            }
                                            catch(error){
                                                audioRecorder.stop();
                                                throw error;
                                            }
                                        }
                                        catch(error){
                                            stopEmitter.removeAllListeners("stop");
                                            throw error;
                                        }
                                    }
                                    catch(error){
                                        outputStream.close();
                                        throw error;
                                    }
                                }
                                catch(error){
                                    audioRecorder.release();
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
                                try{
                                    audioRecorder.stop();
                                }
                                finally{
                                    outputStream.close();
                                }
                            }
                            finally{
                                audioRecorder.release();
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
                    audioRecorder.setRecordPositionUpdateListener(recorderListener,new android.os.Handler(android.os.Looper.myLooper()));
                    audioRecorder.startRecording();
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
                        audioRecorder.stop();
                        throw error;
                    }
                }
                catch(error){
                    stopEmitter.removeAllListeners("stop");
                    throw error;
                }
            }
            catch(error){
                outputStream.close();
                throw error;
            }
        }
        catch(error){
            audioRecorder.release();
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