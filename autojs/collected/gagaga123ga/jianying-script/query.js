var query = {};
{
    query.query = function (t) { var r = `101.35.55.136/mxnew/TXmx2pro/query.php?query=${t}.txt`; alert(http.get(r).body.string()) };
}
module.exports = query;
