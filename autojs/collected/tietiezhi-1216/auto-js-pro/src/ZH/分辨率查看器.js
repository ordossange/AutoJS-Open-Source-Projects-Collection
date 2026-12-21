// console.log("手机分辨率为:"+device.width + "*" + device.height);
"ui";
$ui.layout(
  <frame>
    <text
      id="example"
      textSize="30sp"
      textColor="#000000"
      gravity="center_horizontal"
      marginTop="10"
      text="分辨率获取工具"
    />
    <text
      id="finalresult"
      textSize="30sp"
      textColor="#000000"
      gravity="center_horizontal"
      marginTop="230"
      text=""
    />
    <button
      id="leftbutton"
      bg="#4e6ff2"
      w="150"
      h="50"
      marginLeft="30"
      marginTop="500"
      text="获取手机分辨率"
    />
    <button
      id="Reftbutton"
      bg="#4e6ff2"
      w="150"
      h="50"
      marginLeft="215"
      marginTop="500"
      text="复制当前信息"
    />
  </frame>
);
$ui.leftbutton.on("click", () => {
  ui.finalresult.setText("手机分辨率为:" + device.width + "*" + device.height);
});
$ui.Reftbutton.on("click", () => {
  let str = ui.finalresult.text();
  if (str) {
    setClip("");
    setClip(str);
    getClip();
    toast("复制成功");
  } else {
    toast("请先获取分辨率后再点击复制");
  }
});
