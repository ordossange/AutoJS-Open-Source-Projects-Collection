let script = $files.read("./引擎测试2.js")

let scriptEngine = engines.execScript("测试脚本", script)


setInterval(() => {
    log($engines.all().length)
    log('scriptEngine', scriptEngine.getEngine().getSource())
}, 1000);