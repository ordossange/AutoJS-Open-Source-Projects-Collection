var jsonStr = files.read("settings.json");
console.log(jsonStr);
var settings = JSON.parse(jsonStr);
console.log(settings.authors);

var t1 = http.get("https://ip-api.com/json/218.244.151.36?lang=zh-CN");
console.log(t1.body.string());
