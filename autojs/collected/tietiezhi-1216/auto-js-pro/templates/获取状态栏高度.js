/**
 * 获取底部导航栏高度
 * @returns {number} 底部导航栏高度
 */
utils.getNavigationBarHeight = () => {
    const res = context.getResources();
    const resourceId = res.getIdentifier(
        "navigation_bar_height",
        "dimen",
        "android"
    );
    if (resourceId > 0) {
        return res.getDimensionPixelSize(resourceId); // 返回像素高度
    }
    return 0;
};