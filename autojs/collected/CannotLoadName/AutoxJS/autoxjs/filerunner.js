var clientSocket=new java.net.Socket(%r,%d);
try{
    var inputReader=new java.io.BufferedReader(new java.io.InputStreamReader(clientSocket.getInputStream(),"utf-8"));
    try{
        var inputObject=new org.json.JSONObject(inputReader.readLine());
    }
    finally{
        inputReader.close();
    }
}
finally{
    clientSocket.close();
}
engines.execScriptFile(inputObject.getString("file"),{path:inputObject.getString("path")});