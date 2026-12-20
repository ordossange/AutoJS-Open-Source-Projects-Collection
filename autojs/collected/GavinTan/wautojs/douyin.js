importClass(android.net.Uri);
importClass(android.provider.MediaStore);

// http://i.rcuts.com/update/247 http://api.rcuts.com/Video/DouYin.php

var urlRegex = /https?:\/\/[^\s'"]+/g;
var videoUrl = getClip().match(urlRegex);
// var videoUrl = "https://v.douyin.com/ihK7hd7c";

if (videoUrl == null) {
  toastLog("无效的链接");
  exit();
}

// var apiUrl = `https://api.aag.moe/api/dywsyjx?url=${videoUrl}`;
// var r = http.get(apiUrl, {
//   headers: { "Accept-Language": "zh-CN,zh;q=0.8,zh-TW;q=0.7" },
// });

var apiUrl = "http://api.rcuts.com/Video/DouYin.php";
var r = http.post(apiUrl, {
  url: videoUrl,
});

if (r.statusCode != 200) {
  toastLog(r.statusMessage);
  exit();
}

var data = r.body.json();
var downloadUrl = data.video_url[0];
var r = http.get(downloadUrl);
var uri = Uri.parse(downloadUrl);
var name = uri.getPath().split("/").filter(Boolean).pop();
var mime_type = uri.getQueryParameter("mime_type");
var fileName = `${name}.${mime_type ? mime_type.split("_")[1] : "mp4"}`;
var path = `/sdcard/DCIM/Camera/${fileName}`;

files.writeBytes(path, r.body.bytes());
media.scanFile(path);

toast(`${fileName} 下载成功`);
