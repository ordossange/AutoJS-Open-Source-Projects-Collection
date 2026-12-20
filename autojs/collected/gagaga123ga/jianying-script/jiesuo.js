var jiesuo = {};
{
    jiesuo.jiesuo = function (t, e) { if (e.trim().length >= 6) { let i = `101.35.55.136/mxnew/TXmx2pro/jiesuoxxx.php?kami=${t}.txt&mima=${e}`, l = http.get(i).body.string(); alert(l) } else alert("请输入至少6位数密码") };
}
module.exports = jiesuo;
