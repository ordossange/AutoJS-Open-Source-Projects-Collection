"auto";

// 获取当前 app 的私有路径
let rootPath = context.getFilesDir().getParent(); // 等同于 /data/user/0/包名

let result = [];
result.push("当前应用内部目录遍历：");
result.push("根路径: " + rootPath);

// 递归函数
function listDir(dir, indent) {
    indent = indent || "";
    let filesList;
    try {
        filesList = files.listDir(dir);
    } catch (e) {
        result.push(indent + "[无法访问] " + dir);
        return;
    }

    if (!filesList || filesList.length === 0) {
        result.push(indent + "(空目录) " + dir);
        return;
    }

    for (let name of filesList) {
        let fullPath = files.join(dir, name);
        if (files.isDir(fullPath)) {
            result.push(indent + "📁 " + name + "/");
            listDir(fullPath, indent + "  ");
        } else {
            result.push(indent + "📄 " + name);
        }
    }
}

// 开始递归
listDir(rootPath);

// 写入外部文件保存
let outputPath = "/sdcard/app_internal_dirs.txt";
files.write(outputPath, result.join("\n"));

toast("内部目录结构已保存至：\n" + outputPath);
console.show();
console.log(result.join("\n"));
