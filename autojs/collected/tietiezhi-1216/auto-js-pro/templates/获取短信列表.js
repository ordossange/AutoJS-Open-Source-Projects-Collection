var smsList = context.getContentResolver().query(
    android.provider.Telephony.Sms.CONTENT_URI,
    null,  // 所有列
    null,  // 所有短信
    null,
    "date DESC"  // 按时间倒序
);

while (smsList.moveToNext()) {
    let address = smsList.getString(smsList.getColumnIndex("address"));     // 发件人
    let body = smsList.getString(smsList.getColumnIndex("body"));           // 内容
    let date = smsList.getLong(smsList.getColumnIndex("date"));             // 时间戳
    let type = smsList.getInt(smsList.getColumnIndex("type"));              // 1=收 2=发
    let read = smsList.getInt(smsList.getColumnIndex("read"));              // 是否已读
    let status = smsList.getInt(smsList.getColumnIndex("status"));          // 状态码
    let threadId = smsList.getInt(smsList.getColumnIndex("thread_id"));     // 会话 ID
    let serviceCenter = smsList.getString(smsList.getColumnIndex("service_center")); // 服务中心地址

    console.log(`短信内容: ${body}`);
    console.log(`号码: ${address}`);
    console.log(`时间: ${new Date(date).toLocaleString()}`);
    console.log(`类型: ${type == 1 ? "收到" : "发送"}`);
    console.log(`是否已读: ${read}`);
    console.log(`状态: ${status}`);
    console.log(`线程ID: ${threadId}`);
    console.log(`服务中心: ${serviceCenter}`);
    console.log('---------------------------');
}
smsList.close();
