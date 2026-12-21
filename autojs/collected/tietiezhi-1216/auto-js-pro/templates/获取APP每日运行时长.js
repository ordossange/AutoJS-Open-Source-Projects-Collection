importClass(android.app.usage.UsageStatsManager);
importClass(android.app.usage.UsageEvents);
importClass(android.content.Context);

function getAppUsageToday(pkgName) {
    let usageStatsManager = context.getSystemService(Context.USAGE_STATS_SERVICE);
    let end = Date.now();
    let start = new Date();
    start.setHours(0, 0, 0, 0); // 今天 0 点

    let statsList = usageStatsManager.queryUsageStats(
        UsageStatsManager.INTERVAL_DAILY,
        start.getTime(),
        end
    );

    for (let stats of statsList) {
        if (stats.getPackageName() === pkgName) {
            return stats.getTotalTimeInForeground(); // 单位：毫秒
        }
    }
    return 0;
}

let ms = getAppUsageToday("com.doudoubadingzi.cn");
log("微信今天使用了：" + (ms / 1000).toFixed(0) + " 秒");
