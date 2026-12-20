auto.waitFor();

// 组合限制条件：包名 + 类名 + 可点击 + 可见 + 描述包含指定文本
let btnCollection = packageName("com.tencent.mm")
    .className("android.widget.Button")
    .clickable(true)
    .visibleToUser(true)
    .descContains("点按两次并按住可长按") // 限制描述中包含指定长按提示文本
    .find();

log("========================================");
log("【测试结果】共匹配到 " + btnCollection.length + " 个满足条件的 Button 节点");
log("========================================");

btnCollection.forEach((node, index) => {
    let desc = node.desc() || "(无 desc)";
    let text = node.text() || "(无 text)";
    let bounds = node.bounds();

    log(`[节点 ${index + 1}]`);
    log(`  ├─ desc  : ${desc}`);
    log(`  ├─ text  : ${text}`);
    log(`  └─ bounds: [${bounds.left}, ${bounds.top}][${bounds.right}, ${bounds.bottom}]`);
});