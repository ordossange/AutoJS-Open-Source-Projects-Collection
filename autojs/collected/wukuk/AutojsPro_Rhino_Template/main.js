toastLog('Hello, Auto.js ' + $app.autojs.versionName);

console.show();

http.get("www.baidu.com", {}, function (res, err) {
  if (err) {
    console.error(err);
    return;
  }
  if (!res) {
    console.error("HTTP request returned no response");
    return;
  }
  log("code = " + res.statusCode);
  log("html = " + res.body.string());
});
