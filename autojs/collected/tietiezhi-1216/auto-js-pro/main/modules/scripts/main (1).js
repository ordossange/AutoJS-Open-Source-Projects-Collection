"ui";
importClass(android.animation.ObjectAnimator);
importClass("java.net.InetAddress");
importClass("java.net.NetworkInterface");
importClass("java.net.Inet6Address");
importClass(android.view.View);
importPackage(com.powerX.httpClient);
importClass(java.io.BufferedReader);
importClass(java.io.IOException);
importClass(java.io.InputStream);
importClass(java.io.InputStreamReader);
importClass(java.io.OutputStream);
importClass(java.net.HttpURLConnection);
importClass(java.net.MalformedURLException);
importClass(java.net.URL);


var 全局安卓系统版本 = 0
var 返回类型, 返回模式, 识别距离, 识别金额, 识别距离2, 起点名字, 终点名字, 月日, 时分
var 功能项 = 1
let 是否root = false
let 浮窗开过了 = false
let arrr = []
var w = device.width;
var h = device.height;
var 是否运行过 = false
var 当前包名 = null
var 已抢次数 = 0, 抢到了 = 0
var 激活过没 = false
let 浮窗状态 = false  //破解天天破解也麻烦 多收点钱兄弟
var color = "#009688";
ui.layout(
    <frame>
        <drawer id="drawer">
            <vertical >
                <appbar>

                    <toolbar id="toolbar" title="养标签专用" />

                    <HorizontalScrollView orientation="horizontal" w="auto" h="auto" >
                        <vertical>
                            <linear w="auto" h="auto">
                                <tabs w="auto" h="auto" id="tabs" />
                            </linear>
                            <card layout_gravity="bottom|right" margin="1 1" w="*" cardElevation="0" cardCornerRadius="10" cardBackgroundColor="#e91e63">
                                <TextView id="tv_text右滑还有惊喜" singleLine="true" ellipsize="marquee" textSize="12" focusable="true"
                                    text="←←←←←←←←←右滑还有惊喜←←←←←←←←←右滑还有惊喜←←←←←←←←←←右滑还有惊喜←←←←←←←←←←"
                                    textColor="#ffffff" />
                            </card>
                        </vertical>
                    </HorizontalScrollView>
                    <card margin="1 1" w="*" cardElevation="0" cardCornerRadius="10" cardBackgroundColor="#e91e63">
                        <TextView id="tv_text" singleLine="true" ellipsize="marquee" textSize="12" focusable="true"
                            text="  有问题联系客服 本软件用于替人工完成手动操作，请勿用于非法用途,**启动脚本前请打开该应用无障碍！ 有问题联系客服"
                            textColor="#ffffff" />
                    </card>
                </appbar>
                <viewpager id="viewpager">
                    <frame>
                        <ScrollView>
                            <vertical>
                                <linear>
                                    <text id="系统版本" text="系统版本未获取" marginLeft="20" textColor="black" w="auto" textStyle="bold" />
                                </linear>
                                <frame w="*" h="*" gravity="center">
                                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="↓↓↓平台选择↓↓↓" />
                                </frame>
                                <HorizontalScrollView orientation="horizontal" >
                                    <vertical>
                                        <linear>
                                            {/* <text textSize="16sp" textColor="black" text=":" /> */}
                                            <checkbox id="选择框_抖音" text="斗音" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_快手" text="块手" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_头条" text="头条" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_百度" text="百度" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_QQ浏览器" text="QQ浏览器" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_懂车帝" text="懂车帝" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_淘宝" text="淘宝" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_手机天猫" text="手机天猫" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_苏宁易购" text="苏宁易购" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_腾讯新闻" text="腾讯新闻" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                    </vertical>
                                </HorizontalScrollView>
                                <frame w="*" h="*" gravity="center">
                                    <text textSize="18sp" textColor="red" w="auto" h="auto" text="(注意,启动前请按任务键,锁住脚本,app可多选)" />
                                </frame>
                                {/* <text textSize="10sp" textColor="red" text="(注意,不想脚本被清理,请锁住脚本)" /> */}
                                {/* <linear>
                                    <checkbox id="选择框_运行结束自动关闭后台" text="运行结束自动关闭后台" textColor="black" textStyle="bold" checked='false' />
                                </linear> */}
                                <frame w="*" h="*" gravity="center">
                                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="↓↓↓异常设备点击查看↓↓↓" />
                                </frame>
                                <linear>
                                    <text textSize="13sp" id="修改系统设置" textColor="maroon" text="修改系统设置" />
                                    <text textSize="13sp" id="其他应用上层显示" textColor="maroon" text=" 其他应用上层显示" />
                                    <text textSize="13sp" id="特殊权限" textColor="maroon" text=" 特殊权限" />
                                    <text textSize="13sp" id="应用管理" textColor="maroon" text=" 应用管理" />
                                </linear>
                                <frame w="*" h="*" gravity="center">
                                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="[我们会根据市场反馈不定期更新功能]" />
                                </frame>
                                {/* <frame w="*" h="*" gravity="center">
                                    <text id="通知id" textSize="18sp" textColor="red" w="auto" h="auto" text="通知:上线快手抖音收藏视频 懂车帝内测中.." />
                                </frame> */}
                                <linear>
                                    <text textSize="18sp" textColor="red" w="auto" h="auto" text="通知:" />
                                    <card margin="1 1" w="*" h="*" cardElevation="0" cardCornerRadius="10" cardBackgroundColor="#e91e63" >
                                        <TextView id="通知id" singleLine="true" ellipsize="marquee" textSize="14" focusable="true"
                                            text="近期更新快手商业标签，更新飞猪等旅游攻略APP.."
                                            textColor="#ffffff" />
                                    </card>
                                </linear>
                                <button id="card6" text="点击跳转交友版" bg="#00bbFF" />
                                <card id="card5" w="*" h="*" margin="10 3" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical" layout_gravity="center|bottom">
                                    <frame w="*" h="*" gravity="center">
                                        <img id='定制其他脚本联系客服' w="*" h="auto" scaleType="fitXY" src='https://pic.quanjing.com/sc/xu/QJ8164407520.jpg@!350h' />
                                        <text textSize="25sp" textColor="aqua" padding="10 10 10 10" w="auto" h="auto" text="每日更新  点击查看内容" />
                                    </frame>
                                </card>
                                {/* <button id="近期更新内容查看" text="近期更新内容查看" bg="#00bbFF" /> */}
                                {/* <frame w="*" h="*" gravity="center">
                                    <button id="购买激活码" textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="购买激活码" layout_weight="1" />
                                </frame> */}
                                {/* <linear>
                                    <fab id="购买激活码" src="@drawable/ic_account_balance_black_48dp" margin="16" layout_gravity="bottom|right" tint="#ffffff" />
                                </linear> */}
                            </vertical>
                        </ScrollView>
                    </frame>
                    <frame>
                        <ScrollView>
                            <vertical>
                                <button id="养标签注意事项" text="点击观看养标签注意事项" bg="#00bbFF" />
                                <linear>
                                    <checkbox id="选择框_抖音搜索关键词" text="搜索关键词: " textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框抖音关键词内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>
                                <linear>
                                    {/* <button id="showHide_func1抖音" text="系统词:" bg="#009688" /> */}
                                    <text textSize="16sp" textColor="black" text="系统词:" />
                                    <checkbox id="选择框_抖音关键循环" text="循环" textColor="black" textStyle="bold" checked='false' />
                                    <checkbox id="选择框_抖音关键单次" text="单次" textColor="black" textStyle="bold" checked='false' />
                                </linear>
                                <linear>
                                    <button id="抖音游戏标签" text="游戏标签" bg="#FF0000" />
                                    <button id="抖音商业标签" text="商业标签" bg="#FFFF00" />
                                    <button id="抖音交友标签" text="交友标签" bg="#0000FF" />
                                    <button layout_weight="1" id="抖音旅游攻略标签" text="旅游攻略标签" bg="#009688" />
                                </linear>
                                <card id="showHide_func抖音游戏标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">
                                        <linear>
                                            <checkbox id="选择框_抖音关键传奇游戏推荐" text="传奇游戏推荐" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_抖音关键仙侠游戏推荐" text="仙侠游戏推荐" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_抖音关键诛仙攻略" text="诛仙攻略" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_抖音关键原始传奇攻略" text="原始传奇攻略" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <card id="showHide_func抖音商业标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">
                                        <linear>
                                            {/* <checkbox id="选择框_抖音关键旅游攻略" text="旅游攻略" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_抖音关键交友软件排行" text="交友软件排行" textColor="black" textStyle="bold" checked='false' /> */}
                                        </linear>

                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <card id="showHide_func抖音交友标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">
                                        <linear>
                                            <checkbox id="选择框_抖音关键交友软件推荐" text="交友软件推荐" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_抖音关键交友软件排行" text="交友软件排行" textColor="black" textStyle="bold" checked='false' />
                                        </linear>

                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <card id="showHide_func抖音旅游攻略标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">
                                        <linear>
                                            <checkbox id="选择框_抖音关键旅游攻略" text="旅游攻略" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_抖音关键旅游景点推荐" text="旅游景点推荐" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_抖音关键北京旅游景点推荐" text="北京旅游景点推荐" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_抖音关键大理旅游景点推荐" text="大理旅游景点推荐" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <linear>
                                    <checkbox id="选择框_抖音关注" text="关注比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框抖音关注比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                    <checkbox id="选择框_抖音点赞" text="点赞比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框抖音点赞比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <checkbox id="选择框_抖音购物" text="购物比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框抖音购物比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                    <checkbox id="选择框_抖音评论" text="评论比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框抖音评论比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <checkbox id="选择框_抖音收藏" text="收藏比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框抖音收藏比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="查看方式:" />
                                    <checkbox id="选择框_抖音直播" text="直播" textColor="black" textStyle="bold" checked='false' />
                                    <checkbox id="选择框_抖音综合" text="综合" textColor="black" textStyle="bold" checked='false' />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="视频播放时长: " />
                                    <input id="输入框抖音播放时长小" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框抖音播放时长大" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text="秒" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="直播播放时长: " />
                                    <input id="输入框抖音直播播放时长小" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框抖音直播播放时长大" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="浏览推荐时长: " />
                                    <input id="输入框抖音浏览推荐时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                    <text textSize="16sp" textColor="black" text=" 换标签: " />
                                    <input id="输入框抖音换标签" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="总运行时长: " />
                                    <input id="输入框抖音总运行时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="抖音评论内容:" />
                                    <input id="输入框抖音评论内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>

                            </vertical>
                        </ScrollView>
                    </frame>
                    <frame>
                        <ScrollView>
                            <vertical>
                                <button id="养标签注意事项快手" text="某手养标签注意事项" bg="#00bbFF" />
                                <linear>
                                    <checkbox id="选择框_快手搜索关键词" text="搜索关键词: " textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框快手关键词内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="系统词:" />
                                    <checkbox id="选择框_快手关键循环" text="循环" textColor="black" textStyle="bold" checked='false' />
                                    <checkbox id="选择框_快手关键单次" text="单次" textColor="black" textStyle="bold" checked='false' />
                                </linear>
                                <linear>
                                    <button id="快手游戏标签" text="游戏标签" bg="#FF0000" />
                                    <button id="快手商业标签" text="商业标签" bg="#FFFF00" />
                                    <button id="快手交友标签" text="交友标签" bg="#0000FF" />
                                    <button layout_weight="1" id="快手旅游攻略标签" text="旅游攻略标签" bg="#009688" />
                                </linear>
                                <card id="showHide_func快手游戏标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">

                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <card id="showHide_func快手商业标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">
                                        <linear>
                                            <checkbox id="选择框_快手关键股票大盘行情" text="股票大盘行情" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_快手关键财经股票" text="财经股票" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_快手关键北向资金连续加仓" text="北向资金连续加仓" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_快手关键财经新闻" text="财经新闻" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_快手关键财经股票基础知识" text="财经股票基础知识" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_快手关键股市基本知识从哪里学" text="股市基本知识从哪里学" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_快手关键财经股票分析学习" text="财经股票分析学习" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_快手关键怎么分析财经股票涨停" text="怎么分析财经股票涨停" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_快手关键财经用精准线能判断股票涨跌吗" text="财经用精准线能判断股票涨跌吗" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_快手关键护肝片" text="护肝片" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_快手关键鹿牌参茸颗粒" text="鹿牌参茸颗粒" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_快手关键成人高考" text="成人高考" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_快手关键保险" text="保险" textColor="black" textStyle="bold" checked='false' />
                                        </linear>

                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <card id="showHide_func快手交友标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">


                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <card id="showHide_func快手旅游攻略标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">

                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <HorizontalScrollView orientation="horizontal" >
                                    <linear>
                                        <checkbox id="选择框_快手筛选" text="快手筛选" textColor="black" textStyle="bold" checked='false' />
                                        <spinner id="下拉框快手排序" entries="默认排序|最新发布|播放最多" h="50" />
                                        <spinner id="下拉框快手发布时间" entries="不限|近1日|近7日|近1月" h="50" />
                                        <spinner id="下拉框快手作品时长" entries="不限|1分钟内|1-5分钟|超5分钟" h="50" />
                                        <spinner id="下拉框快手搜索范围" entries="不限|已看过|未看过|已关注" h="50" />
                                    </linear>
                                    {/* <linear>
                                        <spinner id="下拉框快手作品时长" entries="不限|1分钟内|1-5分钟|超5分钟" h="50" />
                                        <spinner id="下拉框快手搜索范围" entries="不限|已看过|未看过|已关注" h="50" />
                                    </linear> */}
                                </HorizontalScrollView>
                                <linear>
                                    <checkbox id="选择框_快手关注" text="关注比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框快手关注比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                    <checkbox id="选择框_快手点赞" text="点赞比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框快手点赞比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <checkbox id="选择框_快手评论" text="评论比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框快手评论比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                    <checkbox id="选择框_快手收藏" text="收藏比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框快手收藏比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="查看方式:" />
                                    <checkbox id="选择框_快手综合" text="综合" textColor="black" textStyle="bold" checked='false' />
                                    <checkbox id="选择框_快手直播" text="直播(勾选设置)" textColor="black" textStyle="bold" checked='false' />
                                    <checkbox id="选择框_快手视频" text="视频" textColor="black" textStyle="bold" checked='false' />
                                </linear>
                                <card id="showHide_func快手直播卡片" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">
                                        <linear>
                                            <checkbox id="选择框_快手购物" text="购物比例:" textColor="black" textStyle="bold" checked='false' />
                                            <input id="输入框快手购物比例" text="" w="50" hint="    " />
                                            <text textSize="16sp" textColor="black" text="%" />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_快手直播点赞" text="直播点赞比例:" textColor="black" textStyle="bold" checked='false' />
                                            <input id="输入框快手直播点赞比例" text="" w="50" hint="    " />
                                            <text textSize="16sp" textColor="black" text="%" />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_快手直播喊话" text="直播喊话比例:" textColor="black" textStyle="bold" checked='false' />
                                            <input id="输入框快手直播喊话比例" text="" w="50" hint="    " />
                                            <text textSize="16sp" textColor="black" text="%" />
                                        </linear>
                                        <linear>
                                            <text textSize="16sp" textColor="black" text="直播播放时长: " />
                                            <input id="输入框快手直播播放时长小" text="" w="50" hint="分钟" />
                                            <text textSize="16sp" textColor="black" text=" ~ " />
                                            <input id="输入框快手直播播放时长大" text="" w="50" hint="分钟" />
                                            <text textSize="16sp" textColor="black" text="分钟" />
                                        </linear>
                                        <linear>
                                            <text textSize="16sp" textColor="black" text="直播喊话内容:" />
                                            <input id="输入框快手直播评论内容" text="" w="*" hint="用/来分割随机喊话" />
                                        </linear>
                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="视频播放时长: " />
                                    <input id="输入框快手播放时长小" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框快手播放时长大" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text="秒" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="浏览推荐时长: " />
                                    <input id="输入框快手浏览推荐时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                    <text textSize="16sp" textColor="black" text=" 换标签: " />
                                    <input id="输入框快手换标签" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="总运行时长: " />
                                    <input id="输入框快手总运行时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="评论内容:" />
                                    <input id="输入框快手评论内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>

                            </vertical>
                        </ScrollView>
                    </frame>
                    <frame>
                        <ScrollView>
                            <vertical>

                                <linear>
                                    <checkbox id="选择框_头条搜索关键词" text="搜索关键词: " textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框头条关键词内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>

                                <linear>
                                    <text textSize="16sp" textColor="black" text="系统词:" />
                                    <checkbox id="选择框_头条关键循环" text="循环" textColor="black" textStyle="bold" checked='false' />
                                    <checkbox id="选择框_头条关键单次" text="单次" textColor="black" textStyle="bold" checked='false' />
                                </linear>
                                <linear>
                                    <button id="头条游戏标签" text="游戏标签" bg="#FF0000" />
                                    <button id="头条商业标签" text="商业标签" bg="#FFFF00" />
                                    <button id="头条交友标签" text="交友标签" bg="#0000FF" />
                                    <button layout_weight="1" id="头条旅游攻略标签" text="旅游攻略标签" bg="#009688" />
                                </linear>
                                <card id="showHide_func头条游戏标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">

                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <card id="showHide_func头条商业标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">
                                        <linear>
                                            <checkbox id="选择框_头条关键奥迪A4L售价" text="奥迪A4L售价" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_头条关键奥迪A6L售价" text="奥迪A6L售价" textColor="black" textStyle="bold" checked='false' />
                                        </linear>

                                        <linear>
                                            <checkbox id="选择框_头条关键冰箱销售排名" text="冰箱销售排名" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_头条关键电视销售排名" text="电视销售排名" textColor="black" textStyle="bold" checked='false' />
                                        </linear>


                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <card id="showHide_func头条交友标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">
                                        <linear>
                                            <checkbox id="选择框_头条关键交友软件排行" text="交友软件排行" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_头条关键交友软件推荐" text="交友软件推荐" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_头条关键面面交友" text="面面交友" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_头条关键爱聊交友" text="爱聊交友" textColor="black" textStyle="bold" checked='false' />
                                        </linear>

                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                                <card id="showHide_func头条旅游攻略标签" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">
                                        <linear>
                                            <checkbox id="选择框_头条关键游玩攻略" text="游玩攻略" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_头条关键旅游景点攻略" text="旅游景点攻略" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>

                                <linear>
                                    <checkbox id="选择框_头条关注" text="关注比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框头条关注比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                    <checkbox id="选择框_头条点赞" text="点赞比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框头条点赞比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <checkbox id="选择框_头条评论" text="评论比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框头条评论比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="查看方式:" />
                                    <checkbox id="选择框_头条直播" text="小视频" textColor="black" textStyle="bold" checked='false' />
                                    <checkbox id="选择框_头条综合" text="咨询" textColor="black" textStyle="bold" checked='false' />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="视频播放时长: " />
                                    <input id="输入框头条播放时长小" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框头条播放时长大" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text="秒" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="直播文章时长: " />
                                    <input id="输入框头条直播播放时长小" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框头条直播播放时长大" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="浏览推荐时长: " />
                                    <input id="输入框头条浏览推荐时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                    <text textSize="16sp" textColor="black" text=" 换标签: " />
                                    <input id="输入框头条换标签" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="总运行时长: " />
                                    <input id="输入框头条总运行时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="头条评论内容:" />
                                    <input id="输入框头条评论内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>
                            </vertical>
                        </ScrollView>
                    </frame>
                    <frame>
                        <ScrollView>
                            <vertical>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="搜索关键词: " />
                                    <input id="输入框百度关键词内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>

                                <linear>
                                    <text textSize="16sp" textColor="black" text="文章观看时长: " />
                                    <input id="输入框百度播放时长小" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框百度播放时长大" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text="秒" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="浏览推荐时长: " />
                                    <input id="输入框百度浏览推荐时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                    <text textSize="16sp" textColor="black" text=" 换标签: " />
                                    <input id="输入框百度换标签" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="总运行时长: " />
                                    <input id="输入框百度总运行时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                            </vertical>
                        </ScrollView>
                    </frame>
                    <frame>
                        <ScrollView>
                            <vertical>

                                <frame w="*" h="*" gravity="center">
                                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="↓↓↓QQ浏览器↓↓↓" />
                                </frame>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="搜索关键词: " />
                                    <input id="输入框QQ浏览器关键词内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>

                                <linear>
                                    <text textSize="16sp" textColor="black" text="文章观看时长: " />
                                    <input id="输入框QQ浏览器播放时长小" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框QQ浏览器播放时长大" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text="秒" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="浏览推荐时长: " />
                                    <input id="输入框QQ浏览器浏览推荐时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                    <text textSize="16sp" textColor="black" text=" 换标签: " />
                                    <input id="输入框QQ浏览器换标签" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="总运行时长: " />
                                    <input id="输入框QQ浏览器总运行时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                            </vertical>
                        </ScrollView>
                    </frame>
                    <frame>
                        <ScrollView>
                            <vertical>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="搜索关键词: " />
                                    <input id="输入框懂车帝关键词内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>

                                <linear>
                                    <checkbox id="选择框_懂车帝关注" text="关注比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框懂车帝关注比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                    <checkbox id="选择框_懂车帝点赞" text="点赞比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框懂车帝点赞比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <checkbox id="选择框_懂车帝收藏" text="收藏比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框懂车帝收藏比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                    <checkbox id="选择框_懂车帝评论" text="评论比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框懂车帝评论比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="查看方式:" />
                                    <checkbox id="选择框_懂车帝视频" text="视频" textColor="black" textStyle="bold" checked='false' />
                                    <checkbox id="选择框_懂车帝小视频" text="小视频" textColor="black" textStyle="bold" checked='false' />
                                    <checkbox id="选择框_懂车帝口碑" text="口碑" textColor="black" textStyle="bold" checked='false' />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="视频播放时长: " />
                                    <input id="输入框懂车帝播放时长小" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框懂车帝播放时长大" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text="秒" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="文章观看时长: " />
                                    <input id="输入框懂车帝直播播放时长小" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框懂车帝直播播放时长大" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="浏览推荐时长: " />
                                    <input id="输入框懂车帝浏览推荐时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                    <text textSize="16sp" textColor="black" text=" 换标签: " />
                                    <input id="输入框懂车帝换标签" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="总运行时长: " />
                                    <input id="输入框懂车帝总运行时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="懂车帝评论内容:" />
                                    <input id="输入框懂车帝评论内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>
                            </vertical>
                        </ScrollView>
                    </frame>
                    <frame>
                        <ScrollView>
                            <vertical>
                                <frame w="*" h="*" gravity="center">
                                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="↓↓↓淘宝↓↓↓" />
                                </frame>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="搜索关键词: " />
                                    <input id="输入框淘宝关键词内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="浏览评论时长: " />
                                    <input id="输入框淘宝播放时长小" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框淘宝播放时长大" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text="秒" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text=" 换标签: " />
                                    <input id="输入框淘宝换标签" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <checkbox id="选择框_淘宝收藏" text="收藏比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框淘宝收藏比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="总运行时长: " />
                                    <input id="输入框淘宝总运行时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                            </vertical>
                        </ScrollView>
                    </frame>
                    <frame>
                        <ScrollView>
                            <vertical>

                                <frame w="*" h="*" gravity="center">
                                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="↓↓↓苏宁易购↓↓↓" />
                                </frame>
                                <linear>
                                    <checkbox id="选择框_苏宁易购搜索关键词" text="搜索关键词: " textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框苏宁易购关键词内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="浏览评论时长: " />
                                    <input id="输入框苏宁易购播放时长小" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框苏宁易购播放时长大" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text="秒" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text=" 换标签: " />
                                    <input id="输入框苏宁易购换标签" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <checkbox id="选择框_苏宁易购收藏" text="收藏比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框苏宁易购收藏比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="总运行时长: " />
                                    <input id="输入框苏宁易购总运行时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <card w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical">
                                    <vertical padding="18 8" marginBottom="2" h="auto">
                                        <linear>
                                            <text textSize="16sp" textColor="black" text="系统词:" />
                                            <checkbox id="选择框_苏宁易购关键循环" text="循环" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_苏宁易购关键单次" text="单次" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_苏宁易购关键小米曲屏电视" text="小米曲屏电视" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_苏宁易购关键美的电饭煲" text="美的电饭煲" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_苏宁易购关键美的电磁炉" text="美的电磁炉" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_苏宁易购关键西门子冰箱" text="西门子冰箱" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                        <linear>
                                            <checkbox id="选择框_苏宁易购关键海尔双开门冰箱" text="海尔双开门冰箱" textColor="black" textStyle="bold" checked='false' />
                                            <checkbox id="选择框_苏宁易购关键高压锅" text="高压锅" textColor="black" textStyle="bold" checked='false' />
                                        </linear>
                                    </vertical>
                                    <View bg="#00ff00" h="*" w="5" />
                                </card>
                            </vertical>
                        </ScrollView>
                    </frame>
                    <frame>
                        <ScrollView>
                            <vertical>

                                <frame w="*" h="*" gravity="center">
                                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="↓↓↓手机天猫↓↓↓" />
                                </frame>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="搜索关键词: " />
                                    <input id="输入框手机天猫关键词内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="浏览评论时长: " />
                                    <input id="输入框手机天猫播放时长小" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框手机天猫播放时长大" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text="秒" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text=" 换标签: " />
                                    <input id="输入框手机天猫换标签" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <checkbox id="选择框_手机天猫收藏" text="收藏比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框手机天猫收藏比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="总运行时长: " />
                                    <input id="输入框手机天猫总运行时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                            </vertical>
                        </ScrollView>
                    </frame>
                    <frame>
                        <ScrollView>
                            <vertical>

                                <frame w="*" h="*" gravity="center">
                                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="↓↓↓腾讯新闻↓↓↓" />
                                </frame>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="搜索关键词: " />
                                    <input id="输入框腾讯新闻关键词内容" text="" w="*" hint="用/来分割随机搜索" />
                                </linear>
                                <linear>
                                    <checkbox id="选择框_腾讯新搜索咨询" text="咨询" textColor="black" textStyle="bold" checked='false' />
                                    <checkbox id="选择框_腾讯新搜索视频" text="视频" textColor="black" textStyle="bold" checked='false' />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="文章观看时长: " />
                                    <input id="输入框腾讯新闻播放时长小" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text=" ~ " />
                                    <input id="输入框腾讯新闻播放时长大" text="" w="50" hint="秒" />
                                    <text textSize="16sp" textColor="black" text="秒" />
                                </linear>

                                <linear>
                                    <checkbox id="选择框_腾讯新闻浏览要闻" text="" textColor="black" textStyle="bold" checked='false' />
                                    <text textSize="16sp" textColor="black" text="浏览推荐要闻时长: " />
                                    <input id="输入框腾讯新闻浏览推荐时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <checkbox id="选择框_腾讯新闻只浏览推荐要闻" text="只浏览推荐要闻" textColor="black" textStyle="bold" checked='false' />
                                <linear>
                                    <checkbox id="选择框_腾讯新闻浏览视频" text="" textColor="black" textStyle="bold" checked='false' />
                                    <text textSize="16sp" textColor="black" text="浏览视频时长: " />
                                    <input id="输入框腾讯新闻浏览视频时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <checkbox id="选择框_腾讯新闻只浏览视频" text="只浏览视频" textColor="black" textStyle="bold" checked='false' />
                                <linear>
                                    <checkbox id="选择框_腾讯新闻点赞" text="点赞比例:" textColor="black" textStyle="bold" checked='false' />
                                    <input id="输入框腾讯新闻点赞比例" text="" w="50" hint="    " />
                                    <text textSize="16sp" textColor="black" text="%" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text=" 换标签: " />
                                    <input id="输入框腾讯新闻换标签" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                                <linear>
                                    <text textSize="16sp" textColor="black" text="总运行时长: " />
                                    <input id="输入框腾讯新闻总运行时长" text="" w="50" hint="分钟" />
                                    <text textSize="16sp" textColor="black" text="分钟" />
                                </linear>
                            </vertical>
                        </ScrollView>
                    </frame>
                </viewpager>

            </vertical>
            <vertical layout_gravity="left" bg="#ffffff" w="280">
                <img w="280" h="200" scaleType="fitXY" src="https://pic.quanjing.com/vx/we/QJ9123492825.jpg@!350h" />
                <list id="menu">
                    <horizontal bg="?selectableItemBackground" w="*">
                        <img w="50" h="50" padding="16" src="{{this.icon}}" tint="{{color}}" />
                        <text textColor="black" textSize="15sp" text="{{this.title}}" layout_gravity="center" />
                        <Switch layout_weight="1" id="{{this.id}}" checked="{{this.checked}}" margin="10" textSize="15sp" layout_gravity="center|right" />
                    </horizontal>
                </list>
            </vertical>

        </drawer>
        <fab id="add" w="auto" h="auto" src="@drawable/ic_skip_next_black_48dp"
            margin="16" layout_gravity="bottom|right" tint="#ffffff" />
    </frame >
);
ui.选择框_快手直播.on("click", function () {
    if (ui.选择框_快手直播.isChecked()) {
        ui.showHide_func快手直播卡片.setVisibility(View.VISIBLE)
    } else {
        ui.showHide_func快手直播卡片.setVisibility(View.GONE)
    }
});



var nnnss = false
var 稂 = ["游戏标签", "商业标签", "交友标签", "旅游攻略标签"]

for (let index = 0; index < 稂.length; index++) {
    ui['showHide_func抖音' + 稂[index]].setVisibility(View.GONE)
}
z抖音游戏标签 = 0
ui["抖音" + 稂[0]].on("click", function () {
    //程序开始运行之前判断无障碍服务
    ui['showHide_func抖音' + 稂[1]].setVisibility(View.GONE)
    ui['showHide_func抖音' + 稂[2]].setVisibility(View.GONE)
    ui['showHide_func抖音' + 稂[3]].setVisibility(View.GONE)
    z抖音商业标签 = 0
    z抖音交友标签 = 0
    z抖音旅游攻略标签 = 0
    z抖音游戏标签++
    if (z抖音游戏标签 % 2 == 1) {
        ui["showHide_func抖音" + 稂[0]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func抖音" + 稂[0]].setVisibility(View.GONE)
    }
});
z抖音商业标签 = 0
ui["抖音" + 稂[1]].on("click", function () {
    //程序开始运行之前判断无障碍服务
    ui['showHide_func抖音' + 稂[0]].setVisibility(View.GONE)
    ui['showHide_func抖音' + 稂[2]].setVisibility(View.GONE)
    ui['showHide_func抖音' + 稂[3]].setVisibility(View.GONE)
    z抖音游戏标签 = 0
    z抖音交友标签 = 0
    z抖音旅游攻略标签 = 0
    z抖音商业标签++
    if (z抖音商业标签 % 2 == 1) {
        ui["showHide_func抖音" + 稂[1]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func抖音" + 稂[1]].setVisibility(View.GONE)
    }
});
z抖音交友标签 = 0
ui["抖音" + 稂[2]].on("click", function () {
    //程序开始运行之前判断无障碍服务
    ui['showHide_func抖音' + 稂[1]].setVisibility(View.GONE)
    ui['showHide_func抖音' + 稂[0]].setVisibility(View.GONE)
    ui['showHide_func抖音' + 稂[3]].setVisibility(View.GONE)
    z抖音商业标签 = 0
    z抖音游戏标签 = 0
    z抖音旅游攻略标签 = 0
    z抖音交友标签++
    if (z抖音交友标签 % 2 == 1) {
        ui["showHide_func抖音" + 稂[2]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func抖音" + 稂[2]].setVisibility(View.GONE)
    }
});
z抖音旅游攻略标签 = 0
ui["抖音" + 稂[3]].on("click", function () {
    ui['showHide_func抖音' + 稂[1]].setVisibility(View.GONE)
    ui['showHide_func抖音' + 稂[2]].setVisibility(View.GONE)
    ui['showHide_func抖音' + 稂[0]].setVisibility(View.GONE)
    z抖音商业标签 = 0
    z抖音交友标签 = 0
    z抖音游戏标签 = 0
    z抖音旅游攻略标签++
    //程序开始运行之前判断无障碍服务
    if (z抖音旅游攻略标签 % 2 == 1) {
        ui["showHide_func抖音" + 稂[3]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func抖音" + 稂[3]].setVisibility(View.GONE)
    }
});
//----------------抖音--------------------

for (let index = 0; index < 稂.length; index++) {
    ui['showHide_func快手' + 稂[index]].setVisibility(View.GONE)
}
z快手游戏标签 = 0
ui["快手" + 稂[0]].on("click", function () {
    //程序开始运行之前判断无障碍服务
    ui['showHide_func快手' + 稂[1]].setVisibility(View.GONE)
    ui['showHide_func快手' + 稂[2]].setVisibility(View.GONE)
    ui['showHide_func快手' + 稂[3]].setVisibility(View.GONE)
    z快手商业标签 = 0
    z快手交友标签 = 0
    z快手旅游攻略标签 = 0
    z快手游戏标签++
    if (z快手游戏标签 % 2 == 1) {
        ui["showHide_func快手" + 稂[0]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func快手" + 稂[0]].setVisibility(View.GONE)
    }
});
z快手商业标签 = 0
ui["快手" + 稂[1]].on("click", function () {
    //程序开始运行之前判断无障碍服务
    ui['showHide_func快手' + 稂[0]].setVisibility(View.GONE)
    ui['showHide_func快手' + 稂[2]].setVisibility(View.GONE)
    ui['showHide_func快手' + 稂[3]].setVisibility(View.GONE)
    z快手游戏标签 = 0
    z快手交友标签 = 0
    z快手旅游攻略标签 = 0
    z快手商业标签++
    if (z快手商业标签 % 2 == 1) {
        ui["showHide_func快手" + 稂[1]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func快手" + 稂[1]].setVisibility(View.GONE)
    }
});
z快手交友标签 = 0
ui["快手" + 稂[2]].on("click", function () {
    //程序开始运行之前判断无障碍服务
    ui['showHide_func快手' + 稂[1]].setVisibility(View.GONE)
    ui['showHide_func快手' + 稂[0]].setVisibility(View.GONE)
    ui['showHide_func快手' + 稂[3]].setVisibility(View.GONE)
    z快手商业标签 = 0
    z快手游戏标签 = 0
    z快手旅游攻略标签 = 0
    z快手交友标签++
    if (z快手交友标签 % 2 == 1) {
        ui["showHide_func快手" + 稂[2]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func快手" + 稂[2]].setVisibility(View.GONE)
    }
});
z快手旅游攻略标签 = 0
ui["快手" + 稂[3]].on("click", function () {
    ui['showHide_func快手' + 稂[1]].setVisibility(View.GONE)
    ui['showHide_func快手' + 稂[2]].setVisibility(View.GONE)
    ui['showHide_func快手' + 稂[0]].setVisibility(View.GONE)
    z快手商业标签 = 0
    z快手交友标签 = 0
    z快手游戏标签 = 0
    z快手旅游攻略标签++
    //程序开始运行之前判断无障碍服务
    if (z快手旅游攻略标签 % 2 == 1) {
        ui["showHide_func快手" + 稂[3]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func快手" + 稂[3]].setVisibility(View.GONE)
    }
});
//----------------------快手-------------------------
for (let index = 0; index < 稂.length; index++) {
    ui['showHide_func头条' + 稂[index]].setVisibility(View.GONE)
}
z头条游戏标签 = 0
ui["头条" + 稂[0]].on("click", function () {
    //程序开始运行之前判断无障碍服务
    ui['showHide_func头条' + 稂[1]].setVisibility(View.GONE)
    ui['showHide_func头条' + 稂[2]].setVisibility(View.GONE)
    ui['showHide_func头条' + 稂[3]].setVisibility(View.GONE)
    z头条商业标签 = 0
    z头条交友标签 = 0
    z头条旅游攻略标签 = 0
    z头条游戏标签++
    if (z头条游戏标签 % 2 == 1) {
        ui["showHide_func头条" + 稂[0]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func头条" + 稂[0]].setVisibility(View.GONE)
    }
});
z头条商业标签 = 0
ui["头条" + 稂[1]].on("click", function () {
    //程序开始运行之前判断无障碍服务
    ui['showHide_func头条' + 稂[0]].setVisibility(View.GONE)
    ui['showHide_func头条' + 稂[2]].setVisibility(View.GONE)
    ui['showHide_func头条' + 稂[3]].setVisibility(View.GONE)
    z头条游戏标签 = 0
    z头条交友标签 = 0
    z头条旅游攻略标签 = 0
    z头条商业标签++
    if (z头条商业标签 % 2 == 1) {
        ui["showHide_func头条" + 稂[1]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func头条" + 稂[1]].setVisibility(View.GONE)
    }
});
z头条交友标签 = 0
ui["头条" + 稂[2]].on("click", function () {
    //程序开始运行之前判断无障碍服务
    ui['showHide_func头条' + 稂[1]].setVisibility(View.GONE)
    ui['showHide_func头条' + 稂[0]].setVisibility(View.GONE)
    ui['showHide_func头条' + 稂[3]].setVisibility(View.GONE)
    z头条商业标签 = 0
    z头条游戏标签 = 0
    z头条旅游攻略标签 = 0
    z头条交友标签++
    if (z头条交友标签 % 2 == 1) {
        ui["showHide_func头条" + 稂[2]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func头条" + 稂[2]].setVisibility(View.GONE)
    }
});
z头条旅游攻略标签 = 0
ui["头条" + 稂[3]].on("click", function () {
    ui['showHide_func头条' + 稂[1]].setVisibility(View.GONE)
    ui['showHide_func头条' + 稂[2]].setVisibility(View.GONE)
    ui['showHide_func头条' + 稂[0]].setVisibility(View.GONE)
    z头条商业标签 = 0
    z头条交友标签 = 0
    z头条游戏标签 = 0
    z头条旅游攻略标签++
    //程序开始运行之前判断无障碍服务
    if (z头条旅游攻略标签 % 2 == 1) {
        ui["showHide_func头条" + 稂[3]].setVisibility(View.VISIBLE)
    } else {
        ui["showHide_func头条" + 稂[3]].setVisibility(View.GONE)
    }
});


ui.选择框_头条关键循环.on("click", function () {
    ui.选择框_头条关键单次.setChecked(false);
});
ui.选择框_头条关键单次.on("click", function () {
    ui.选择框_头条关键循环.setChecked(false);
});
//-------------头条--------------------
ui.通知id.setSelected(true);//设置文字滚动状态

ui.card6.on("click", function () {
    toastLog("启动[智能聊天]");
    threads.start(function () {
        var 缓存 = storages.create("输入框1")
        var xsx = 缓存.get("激活码")
        登录验证(xsx)
        ui.run(() => {
            ui.card6.setText("启 动 中...")
            animator = ObjectAnimator.ofFloat(ui.card6, "rotationX", 0, 270, 0);
            animator.setDuration(8000); //动画时间
            animator.start();
        })
        for (let index = 0; index < 5; index++) {
            sleep(1000)
            toastLog("正在启动[智能聊天]..");
            if (激活过没) {
                let url11 = 'https://202302-1301949852.cos.ap-guangzhou.myqcloud.com/%E5%85%BB%E6%A0%87%E7%AD%BE%E7%A5%9E%E5%99%A8.txt'
                let res = http.get(url11)
                let str = res.body.string()
                engines.execScript('adsadss', str)
                break
            }
        }
    });

});
ui.养标签注意事项快手.on("click", function () {
    threads.start(function () {
        aw监控桌面3(w * 0.05, h * 0.1, w * 0.95, h * 0.85, 150000)
    });

});


ui.养标签注意事项.on("click", function () {
    threads.start(function () {
        aw监控桌面(w * 0.05, h * 0.1, w * 0.95, h * 0.85, 150000)
    });

});

ui.定制其他脚本联系客服.on("click", function () {
    threads.start(function () {
        aw监控桌面2(w * 0.05, h * 0.1, w * 0.95, h * 0.85, 150000)
    });

});
function aw监控桌面3(参数1, 参数2, 参数3, 参数4, 参数5) {
    var waw = floaty.rawWindow(
        <frame>

            <frame id="shaw" gravity="center" bg="#008080" />

            <vertical>
                {/* <frame w="*" h="*" gravity="center"> */}
                <text textSize="25sp" textColor="black" w="auto" h="auto" text="某手养标签注意事项:" />
                <text textSize="18sp" textColor="black" text="1：关注比例，点赞比例，评论比例，收藏比例。尽量调到百分之10以下，频繁关注点赞评论会导致某手账号异常。切记。" />
                <text textSize="18sp" textColor="black" text="2：搜索关键字和系统词只能勾选一个，如果俩个都勾选了就会导致无法运行。" />
                <text textSize="18sp" textColor="black" text="4：换标签时间最好30-60分钟。总运行时间不要太久240-300分钟。" />
                <text textSize="18sp" textColor="black" text="5：某手商业标签玩光年会出现今天广告已上限或广告加载失败！！！" />
                <text textSize="18sp" textColor="black" text="6：财经直播间内最好与主播有一些互动。" />
                <text textSize="18sp" textColor="black" text="7：某手交友也可以去搜索浏览，养成后也不低。" />
                <text textSize="18sp" textColor="red" text="注：抵制盗版，正版养标签神器云更新，每天一更。专属客服处理各种脚本，卡密问题。使用放心。" />
                {/* </frame> */}

                {/* <linear>
                                    <checkbox id="选择框_运行结束自动关闭后台" text="运行结束自动关闭后台" textColor="black" textStyle="bold" checked='false' />
                                </linear> */}
                {/* <frame w="*" h="*" gravity="center">
                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="↓↓↓异常设备点击查看↓↓↓" />
                </frame> */}
                {/* <linear>

                </linear> */}
                <vertical>
                    <button id="tcfuc" layout_gravity="bottom|right" text="退出" />
                </vertical>
            </vertical>

        </frame>
    );
    ui.run(() => { waw.setPosition(参数1, 参数2) })
    waw.setSize(参数3 - 参数1, 参数4 - 参数2);
    waw.setTouchable(true);
    waw.tcfuc.on("click", function () {
        waw.close();
    });




    setTimeout(() => {
        waw.close();
    }, 参数5);
}

function aw监控桌面2(参数1, 参数2, 参数3, 参数4, 参数5) {
    var waw = floaty.rawWindow(
        <frame>

            <frame id="shaw" gravity="center" bg="#008080" />

            <vertical>
                {/* <frame w="*" h="*" gravity="center"> */}
                <text textSize="25sp" textColor="black" w="auto" h="auto" text="更新预告:" />
                <text textSize="18sp" textColor="black" text="3.3号更新优化内容：更新添加最新快手养标签注意事项和最新养标签方式。" />
                <text textSize="18sp" textColor="black" text="3.4号更新优化内容：更新优化头条系统标签。" />
                <text textSize="18sp" textColor="black" text="3.5号更新优化内容：添加最新头条系统标签。" />
                <text textSize="18sp" textColor="black" text="3.6号跟新交友软件，爱聊交友。" />
                <text textSize="18sp" textColor="black" text="3.7号完善爱聊交友。点赞，评论等功能" />
                <text textSize="18sp" textColor="black" text="3.8号完善爱聊交友。查看资料，搭讪直播等功能。" />
                <text textSize="18sp" textColor="red" text="注：抵制盗版，正版养标签神器云更新，每天一更。专属客服处理各种脚本，卡密问题。使用放心。" />
                {/* </frame> */}

                {/* <linear>
                                    <checkbox id="选择框_运行结束自动关闭后台" text="运行结束自动关闭后台" textColor="black" textStyle="bold" checked='false' />
                                </linear> */}
                {/* <frame w="*" h="*" gravity="center">
                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="↓↓↓异常设备点击查看↓↓↓" />
                </frame> */}
                {/* <linear>

                </linear> */}
                <vertical>
                    <button id="tcfuc" layout_gravity="bottom|right" text="退出" />
                </vertical>
            </vertical>

        </frame>
    );
    ui.run(() => { waw.setPosition(参数1, 参数2) })
    waw.setSize(参数3 - 参数1, 参数4 - 参数2);
    waw.setTouchable(true);
    waw.tcfuc.on("click", function () {
        waw.close();
    });




    setTimeout(() => {
        waw.close();
    }, 参数5);
}

function aw监控桌面(参数1, 参数2, 参数3, 参数4, 参数5) {
    var waw = floaty.rawWindow(
        <frame>

            <frame id="shaw" gravity="center" bg="#008080" />

            <vertical>
                {/* <frame w="*" h="*" gravity="center"> */}
                <text textSize="25sp" textColor="black" w="auto" h="auto" text="养标签注意事项：" />
                <text textSize="18sp" textColor="black" text="1：关注比例，点赞比例，评论比例，收藏比例。尽量调到百分之10以下，频繁关注点赞评论会导致抖音账号异常。切记。" />
                <text textSize="18sp" textColor="black" text="2：搜索关键字和系统词只能勾选一个，如果俩个都勾选了就会导致无法运行。" />
                <text textSize="18sp" textColor="black" text="3：推荐时长最好设置到5-10分钟，推荐浏览界面浏览。" />
                <text textSize="18sp" textColor="black" text="4：换标签时间最好30-60分钟。总运行时间不要太久240-300分钟。" />
                <text textSize="18sp" textColor="red" text="注：抵制盗版，正版养标签神器云更新，每天一更。专属客服处理各种脚本，卡密问题。使用放心。" />
                {/* </frame> */}

                {/* <linear>
                                    <checkbox id="选择框_运行结束自动关闭后台" text="运行结束自动关闭后台" textColor="black" textStyle="bold" checked='false' />
                                </linear> */}
                {/* <frame w="*" h="*" gravity="center">
                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="↓↓↓异常设备点击查看↓↓↓" />
                </frame> */}
                {/* <linear>

                </linear> */}
                <vertical>
                    <button id="tcfuc" layout_gravity="bottom|right" text="退出" />
                </vertical>
            </vertical>
        </frame>
    );
    ui.run(() => { waw.setPosition(参数1, 参数2) })
    waw.setSize(参数3 - 参数1, 参数4 - 参数2);
    waw.setTouchable(true);
    waw.tcfuc.on("click", function () {
        waw.close();
    });




    setTimeout(() => {
        waw.close();
    }, 参数5);
}




ui.修改系统设置.on("click", function () {
    var intent = new Intent();
    intent.setAction("android.settings.action.MANAGE_WRITE_SETTINGS"); //可修改系统设置 权限
    app.startActivity(intent);
});

ui.其他应用上层显示.on("click", function () {
    var intent = new Intent();
    intent.setAction("android.settings.action.MANAGE_OVERLAY_PERMISSION"); //在其他应用上层显示,悬浮窗
    app.startActivity(intent);
});

function 抓系统版本() {
    var 系统版本 = device.release
    全局安卓系统版本 = 系统版本
    return "系统版本:" + 系统版本
}

ui.特殊权限.on("click", function () {
    var intent = new Intent();
    intent.setAction("android.settings.HOME_SETTINGS"); //应用权限,默认应用设置,特殊权限
    app.startActivity(intent);
});
ui.应用管理.on("click", function () {
    var intent = new Intent();
    intent.setAction("android.settings.APPLICATION_SETTINGS"); //应用管理
    app.startActivity(intent);
});


ui.选择框_腾讯新闻只浏览推荐要闻.on("click", function () {
    ui.选择框_腾讯新闻浏览视频.setChecked(false);
    ui.选择框_腾讯新闻只浏览视频.setChecked(false);
    ui.选择框_腾讯新闻浏览要闻.setChecked(true);
});
ui.选择框_腾讯新闻只浏览视频.on("click", function () {
    ui.选择框_腾讯新闻浏览要闻.setChecked(false);
    ui.选择框_腾讯新闻只浏览推荐要闻.setChecked(false);
    ui.选择框_腾讯新闻浏览视频.setChecked(true);
});

ui.选择框_腾讯新搜索咨询.on("click", function () {
    ui.选择框_腾讯新搜索视频.setChecked(false);
});
ui.选择框_腾讯新搜索视频.on("click", function () {
    ui.选择框_腾讯新搜索咨询.setChecked(false);
});

ui.选择框_懂车帝视频.on("click", function () {
    ui.选择框_懂车帝小视频.setChecked(false);
    ui.选择框_懂车帝口碑.setChecked(false);

});
ui.选择框_懂车帝小视频.on("click", function () {
    ui.选择框_懂车帝视频.setChecked(false);
    ui.选择框_懂车帝口碑.setChecked(false);
});
ui.选择框_懂车帝口碑.on("click", function () {
    ui.选择框_懂车帝视频.setChecked(false);
    ui.选择框_懂车帝小视频.setChecked(false);
});

ui.选择框_快手关键循环.on("click", function () {
    ui.选择框_快手关键单次.setChecked(false);
});
ui.选择框_快手关键单次.on("click", function () {
    ui.选择框_快手关键循环.setChecked(false);
});

ui.选择框_抖音关键循环.on("click", function () {
    ui.选择框_抖音关键单次.setChecked(false);
});
ui.选择框_抖音关键单次.on("click", function () {
    ui.选择框_抖音关键循环.setChecked(false);
});

ui.选择框_头条直播.on("click", function () {
    ui.选择框_头条综合.setChecked(false);
});
ui.选择框_头条综合.on("click", function () {
    ui.选择框_头条直播.setChecked(false);
});

ui.选择框_苏宁易购关键循环.on("click", function () {
    ui.选择框_苏宁易购关键单次.setChecked(false);
});
ui.选择框_苏宁易购关键单次.on("click", function () {
    ui.选择框_苏宁易购关键循环.setChecked(false);
});


ui.选择框_抖音直播.on("click", function () {
    ui.选择框_抖音综合.setChecked(false);
});
ui.选择框_抖音综合.on("click", function () {
    ui.选择框_抖音直播.setChecked(false);
});

ui.选择框_快手视频.on("click", function () {
    ui.选择框_快手综合.setChecked(false);
    ui.选择框_快手直播.setChecked(false);
    ui.showHide_func快手直播卡片.setVisibility(View.GONE)
});
ui.选择框_快手直播.on("click", function () {
    ui.选择框_快手综合.setChecked(false);
    ui.选择框_快手视频.setChecked(false);
});
ui.选择框_快手综合.on("click", function () {
    ui.选择框_快手直播.setChecked(false);
    ui.选择框_快手视频.setChecked(false);
    ui.showHide_func快手直播卡片.setVisibility(View.GONE)

});
ui.emitter.on("back_pressed", function (event) {
    toastLog("请点击左上角[退出程序]退出");
    event.consumed = true;
})

function 去换行(参数) {
    return 参数.replace(/[\r\n]/g, "");
}

function dizhi(str) {
    //格式 RegExp("[在中间定义特殊过滤字符]")
    var pattern = new RegExp("[%--`~!@#$^&*()=|{}':;',\\[\\].<>/?~！@#￥……&*（）——| {}【】‘；：”“'。，、？]")
    //  var s = str.value;
    var rs = "";
    for (var i = 0; i < str.length; i++) {
        rs = rs + str.substr(i, 1).replace(pattern, '');
    }
    log(rs)
    //  str.value = rs;
    return rs
};

// 屏蔽输入法弹出
importClass('android.view.WindowManager');
activity.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);

function getPackageVersion(packageName) {
    importPackage(android.content);
    var pckMan = context.getPackageManager();
    var packageInfo = pckMan.getPackageInfo(packageName, 0);
    return packageInfo.versionName;
};

function 解除卡密绑定(参数1, 参数2, 参数3) {
    var 机器码 = device.getAndroidId();
    try {
        let url = 'http://139.196.222.31:8068/sms/un_lock_token.php?users=' + encodeURI(参数1) + '&user=' + encodeURI(参数3) + '&soft=' + encodeURI(参数2) + '&text=' + 机器码
        var r = http.get(url);
        if (r.statusCode == 200) {
            let response = r.body.string()
            log(response)
            alert("解绑", "当天只能解绑一次 " + response);
            // toast("解绑状态:" + response)//置顶显示
        }
    } catch (error) {
        log(error)
    }
}



function 卡密到期时间(参数1, 参数2, 参数3) {
    var 机器码 = device.getAndroidId();
    try {
        let url = 'http://139.196.222.31:8068/sms/get_time.php?users=' + encodeURI(参数1) + '&user=' + encodeURI(参数3) + '&soft=' + encodeURI(参数2) + '&text=' + 机器码
        var r = http.get(url);
        if (r.statusCode == 200) {
            let response = r.body.string()
            log(response)
            var kkde = response.split("=");
            floatySetInfo(["使用期限:" + kkde[1]])//置顶显示
        }
    } catch (error) {
        log(error)
    }
}

ui.add.on("click", () => {

    启动保存();
});

function 登录验证(参数1) {
    threads.start(function () {
        if (!验证用户("337995235", "养标签专用", 参数1)) {
            toast('激活已过期,请联系购买!')
            alert('激活已过期,请截图联系购买!\n' + 参数1)
            sleep(2000)
            toast("脚本停止");
            sleep(1000)
            threads.shutDownAll();//停止所有线程
            engines.stopAll();
            exit()
        } else {
            激活过没 = true
        }
        // var 作者账号 = '白丁专用'
        // var 软件名 = '快手极速版'
        // var 用户名 = '971434'
        // threads.start(多线程)
        // function 多线程() {
        //     if (!云控验证("337995235", "养标签专用", 参数1)) {
        //         toast("脚本停止");
        //         sleep(1000)
        //         threads.shutDownAll();//停止所有线程
        //         engines.stopAll();
        //         alert('用户名有误或超过最大使用设备数!')
        //         exit() //如果验证不通过 退出脚本
        //     }
        // }

        卡密到期时间("337995235", "养标签专用", 参数1)
        ui.run(() => {
            ui.add.setEnabled(false)
        })
    });
}

ui.tv_text右滑还有惊喜.setSelected(true);//设置文字滚动状态
ui.tv_text.setSelected(true);//设置文字滚动状态
setTimeout(function () {
    ui.autoService.on("check", function (checked) {
        // 用户勾选无障碍服务的选项时，跳转到页面让用户去开启
        if (checked && auto.service == null) {
            app.startActivity({
                action: "android.settings.ACCESSIBILITY_SETTINGS"
            });
        }
        if (!checked && auto.service != null) {
            auto.service.disableSelf();
        }
    });
    ui.floatyService.on("check", function (checked) {
        // 用户勾选悬浮窗权限的选项时，跳转到页面让用户去开启//
        try {
            app.startActivity({
                action: "android.settings.action.MANAGE_OVERLAY_PERMISSION",
            });
        } catch (error) {
            toast('当前设备不支持跳转设置,请手动开启权限!')
        }
    });
    ui.全局浮窗控制.checked = 浮窗状态
    // log("浮窗状态:" + 浮窗状态)
    ui.全局浮窗控制.on("check", function (checked) {
        if (全局安卓系统版本 == "12") {
            toastLog("您当前是安卓12系统,禁止开启!")
            浮窗状态 = false
        } else {
            if (ui.全局浮窗控制.checked) {
                // ui.全局浮窗控制.checked == false
                浮窗状态 = true
            } else {
                // ui.全局浮窗控制.checked == false
                浮窗状态 = false

            }
        }
    });



    for (let i = 0; i <= 5; i++) {
        if (ui['yincang' + i]) ui['yincang' + i].setVisibility(4)
    }
}, 1000)

function 应用市场桌面(参数1, 参数2, 参数3, 参数4, 参数5) {
    var waw = floaty.rawWindow(
        <frame >

            <frame id="shaw" gravity="center" bg="#008080" />

            <vertical>
                {/* <frame w="*" h="*" gravity="center"> */}
                <frame w="*" h="*" gravity="center">
                    <vertical>
                        <linear>
                            <frame w="*" h="*" gravity="center">
                                <text textSize="25sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="应用中心" />
                            </frame>
                        </linear>

                        <linear>
                            <button id="应用中心推荐" bg="#008000" textSize="12sp" layout_weight="1" textColor="black" w="auto" h="auto" text="推荐" />
                            <button id="应用中心排行" bg="#008000" textSize="12sp" layout_weight="1" textColor="black" w="auto" h="auto" text="排行" />
                            <button id="应用中心最新" bg="#008000" textSize="12sp" layout_weight="1" textColor="black" w="auto" h="auto" text="最新" />
                            <button id="应用中心体重" bg="#008000" textSize="12sp" layout_weight="1" textColor="black" w="auto" h="auto" text="体重+梦幻" />
                        </linear>
                        <frame h="300">
                            <ScrollView>
                                <vertical>
                                    <linear>
                                        <card id="showHide_func应用中心推荐" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical" bg="#008060" >
                                            <vertical padding="18 8" marginBottom="2" h="auto">
                                                <frame w="*" h="*" gravity="center">
                                                    <text textSize="25sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="推荐" />
                                                </frame>
                                                <frame w="*" h="*" >

                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://p.qqan.com/up/2023-1/20231161518164972.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="欢乐招财狗" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="qcxz" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>

                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://i-1.netded.com/2022/0727/001e46265b164a509905e39675ea0964.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="贝壳消消乐" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="bkxxr" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://www.pgsvip.cn/zb_users/upload/2023/02/202302201676866205590947.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="农场乐多多" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="ncrdd" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E9%BC%A0%E9%92%B11671671946976.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="鼠钱" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="qs" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E8%B4%A2%E7%A5%9E%E7%82%B9%E7%82%B9%E6%B6%881671543573978.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="财神点点消" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="csddx" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%88%90%E8%AF%AD%E5%90%88%E5%AE%B6%E6%AC%A21672330944108.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="成语合家欢" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="cyhjh" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>

                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%88%90%E8%AF%AD%E7%8C%9C%E7%8C%9C%E4%B9%901674900510346.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="成语猜猜乐" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="cyccr" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E5%B9%B8%E8%BF%90%E6%B6%88%E6%B6%88%E6%B6%881675599834031.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="幸运消消消" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="xyxxx" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                            </vertical>
                                        </card>
                                        <card id="showHide_func应用中心排行" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical" bg="#008060" >
                                            <vertical padding="18 8" marginBottom="2" h="auto">
                                                <frame w="*" h="*" gravity="center">
                                                    <text textSize="25sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="排行" />
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E7%82%B9%E6%B6%88%E6%88%90%E9%87%911672024491983.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="点消成金" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="dxcj" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%88%90%E8%AF%AD%E5%B0%8F%E5%BD%93%E5%AE%B61673867810453.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="成语小当家" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="cyxdj" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%88%90%E8%AF%AD%E5%B0%8F%E7%A7%80%E6%89%8D1674141395587.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="成语小秀才" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="cyxxc" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%88%90%E8%AF%AD%E5%A4%A9%E5%A4%A9%E4%B9%901671532179667.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="成语天天乐" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="cyttr" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%88%90%E8%AF%AD%E6%91%87%E9%92%B1%E6%A0%911672043454005.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="成语摇钱树" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="cyyqs" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>

                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%B0%B4%E6%9E%9C%E7%BC%A4%E7%BA%B7%E4%B9%901670469935951.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="水果缤纷乐" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="sgbfr" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%8B%9B%E8%B4%A2%E8%BF%9B%E5%AE%9D%E5%96%B51674112402420.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="招财进宝喵" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="zcjbm" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%88%90%E8%AF%AD%E6%8E%A2%E8%8A%B1%E9%83%8E1675676467001.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="成语探花郎" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="cythl" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%88%90%E8%AF%AD%E5%A4%A7%E5%AE%B6%E4%B9%901672851950844.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="成语大家乐" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="cydjr" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E5%8F%91%E5%8F%91%E5%86%9C%E5%9C%BA1672713760949.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="发发农场" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="ffnc" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E5%B0%8F%E7%8C%AA%E6%B6%88%E6%B6%88%E4%B9%901673355446384.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="小猪消消乐" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="xzxxr" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>


                                            </vertical>
                                        </card>
                                        <card id="showHide_func应用中心最新" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical" bg="#008060" >
                                            <vertical padding="18 8" marginBottom="2" h="auto">
                                                <frame w="*" h="*" gravity="center">
                                                    <text textSize="25sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="最新" />
                                                </frame>

                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%AC%A2%E4%B9%90%E6%B6%88%E7%B3%96%E6%9E%9C1677169112833.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="欢乐消糖果" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="hrxtg" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://files.youxibao.com/imgfile/20221205/051639583trf.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="小猫招财乐" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="xmzcr" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>

                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='http://pic.5577.com/up/2022-11/20221116149566893.png!100_100' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="成语南波万" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="cynbw" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E5%85%83%E5%AE%9D%E7%82%B9%E7%82%B9%E6%B6%881677548972911.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="元宝点点消" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="ybddx" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>

                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%88%90%E8%AF%AD%E6%B7%98%E9%87%91%E8%AE%B01676982777667.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="成语淘金记" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="cytjj" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                            </vertical>
                                        </card>
                                        <card id="showHide_func应用中心体重" w="*" h="auto" margin="10 5" cardCornerRadius="2dp" cardElevation="1dp" gravity="center_vertical" bg="#008060" >
                                            <vertical padding="18 8" marginBottom="2" h="auto">
                                                <frame w="*" h="*" gravity="center">
                                                    <text textSize="25sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="体重+梦幻" />
                                                </frame>

                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%8B%BC%E6%8B%BC%E8%B6%85%E4%BA%BA1676691584523.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="拼拼超人" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="ppcr" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%A2%A6%E5%B9%BB%E6%8B%BC%E6%8B%BC%E4%B9%901677752570093.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="梦幻拼拼乐" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="mhppr" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%8B%BC%E5%9B%BE%E5%BE%88%E7%AE%80%E5%8D%951677622932195.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="拼图很简单" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="pthjd" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%8B%BC%E5%9B%BE%E5%B0%8F%E7%8E%8B%E5%AD%901677904471659.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="拼图小王子" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="ptxwz" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E5%92%8C%E6%88%91%E6%B6%88%E6%95%B0%E5%AD%971677622932195.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="和我消数字" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="hwxsz" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%95%B0%E5%AD%97%E4%B9%90%E6%B6%88%E6%B6%881677904471659.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="数字乐消消" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="szrxx" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%88%91%E6%89%BE%E8%8C%AC%E7%89%B9%E5%BC%BA1678072041759.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="我找茬特强" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="wzctq" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E9%97%AF%E5%85%B3%E8%BE%BE%E4%BA%BA1678241738491.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="闯关达人" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="cgdr" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E6%A2%A6%E5%B9%BB%E7%88%B1%E6%8B%BC%E5%9B%BE1677622932195.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="体重拼图" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="tzpt" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E4%BD%93%E9%87%8D%E5%B0%8F%E8%BE%BE%E4%BA%BA1673630305019.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="最牛达人" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="zndr" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E7%AD%94%E9%A2%98%E6%88%91%E6%9C%80%E6%A3%921678443396095.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="答题我最棒" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="dtwzb" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E5%A4%A9%E5%A4%A9%E5%AD%A6%E6%88%90%E8%AF%AD1677752570093.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="天天学成语" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="ttxcy" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>
                                                <frame w="*" h="*" >
                                                    <linear>
                                                        <img w="50" h="50" scaleType="fitXY" src='https://pgdl-1305507707.file.myqcloud.com/icons/%E5%BC%80%E5%BF%83%E5%AD%A6%E6%88%90%E8%AF%AD1678072041759.png' />
                                                        <text textSize="20sp" textColor="black" padding="10 10 10 10" w="auto" h="auto" text="开心学成语" />
                                                        <frame w="*" h="*" gravity="right" >
                                                            <button id="kxxcy" textSize="12sp" marginLeft="4" marginRight="6" w="auto" h="auto" text="下载" />
                                                        </frame>
                                                    </linear>
                                                </frame>

                                            </vertical>
                                        </card>
                                    </linear>
                                </vertical>
                            </ScrollView>
                        </frame>



                        <text textSize="18sp" textColor="red" text="注：下载游戏时打开权限内得悬浮权限和后台弹出界面即可（手机设置-应用设置-引用管理-养标签神器-权限管理-后台弹出界面） ，请勿发开无障碍下载。" />
                        {/* </linear> */}

                        <vertical>

                            <frame w="*" h="*" gravity="right" >
                                <button id="tcfuc" layout_gravity="bottom|right" text="退出" />
                            </frame>
                        </vertical>
                    </vertical>

                </frame>


                {/* <linear>
                                    <checkbox id="选择框_运行结束自动关闭后台" text="运行结束自动关闭后台" textColor="black" textStyle="bold" checked='false' />
                                </linear> */}
                {/* <frame w="*" h="*" gravity="center">
                    <text textSize="18sp" textColor="red" padding="10 10 10 10" w="auto" h="auto" text="↓↓↓异常设备点击查看↓↓↓" />
                </frame> */}
                {/* <linear>

                </linear> */}

            </vertical>
        </frame>
    );
    ui.run(() => { waw.setPosition(参数1, 参数2) })
    waw.setSize(参数3 - 参数1, 参数4 - 参数2);
    waw.setTouchable(true);
    waw.tcfuc.on("click", function () {
        waw.close();
    });
    var 应用稂 = ["推荐", "排行", "最新", "体重"]

    for (let index = 1; index < 应用稂.length; index++) {
        waw['showHide_func应用中心' + 应用稂[index]].setVisibility(View.GONE)
    }

    waw["应用中心" + 应用稂[0]].on("click", function () {
        animator = ObjectAnimator.ofFloat(waw["应用中心" + 应用稂[0]], "alpha", 1, 0, 1);
        animator.setDuration(500); //动画时间
        animator.start();
        waw['showHide_func应用中心' + 应用稂[1]].setVisibility(View.GONE)
        waw['showHide_func应用中心' + 应用稂[2]].setVisibility(View.GONE)
        waw['showHide_func应用中心' + 应用稂[3]].setVisibility(View.GONE)
        waw["showHide_func应用中心" + 应用稂[0]].setVisibility(View.VISIBLE)
        animator = ObjectAnimator.ofFloat(waw["showHide_func应用中心" + 应用稂[0]], "alpha", 1, 0, 1);
        animator.setDuration(500); //动画时间
        animator.start();
    });
    waw["应用中心" + 应用稂[1]].on("click", function () {
        animator = ObjectAnimator.ofFloat(waw["应用中心" + 应用稂[1]], "alpha", 1, 0, 1);
        animator.setDuration(800); //动画时间
        animator.start();
        waw['showHide_func应用中心' + 应用稂[0]].setVisibility(View.GONE)
        waw['showHide_func应用中心' + 应用稂[2]].setVisibility(View.GONE)
        waw['showHide_func应用中心' + 应用稂[3]].setVisibility(View.GONE)
        waw["showHide_func应用中心" + 应用稂[1]].setVisibility(View.VISIBLE)
        animator = ObjectAnimator.ofFloat(waw["showHide_func应用中心" + 应用稂[1]], "alpha", 1, 0, 1);
        animator.setDuration(500); //动画时间
        animator.start();
    });
    waw["应用中心" + 应用稂[2]].on("click", function () {
        animator = ObjectAnimator.ofFloat(waw["应用中心" + 应用稂[2]], "alpha", 1, 0, 1);
        animator.setDuration(800); //动画时间
        animator.start();
        waw['showHide_func应用中心' + 应用稂[1]].setVisibility(View.GONE)
        waw['showHide_func应用中心' + 应用稂[0]].setVisibility(View.GONE)
        waw['showHide_func应用中心' + 应用稂[3]].setVisibility(View.GONE)
        waw["showHide_func应用中心" + 应用稂[2]].setVisibility(View.VISIBLE)
        animator = ObjectAnimator.ofFloat(waw["showHide_func应用中心" + 应用稂[2]], "alpha", 1, 0, 1);
        animator.setDuration(500); //动画时间
        animator.start();
    });
    waw["应用中心" + 应用稂[3]].on("click", function () {
        animator = ObjectAnimator.ofFloat(waw["应用中心" + 应用稂[3]], "alpha", 1, 0, 1);
        animator.setDuration(800); //动画时间
        animator.start();
        waw['showHide_func应用中心' + 应用稂[1]].setVisibility(View.GONE)
        waw['showHide_func应用中心' + 应用稂[0]].setVisibility(View.GONE)
        waw['showHide_func应用中心' + 应用稂[2]].setVisibility(View.GONE)
        waw["showHide_func应用中心" + 应用稂[3]].setVisibility(View.VISIBLE)
        animator = ObjectAnimator.ofFloat(waw["showHide_func应用中心" + 应用稂[3]], "alpha", 1, 0, 1);
        animator.setDuration(500); //动画时间
        animator.start();
    });
    waw.kxxcy.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dloss.chelun.com/g4/down/r/owl_package_20230202_3830_d41d8cd98f00b204e9800998ecf8427e_31499-0078100001.apk", "开心学成语")
        });
        waw.close();
    });
    waw.ttxcy.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dloss.chelun.com/g4/down/r/owl_package_20230202_3830_d41d8cd98f00b204e9800998ecf8427e_27036-0077940001.apk", "天天学成语")
        });
        waw.close();
    });
    waw.dtwzb.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dloss.chelun.com/g4/down/r/owl_package_20230213_3830_d41d8cd98f00b204e9800998ecf8427e_41196-0081900001.apk", "答题我最棒")
        });
        waw.close();
    });
    waw.zndr.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn-iaa.thefourthweek.com/apk/bzndr4/bzndr4-release-v1.2.0-shr.apk", "最牛达人")
        });
        waw.close();
    });
    waw.tzpt.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dloss.chelun.com/g4/down/r/owl_package_20230213_3830_d41d8cd98f00b204e9800998ecf8427e_86348-0081940001.apk", "体重拼图")
        });
        waw.close();
    });
    waw.cgdr.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dloss.chelun.com/g4/down/r/owl_package_20230202_3830_d41d8cd98f00b204e9800998ecf8427e_38195-0078140001.apk", "闯关达人")
        });
        waw.close();
    });
    waw.wzctq.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dloss.chelun.com/g4/down/r/owl_package_20230202_3830_d41d8cd98f00b204e9800998ecf8427e_65756-0078060001.apk", "我找茬特强")
        });
        waw.close();
    });
    waw.szrxx.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dloss.chelun.com/g4/down/r/owl_package_20230202_3830_d41d8cd98f00b204e9800998ecf8427e_65756-0078060001.apk", "数字乐消消")
        });
        waw.close();
    });
    waw.hwxsz.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dloss.chelun.com/g4/down/r/owl_package_20230202_3830_d41d8cd98f00b204e9800998ecf8427e_61975-0077900001.apk", "和我消数字")
        });
        waw.close();
    });

    waw.ptxwz.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dl.tanlnet.com/plan/download_0002700001_20230301_183555_5333.apk", "拼图小王子")
        });
        waw.close();
    });

    waw.pthjd.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dloss.chelun.com/g4/down/r/owl_package_20230202_3830_d41d8cd98f00b204e9800998ecf8427e_44245-0077860001.apk", "拼图很简单")
        });
        waw.close();
    });

    waw.mhppr.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dl.tanlnet.com/plan/download_0002620001_20230223_144722_3186.apk", "梦幻拼拼乐")
        });
        waw.close();
    });

    waw.ppcr.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://dl.tanlnet.com/plan/download_0002250001_20230222_155525_5037.apk", "拼拼超人")
        });
        waw.close();
    });


    waw.csddx.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star33-a87340366/share.apk", "财神点点消")
        });
        waw.close();
    });

    waw.qs.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star31-a99746147/share.apk", "鼠钱")
        });
        waw.close();
    });
    waw.sgbfr.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/cyyd/apps/apkstar6/channels/share/sgbfl.apk", "水果缤纷乐")
        });
        waw.close();
    });
    waw.cyhjh.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/mars25-a15988775/share.apk", "成语合家欢")
        });
        waw.close();
    });

    waw.cyyqs.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.ihandysoft.cn/invite/app/mars23-a99362352/share.apk", "成语摇钱树")
        });
        waw.close();
    });

    waw.cyttr.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.ihandysoft.cn/invite/app/mars21-a35130945/share.apk", "成语天天乐")
        });
        waw.close();
    });
    waw.cyxxc.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/mars28-a47910148/share.apk", "成语小秀才")
        });
        waw.close();
    });
    waw.cyxdj.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/mars27-A37965702/share.apk", "成语小当家")
        });
        waw.close();
    });
    waw.dxcj.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star34-a16671756/share.apk", "点消成金")
        });
        waw.close();
    });
    waw.ffnc.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star35-a31271117/share.apk", "发发农场")
        });
        waw.close();
    });
    waw.cyccr.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/mars29-a25066076/share.apk", "成语猜猜乐")
        });
        waw.close();
    });
    waw.xzxxr.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star37-a19930283/share.apk", "小猪消消乐")
        });
        waw.close();
    });
    waw.cydjr.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/mars26-a88911748/share.apk", "成语大家乐")
        });
        waw.close();
    });
    waw.xyxxx.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star40-a79010916/share.apk", "幸运消消消")
        });
        waw.close();
    });
    waw.hrxtg.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star27-a84459180/share.apk", "欢乐消糖果")
        });
        waw.close();
    });
    waw.cythl.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/mars30-a88721521/share.apk", "成语探花郎")
        });
        waw.close();
    });
    waw.zcjbm.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star39-a55257147/share.apk", "招财进宝喵")
        });
        waw.close();
    });

    waw.ncrdd.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star41-a28173997/share.apk", "农场乐多多")
        });
        waw.close();
    });

    waw.cytjj.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star36-a33755783/share.apk", "成语淘金记")
        });
        waw.close();
    });

    waw.qcxz.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star36-a33755783/share.apk", "欢乐招财狗")
        });
        waw.close();
    });

    waw.bkxxr.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/shell-a14309076/share.apk", "贝壳消消乐")
        });
        waw.close();
    });//
    waw.xmzcr.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.ihandysoft.cn/invite/app/star30-a45642546/share.apk", "小猫招财乐")
        });
        waw.close();
    });//
    waw.cynbw.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/mars19-a80277390/share.apk", "成语南波万")
        });
        waw.close();
    });//
    waw.ybddx.on("click", function () {
        toastLog("下载中...")
        threads.start(function () {
            下载apk("https://cdn.inhyperloop.cn/invite/app/star26-a15564323/share.apk", "元宝点点消")
        });
        waw.close();
    });//


    setTimeout(() => {
        waw.close();
    }, 参数5);
}

function 下载apk(参数1, 参数2) {
    threads.start(function () {
        alert('[' + 参数2 + ']下载中...')
    });

    var url = 参数1;
    var call = http
        .client()
        .newCall(
            http.buildRequest(url, {
                method: "GET",
            })
        )
        .execute();
    var fs = new java.io.FileOutputStream("/sdcard/" + 参数2 + ".apk");
    var buffer = util.java.array("byte", 1024); //byte[]
    var byteSum = 0; //总共读取的文件大小
    var byteRead; //每次读取的byte数
    var is = call.body().byteStream();
    var fos = call.body().contentLength();
    log(fos);
    log("开始下载");
    var 数 = 0
    aw缓存配置("下载进度情况", 0)
    threads.start(function () {
        download()
    });
    while ((byteRead = is.read(buffer)) != -1) {
        byteSum += byteRead;
        fs.write(buffer, 0, byteRead); //读取
        数 = 数 + 1
        if (数 >= 1000) {
            var 进度 = (byteSum / fos) * 100
            log(进度 + "%")
            aw缓存配置("下载进度情况", ~~进度)
            数 = 0
        }

    }
    log("下载完成");
    toast("下载成功");
    aw缓存配置("下载进度情况", 100)
    whetherRoot()
    sleep(1500)
    awcontrol(/确定/, 0) && sleep(1000)
    media.scanFile("/sdcard/" + 参数2 + ".apk")//刷新图库
    app.viewFile("/sdcard/" + 参数2 + ".apk");
    return true
}
function download() {
    downloadDialog = dialogs.build({
        title: "加载中...",
        // positive: "暂停",
        // negative: "取消",
        progress: {
            max: 100,
            showMinMax: true
        },
        autoDismiss: false
    })
        .on("positive", () => {
            if (downloadDialog.getActionButton("positive") == "暂停") {
                stopDownload();
                downloadDialog.setActionButton("positive", "继续");
            } else {
                startDownload();
                downloadDialog.setActionButton("positive", "暂停");
            }
        })
        .on("negative", () => {
            stopDownload();
            downloadDialog.dismiss();
            downloadDialog = null;
        })
        .show();
    startDownload();
}
function startDownload() {
    downloadId = setInterval(() => {
        // var p = downloadDialog.getProgress();
        var p = aw缓存配置("下载进度情况") * 1
        if (p >= 100) {
            stopDownload();
            downloadDialog.dismiss();
            downloadDialog = null;
            toast("下载完成");
        } else {
            downloadDialog.setProgress(p);
        }
    }, 100);
}

function stopDownload() {
    clearInterval(downloadId);
}

// 当用户回到本界面时，resume事件会被触发
ui.emitter.on("resume", function () {
    // 此时根据无障碍服务的开启情况，同步开关的状态
    ui.autoService.checked = auto.service != null;
    try {
        ui.floatyService.checked = (new android.provider.Settings).canDrawOverlays(context)
    } catch (error) {
        ui.floatyService.checked = true
    }
});



// 当用户回到本界面时，resume事件会被触发
ui.emitter.on("resume", function () {
    // 此时根据无障碍服务的开启情况，同步开关的状态
    ui.autoService.checked = auto.service != null;
});

//创建选项菜单(右上角)
ui.emitter.on("create_options_menu", menu => {
    menu.add("日志");
    menu.add("关于");
});
//监听选项菜单点击
ui.emitter.on("options_item_selected", (e, item) => {
    switch (item.getTitle()) {
        case "日志":
            app.startActivity("console")
            break;
        case "关于":
            alert("关于", "养标签专用 v5.13.3");
            break;
    }
    e.consumed = true;
});
activity.setSupportActionBar(ui.toolbar);

//设置滑动页面的标题
ui.viewpager.setTitles(["首页", "斗音", "块手", "头条", "百度", "QQ", "懂车", "淘宝", "苏宁易购", "手机天猫", "腾讯新闻"]);
//让滑动页面和标签栏联动
ui.tabs.setupWithViewPager(ui.viewpager);


//让工具栏左上角可以打开侧拉菜单
ui.toolbar.setupWithDrawer(ui.drawer);

ui.menu.setDataSource([
    {
        title: "无障碍服务",
        id: "autoService",
        checked: auto.service != null,
        icon: "@drawable/ic_android_black_48dp"
    },
    {
        title: "悬浮窗权限",
        id: "floatyService",
        checked: (new android.provider.Settings).canDrawOverlays(context),
        icon: "@drawable/ic_chrome_reader_mode_black_48dp"
    },
    {
        title: "浮窗控制",
        id: "全局浮窗控制",
        icon: "@drawable/ic_settings_black_48dp",
    },
    {
        title: "激活码",
        icon: "@drawable/ic_assignment_ind_black_48dp",
        id: 'yincang3'
    },
    {
        title: "解除绑定",
        icon: "@drawable/ic_vpn_key_black_48dp",
        id: 'yincang2'
    },
    {
        title: "市场",
        icon: "@drawable/ic_account_balance_black_48dp",
        id: 'yincang5'
    },
    {
        title: "退出",
        icon: "@drawable/ic_exit_to_app_black_48dp",
        id: 'yincang4'
    }
]);




ui.menu.on("item_click", item => {
    switch (item.title) {
        case "激活码":
            var 缓存 = storages.create("输入框1")
            var xsx = 缓存.get("激活码")
            dialogs.rawInput("请输入激活码", xsx)
                .then(title => {
                    if (!title) {
                        return;
                    }
                    log(title)
                    缓存.put("激活码", title);
                })
            break;
        case "解除绑定":
            var 缓存 = storages.create("输入框1")
            var xsx = 缓存.get("激活码")
            threads.start(function () {
                // 验证用户("337995235", "养标签专用", xsx)
                解除卡密绑定("337995235", "养标签专用", xsx)
            });
            break;
        case "市场":

            log("应用市场桌面")
            threads.start(function () {
                应用市场桌面(w * 0.05, h * 0.1, w * 0.95, h * 0.85, 150000)
            });

            break;
        case "退出":
            ui.finish();
            break;



    }
})

ui.run(() => {
    var 缓存 = storages.create("输入框1")

    // if (缓存.get("选择框_运行结束自动关闭后台") != null) { ui.选择框_运行结束自动关闭后台.setChecked(缓存.get("选择框_运行结束自动关闭后台")) }

    if (缓存.get("浮窗状态") != undefined) { 浮窗状态 = 缓存.get("浮窗状态") }
    // log("界面:" + 浮窗状态)
    if (缓存.get("输入框抖音关键词内容") != undefined) { ui.输入框抖音关键词内容.setText(缓存.get("输入框抖音关键词内容")) }
    if (缓存.get("输入框抖音关注比例") != undefined) { ui.输入框抖音关注比例.setText(缓存.get("输入框抖音关注比例")) }
    if (缓存.get("输入框抖音点赞比例") != undefined) { ui.输入框抖音点赞比例.setText(缓存.get("输入框抖音点赞比例")) }
    if (缓存.get("输入框抖音播放时长小") != undefined) { ui.输入框抖音播放时长小.setText(缓存.get("输入框抖音播放时长小")) }
    if (缓存.get("输入框抖音播放时长大") != undefined) { ui.输入框抖音播放时长大.setText(缓存.get("输入框抖音播放时长大")) }
    if (缓存.get("输入框抖音直播播放时长小") != undefined) { ui.输入框抖音直播播放时长小.setText(缓存.get("输入框抖音直播播放时长小")) }
    if (缓存.get("输入框抖音直播播放时长大") != undefined) { ui.输入框抖音直播播放时长大.setText(缓存.get("输入框抖音直播播放时长大")) }
    if (缓存.get("输入框抖音购物比例") != undefined) { ui.输入框抖音购物比例.setText(缓存.get("输入框抖音购物比例")) }
    if (缓存.get("输入框抖音总运行时长") != undefined) { ui.输入框抖音总运行时长.setText(缓存.get("输入框抖音总运行时长")) }
    if (缓存.get("输入框抖音评论比例") != undefined) { ui.输入框抖音评论比例.setText(缓存.get("输入框抖音评论比例")) }
    if (缓存.get("输入框抖音评论内容") != undefined) { ui.输入框抖音评论内容.setText(缓存.get("输入框抖音评论内容")) }
    if (缓存.get("输入框抖音浏览推荐时长") != undefined) { ui.输入框抖音浏览推荐时长.setText(缓存.get("输入框抖音浏览推荐时长")) }
    if (缓存.get("输入框抖音换标签") != undefined) { ui.输入框抖音换标签.setText(缓存.get("输入框抖音换标签")) }
    if (缓存.get("输入框抖音收藏比例") != undefined) { ui.输入框抖音收藏比例.setText(缓存.get("输入框抖音收藏比例")) }


    if (缓存.get("选择框_抖音搜索关键词") != null) { ui.选择框_抖音搜索关键词.setChecked(缓存.get("选择框_抖音搜索关键词")) }
    if (缓存.get("选择框_抖音收藏") != null) { ui.选择框_抖音收藏.setChecked(缓存.get("选择框_抖音收藏")) }
    if (缓存.get("选择框_抖音购物") != null) { ui.选择框_抖音购物.setChecked(缓存.get("选择框_抖音购物")) }
    if (缓存.get("选择框_百度") != null) { ui.选择框_百度.setChecked(缓存.get("选择框_百度")) }
    if (缓存.get("选择框_抖音评论") != null) { ui.选择框_抖音评论.setChecked(缓存.get("选择框_抖音评论")) }
    if (缓存.get("选择框_QQ浏览器") != null) { ui.选择框_QQ浏览器.setChecked(缓存.get("选择框_QQ浏览器")) }
    if (缓存.get("选择框_头条") != null) { ui.选择框_头条.setChecked(缓存.get("选择框_头条")) }
    if (缓存.get("选择框_快手") != null) { ui.选择框_快手.setChecked(缓存.get("选择框_快手")) }
    if (缓存.get("选择框_抖音") != null) { ui.选择框_抖音.setChecked(缓存.get("选择框_抖音")) }
    if (缓存.get("选择框_淘宝") != null) { ui.选择框_淘宝.setChecked(缓存.get("选择框_淘宝")) }
    if (缓存.get("选择框_懂车帝") != null) { ui.选择框_懂车帝.setChecked(缓存.get("选择框_懂车帝")) }
    if (缓存.get("选择框_手机天猫") != null) { ui.选择框_手机天猫.setChecked(缓存.get("选择框_手机天猫")) }
    if (缓存.get("选择框_苏宁易购") != null) { ui.选择框_苏宁易购.setChecked(缓存.get("选择框_苏宁易购")) }
    if (缓存.get("选择框_抖音关注") != null) { ui.选择框_抖音关注.setChecked(缓存.get("选择框_抖音关注")) }
    if (缓存.get("选择框_抖音点赞") != null) { ui.选择框_抖音点赞.setChecked(缓存.get("选择框_抖音点赞")) }
    if (缓存.get("选择框_抖音直播") != null) { ui.选择框_抖音直播.setChecked(缓存.get("选择框_抖音直播")) }
    if (缓存.get("选择框_抖音综合") != null) { ui.选择框_抖音综合.setChecked(缓存.get("选择框_抖音综合")) }



    if (缓存.get("选择框_抖音关键循环") != null) { ui.选择框_抖音关键循环.setChecked(缓存.get("选择框_抖音关键循环")) }
    if (缓存.get("选择框_抖音关键单次") != null) { ui.选择框_抖音关键单次.setChecked(缓存.get("选择框_抖音关键单次")) }
    if (缓存.get("选择框_抖音关键传奇游戏推荐") != null) { ui.选择框_抖音关键传奇游戏推荐.setChecked(缓存.get("选择框_抖音关键传奇游戏推荐")) }
    if (缓存.get("选择框_抖音关键仙侠游戏推荐") != null) { ui.选择框_抖音关键仙侠游戏推荐.setChecked(缓存.get("选择框_抖音关键仙侠游戏推荐")) }
    if (缓存.get("选择框_抖音关键诛仙攻略") != null) { ui.选择框_抖音关键诛仙攻略.setChecked(缓存.get("选择框_抖音关键诛仙攻略")) }
    if (缓存.get("选择框_抖音关键原始传奇攻略") != null) { ui.选择框_抖音关键原始传奇攻略.setChecked(缓存.get("选择框_抖音关键原始传奇攻略")) }

    if (缓存.get("选择框_抖音关键旅游攻略") != null) { ui.选择框_抖音关键旅游攻略.setChecked(缓存.get("选择框_抖音关键旅游攻略")) }
    if (缓存.get("选择框_抖音关键交友软件排行") != null) { ui.选择框_抖音关键交友软件排行.setChecked(缓存.get("选择框_抖音关键交友软件排行")) }
    if (缓存.get("选择框_抖音关键交友软件推荐") != null) { ui.选择框_抖音关键交友软件推荐.setChecked(缓存.get("选择框_抖音关键交友软件推荐")) }
    if (缓存.get("选择框_抖音关键旅游景点推荐") != null) { ui.选择框_抖音关键旅游景点推荐.setChecked(缓存.get("选择框_抖音关键旅游景点推荐")) }
    if (缓存.get("选择框_抖音关键北京旅游景点推荐") != null) { ui.选择框_抖音关键北京旅游景点推荐.setChecked(缓存.get("选择框_抖音关键北京旅游景点推荐")) }

    if (缓存.get("选择框_抖音关键大理旅游景点推荐") != null) { ui.选择框_抖音关键大理旅游景点推荐.setChecked(缓存.get("选择框_抖音关键大理旅游景点推荐")) }
    //--------------抖音------------------
    if (缓存.get("选择框_快手直播")) {
        ui.showHide_func快手直播卡片.setVisibility(View.VISIBLE)
    } else {
        ui.showHide_func快手直播卡片.setVisibility(View.GONE)
    }


    if (缓存.get("输入框快手评论内容") != undefined) { ui.输入框快手评论内容.setText(缓存.get("输入框快手评论内容")) }
    if (缓存.get("输入框快手评论比例") != undefined) { ui.输入框快手评论比例.setText(缓存.get("输入框快手评论比例")) }
    if (缓存.get("输入框快手关键词内容") != undefined) { ui.输入框快手关键词内容.setText(缓存.get("输入框快手关键词内容")) }
    if (缓存.get("输入框快手关注比例") != undefined) { ui.输入框快手关注比例.setText(缓存.get("输入框快手关注比例")) }
    if (缓存.get("输入框快手点赞比例") != undefined) { ui.输入框快手点赞比例.setText(缓存.get("输入框快手点赞比例")) }
    if (缓存.get("输入框快手播放时长小") != undefined) { ui.输入框快手播放时长小.setText(缓存.get("输入框快手播放时长小")) }
    if (缓存.get("输入框快手播放时长大") != undefined) { ui.输入框快手播放时长大.setText(缓存.get("输入框快手播放时长大")) }
    if (缓存.get("输入框快手直播播放时长小") != undefined) { ui.输入框快手直播播放时长小.setText(缓存.get("输入框快手直播播放时长小")) }
    if (缓存.get("输入框快手直播播放时长大") != undefined) { ui.输入框快手直播播放时长大.setText(缓存.get("输入框快手直播播放时长大")) }
    if (缓存.get("输入框快手购物比例") != undefined) { ui.输入框快手购物比例.setText(缓存.get("输入框快手购物比例")) }
    if (缓存.get("输入框快手总运行时长") != undefined) { ui.输入框快手总运行时长.setText(缓存.get("输入框快手总运行时长")) }
    if (缓存.get("输入框快手浏览推荐时长") != undefined) { ui.输入框快手浏览推荐时长.setText(缓存.get("输入框快手浏览推荐时长")) }
    if (缓存.get("输入框快手换标签") != undefined) { ui.输入框快手换标签.setText(缓存.get("输入框快手换标签")) }
    if (缓存.get("下拉框快手排序") != undefined) { ui.下拉框快手排序.setSelection(缓存.get("下拉框快手排序")) }
    if (缓存.get("下拉框快手发布时间") != undefined) { ui.下拉框快手发布时间.setSelection(缓存.get("下拉框快手发布时间")) }
    if (缓存.get("下拉框快手作品时长") != undefined) { ui.下拉框快手作品时长.setSelection(缓存.get("下拉框快手作品时长")) }
    if (缓存.get("下拉框快手搜索范围") != undefined) { ui.下拉框快手搜索范围.setSelection(缓存.get("下拉框快手搜索范围")) }
    // toastLog(ui.下拉框快手排序.getSelectedItemPosition());
    if (缓存.get("输入框快手直播评论内容") != undefined) { ui.输入框快手直播评论内容.setText(缓存.get("输入框快手直播评论内容")) }
    if (缓存.get("输入框快手直播点赞比例") != undefined) { ui.输入框快手直播点赞比例.setText(缓存.get("输入框快手直播点赞比例")) }
    if (缓存.get("输入框快手直播喊话比例") != undefined) { ui.输入框快手直播喊话比例.setText(缓存.get("输入框快手直播喊话比例")) }
    if (缓存.get("选择框_快手直播点赞") != null) { ui.选择框_快手直播点赞.setChecked(缓存.get("选择框_快手直播点赞")) }
    if (缓存.get("选择框_快手直播喊话") != null) { ui.选择框_快手直播喊话.setChecked(缓存.get("选择框_快手直播喊话")) }


    if (缓存.get("选择框_快手视频") != null) { ui.选择框_快手视频.setChecked(缓存.get("选择框_快手视频")) }
    if (缓存.get("选择框_快手购物") != null) { ui.选择框_快手购物.setChecked(缓存.get("选择框_快手购物")) }
    if (缓存.get("选择框_快手关注") != null) { ui.选择框_快手关注.setChecked(缓存.get("选择框_快手关注")) }
    if (缓存.get("选择框_快手点赞") != null) { ui.选择框_快手点赞.setChecked(缓存.get("选择框_快手点赞")) }
    if (缓存.get("选择框_快手直播") != null) { ui.选择框_快手直播.setChecked(缓存.get("选择框_快手直播")) }
    if (缓存.get("选择框_快手综合") != null) { ui.选择框_快手综合.setChecked(缓存.get("选择框_快手综合")) }
    if (缓存.get("选择框_快手评论") != null) { ui.选择框_快手评论.setChecked(缓存.get("选择框_快手评论")) }
    if (缓存.get("选择框_快手筛选") != null) { ui.选择框_快手筛选.setChecked(缓存.get("选择框_快手筛选")) }

    if (缓存.get("选择框_快手搜索关键词") != null) { ui.选择框_快手搜索关键词.setChecked(缓存.get("选择框_快手搜索关键词")) }
    if (缓存.get("选择框_快手关键循环") != null) { ui.选择框_快手关键循环.setChecked(缓存.get("选择框_快手关键循环")) }
    if (缓存.get("选择框_快手关键单次") != null) { ui.选择框_快手关键单次.setChecked(缓存.get("选择框_快手关键单次")) }
    if (缓存.get("选择框_快手关键股票大盘行情") != null) { ui.选择框_快手关键股票大盘行情.setChecked(缓存.get("选择框_快手关键股票大盘行情")) }
    if (缓存.get("选择框_快手关键财经股票") != null) { ui.选择框_快手关键财经股票.setChecked(缓存.get("选择框_快手关键财经股票")) }
    if (缓存.get("选择框_快手关键北向资金连续加仓") != null) { ui.选择框_快手关键北向资金连续加仓.setChecked(缓存.get("选择框_快手关键北向资金连续加仓")) }
    if (缓存.get("选择框_快手关键财经新闻") != null) { ui.选择框_快手关键财经新闻.setChecked(缓存.get("选择框_快手关键财经新闻")) }

    if (缓存.get("选择框_快手关键护肝片") != null) { ui.选择框_快手关键护肝片.setChecked(缓存.get("选择框_快手关键护肝片")) }
    if (缓存.get("选择框_快手关键鹿牌参茸颗粒") != null) { ui.选择框_快手关键鹿牌参茸颗粒.setChecked(缓存.get("选择框_快手关键鹿牌参茸颗粒")) }
    if (缓存.get("选择框_快手关键成人高考") != null) { ui.选择框_快手关键成人高考.setChecked(缓存.get("选择框_快手关键成人高考")) }
    if (缓存.get("选择框_快手关键保险") != null) { ui.选择框_快手关键保险.setChecked(缓存.get("选择框_快手关键保险")) }

    if (缓存.get("选择框_快手关键财经股票基础知识") != null) { ui.选择框_快手关键财经股票基础知识.setChecked(缓存.get("选择框_快手关键财经股票基础知识")) }
    if (缓存.get("选择框_快手关键股市基本知识从哪里学") != null) { ui.选择框_快手关键股市基本知识从哪里学.setChecked(缓存.get("选择框_快手关键股市基本知识从哪里学")) }
    if (缓存.get("选择框_快手关键财经股票分析学习") != null) { ui.选择框_快手关键财经股票分析学习.setChecked(缓存.get("选择框_快手关键财经股票分析学习")) }
    if (缓存.get("选择框_快手关键怎么分析财经股票涨停") != null) { ui.选择框_快手关键怎么分析财经股票涨停.setChecked(缓存.get("选择框_快手关键怎么分析财经股票涨停")) }
    if (缓存.get("选择框_快手关键财经用精准线能判断股票涨跌吗") != null) { ui.选择框_快手关键财经用精准线能判断股票涨跌吗.setChecked(缓存.get("选择框_快手关键财经用精准线能判断股票涨跌吗")) }
    //--------------快手------------------
    if (缓存.get("输入框头条评论内容") != undefined) { ui.输入框头条评论内容.setText(缓存.get("输入框头条评论内容")) }
    if (缓存.get("输入框头条评论比例") != undefined) { ui.输入框头条评论比例.setText(缓存.get("输入框头条评论比例")) }
    if (缓存.get("输入框头条关键词内容") != undefined) { ui.输入框头条关键词内容.setText(缓存.get("输入框头条关键词内容")) }
    if (缓存.get("输入框头条关注比例") != undefined) { ui.输入框头条关注比例.setText(缓存.get("输入框头条关注比例")) }
    if (缓存.get("输入框头条点赞比例") != undefined) { ui.输入框头条点赞比例.setText(缓存.get("输入框头条点赞比例")) }
    if (缓存.get("输入框头条播放时长小") != undefined) { ui.输入框头条播放时长小.setText(缓存.get("输入框头条播放时长小")) }
    if (缓存.get("输入框头条播放时长大") != undefined) { ui.输入框头条播放时长大.setText(缓存.get("输入框头条播放时长大")) }
    if (缓存.get("输入框头条直播播放时长小") != undefined) { ui.输入框头条直播播放时长小.setText(缓存.get("输入框头条直播播放时长小")) }
    if (缓存.get("输入框头条直播播放时长大") != undefined) { ui.输入框头条直播播放时长大.setText(缓存.get("输入框头条直播播放时长大")) }
    if (缓存.get("输入框头条总运行时长") != undefined) { ui.输入框头条总运行时长.setText(缓存.get("输入框头条总运行时长")) }
    if (缓存.get("输入框头条浏览推荐时长") != undefined) { ui.输入框头条浏览推荐时长.setText(缓存.get("输入框头条浏览推荐时长")) }
    if (缓存.get("输入框头条换标签") != undefined) { ui.输入框头条换标签.setText(缓存.get("输入框头条换标签")) }
    if (缓存.get("输入框头条收藏比例") != undefined) { ui.输入框头条收藏比例.setText(缓存.get("输入框头条收藏比例")) }

    if (缓存.get("选择框_头条搜索关键词") != null) { ui.选择框_头条搜索关键词.setChecked(缓存.get("选择框_头条搜索关键词")) }
    if (缓存.get("选择框_头条关键循环") != null) { ui.选择框_头条关键循环.setChecked(缓存.get("选择框_头条关键循环")) }
    if (缓存.get("选择框_头条关键单次") != null) { ui.选择框_头条关键单次.setChecked(缓存.get("选择框_头条关键单次")) }
    if (缓存.get("选择框_头条关键奥迪A4L售价") != null) { ui.选择框_头条关键奥迪A4L售价.setChecked(缓存.get("选择框_头条关键奥迪A4L售价")) }
    if (缓存.get("选择框_头条关键奥迪A6L售价") != null) { ui.选择框_头条关键奥迪A6L售价.setChecked(缓存.get("选择框_头条关键奥迪A6L售价")) }
    if (缓存.get("选择框_头条关键游玩攻略") != null) { ui.选择框_头条关键游玩攻略.setChecked(缓存.get("选择框_头条关键游玩攻略")) }
    if (缓存.get("选择框_头条关键旅游景点攻略") != null) { ui.选择框_头条关键旅游景点攻略.setChecked(缓存.get("选择框_头条关键旅游景点攻略")) }

    if (缓存.get("选择框_头条关键爱聊交友") != null) { ui.选择框_头条关键爱聊交友.setChecked(缓存.get("选择框_头条关键爱聊交友")) }

    if (缓存.get("选择框_头条关键冰箱销售排名") != null) { ui.选择框_头条关键冰箱销售排名.setChecked(缓存.get("选择框_头条关键冰箱销售排名")) }
    if (缓存.get("选择框_头条关键电视销售排名") != null) { ui.选择框_头条关键电视销售排名.setChecked(缓存.get("选择框_头条关键电视销售排名")) }
    if (缓存.get("选择框_头条关键交友软件排行") != null) { ui.选择框_头条关键交友软件排行.setChecked(缓存.get("选择框_头条关键交友软件排行")) }
    if (缓存.get("选择框_头条关键交友软件推荐") != null) { ui.选择框_头条关键交友软件推荐.setChecked(缓存.get("选择框_头条关键交友软件推荐")) }
    if (缓存.get("选择框_头条关键面面交友") != null) { ui.选择框_头条关键面面交友.setChecked(缓存.get("选择框_头条关键面面交友")) }

    if (缓存.get("选择框_头条收藏") != null) { ui.选择框_头条收藏.setChecked(缓存.get("选择框_头条收藏")) }
    if (缓存.get("选择框_头条关注") != null) { ui.选择框_头条关注.setChecked(缓存.get("选择框_头条关注")) }
    if (缓存.get("选择框_头条点赞") != null) { ui.选择框_头条点赞.setChecked(缓存.get("选择框_头条点赞")) }
    if (缓存.get("选择框_头条直播") != null) { ui.选择框_头条直播.setChecked(缓存.get("选择框_头条直播")) }
    if (缓存.get("选择框_头条综合") != null) { ui.选择框_头条综合.setChecked(缓存.get("选择框_头条综合")) }
    if (缓存.get("选择框_头条评论") != null) { ui.选择框_头条评论.setChecked(缓存.get("选择框_头条评论")) }
    //头条---------------------------------------------------------
    if (缓存.get("输入框百度关键词内容") != undefined) { ui.输入框百度关键词内容.setText(缓存.get("输入框百度关键词内容")) }
    if (缓存.get("输入框百度播放时长小") != undefined) { ui.输入框百度播放时长小.setText(缓存.get("输入框百度播放时长小")) }
    if (缓存.get("输入框百度播放时长大") != undefined) { ui.输入框百度播放时长大.setText(缓存.get("输入框百度播放时长大")) }
    if (缓存.get("输入框百度总运行时长") != undefined) { ui.输入框百度总运行时长.setText(缓存.get("输入框百度总运行时长")) }
    if (缓存.get("输入框百度浏览推荐时长") != undefined) { ui.输入框百度浏览推荐时长.setText(缓存.get("输入框百度浏览推荐时长")) }
    if (缓存.get("输入框百度换标签") != undefined) { ui.输入框百度换标签.setText(缓存.get("输入框百度换标签")) }
    //百度---------------------------------------------------------
    if (缓存.get("输入框QQ浏览器关键词内容") != undefined) { ui.输入框QQ浏览器关键词内容.setText(缓存.get("输入框QQ浏览器关键词内容")) }
    if (缓存.get("输入框QQ浏览器播放时长小") != undefined) { ui.输入框QQ浏览器播放时长小.setText(缓存.get("输入框QQ浏览器播放时长小")) }
    if (缓存.get("输入框QQ浏览器播放时长大") != undefined) { ui.输入框QQ浏览器播放时长大.setText(缓存.get("输入框QQ浏览器播放时长大")) }
    if (缓存.get("输入框QQ浏览器总运行时长") != undefined) { ui.输入框QQ浏览器总运行时长.setText(缓存.get("输入框QQ浏览器总运行时长")) }
    if (缓存.get("输入框QQ浏览器浏览推荐时长") != undefined) { ui.输入框QQ浏览器浏览推荐时长.setText(缓存.get("输入框QQ浏览器浏览推荐时长")) }
    if (缓存.get("输入框QQ浏览器换标签") != undefined) { ui.输入框QQ浏览器换标签.setText(缓存.get("输入框QQ浏览器换标签")) }
    //QQ浏览器---------------------------------------------------------
    if (缓存.get("输入框懂车帝关键词内容") != undefined) { ui.输入框懂车帝关键词内容.setText(缓存.get("输入框懂车帝关键词内容")) }
    if (缓存.get("输入框懂车帝关注比例") != undefined) { ui.输入框懂车帝关注比例.setText(缓存.get("输入框懂车帝关注比例")) }
    if (缓存.get("输入框懂车帝点赞比例") != undefined) { ui.输入框懂车帝点赞比例.setText(缓存.get("输入框懂车帝点赞比例")) }
    if (缓存.get("输入框懂车帝播放时长小") != undefined) { ui.输入框懂车帝播放时长小.setText(缓存.get("输入框懂车帝播放时长小")) }
    if (缓存.get("输入框懂车帝播放时长大") != undefined) { ui.输入框懂车帝播放时长大.setText(缓存.get("输入框懂车帝播放时长大")) }
    if (缓存.get("输入框懂车帝直播播放时长小") != undefined) { ui.输入框懂车帝直播播放时长小.setText(缓存.get("输入框懂车帝直播播放时长小")) }
    if (缓存.get("输入框懂车帝直播播放时长大") != undefined) { ui.输入框懂车帝直播播放时长大.setText(缓存.get("输入框懂车帝直播播放时长大")) }
    if (缓存.get("输入框懂车帝收藏比例") != undefined) { ui.输入框懂车帝收藏比例.setText(缓存.get("输入框懂车帝收藏比例")) }
    if (缓存.get("输入框懂车帝总运行时长") != undefined) { ui.输入框懂车帝总运行时长.setText(缓存.get("输入框懂车帝总运行时长")) }
    if (缓存.get("输入框懂车帝评论比例") != undefined) { ui.输入框懂车帝评论比例.setText(缓存.get("输入框懂车帝评论比例")) }
    if (缓存.get("输入框懂车帝评论内容") != undefined) { ui.输入框懂车帝评论内容.setText(缓存.get("输入框懂车帝评论内容")) }
    if (缓存.get("输入框懂车帝浏览推荐时长") != undefined) { ui.输入框懂车帝浏览推荐时长.setText(缓存.get("输入框懂车帝浏览推荐时长")) }
    if (缓存.get("输入框懂车帝换标签") != undefined) { ui.输入框懂车帝换标签.setText(缓存.get("输入框懂车帝换标签")) }

    if (缓存.get("选择框_懂车帝收藏") != null) { ui.选择框_懂车帝收藏.setChecked(缓存.get("选择框_懂车帝收藏")) }
    if (缓存.get("选择框_懂车帝评论") != null) { ui.选择框_懂车帝评论.setChecked(缓存.get("选择框_懂车帝评论")) }

    if (缓存.get("选择框_懂车帝关注") != null) { ui.选择框_懂车帝关注.setChecked(缓存.get("选择框_懂车帝关注")) }
    if (缓存.get("选择框_懂车帝点赞") != null) { ui.选择框_懂车帝点赞.setChecked(缓存.get("选择框_懂车帝点赞")) }
    if (缓存.get("选择框_懂车帝视频") != null) { ui.选择框_懂车帝视频.setChecked(缓存.get("选择框_懂车帝视频")) }
    if (缓存.get("选择框_懂车帝小视频") != null) { ui.选择框_懂车帝小视频.setChecked(缓存.get("选择框_懂车帝小视频")) }
    if (缓存.get("选择框_懂车帝口碑") != null) { ui.选择框_懂车帝口碑.setChecked(缓存.get("选择框_懂车帝口碑")) }
    //--------------懂车帝------------------
    if (缓存.get("选择框_淘宝收藏") != null) { ui.选择框_淘宝收藏.setChecked(缓存.get("选择框_淘宝收藏")) }
    if (缓存.get("输入框淘宝关键词内容") != undefined) { ui.输入框淘宝关键词内容.setText(缓存.get("输入框淘宝关键词内容")) }
    if (缓存.get("输入框淘宝播放时长小") != undefined) { ui.输入框淘宝播放时长小.setText(缓存.get("输入框淘宝播放时长小")) }
    if (缓存.get("输入框淘宝播放时长大") != undefined) { ui.输入框淘宝播放时长大.setText(缓存.get("输入框淘宝播放时长大")) }
    if (缓存.get("输入框淘宝总运行时长") != undefined) { ui.输入框淘宝总运行时长.setText(缓存.get("输入框淘宝总运行时长")) }
    if (缓存.get("输入框淘宝收藏比例") != undefined) { ui.输入框淘宝收藏比例.setText(缓存.get("输入框淘宝收藏比例")) }
    if (缓存.get("输入框淘宝换标签") != undefined) { ui.输入框淘宝换标签.setText(缓存.get("输入框淘宝换标签")) }
    //淘宝---------------------------------------------------------
    if (缓存.get("选择框_苏宁易购收藏") != null) { ui.选择框_苏宁易购收藏.setChecked(缓存.get("选择框_苏宁易购收藏")) }
    if (缓存.get("输入框苏宁易购关键词内容") != undefined) { ui.输入框苏宁易购关键词内容.setText(缓存.get("输入框苏宁易购关键词内容")) }
    if (缓存.get("输入框苏宁易购播放时长小") != undefined) { ui.输入框苏宁易购播放时长小.setText(缓存.get("输入框苏宁易购播放时长小")) }
    if (缓存.get("输入框苏宁易购播放时长大") != undefined) { ui.输入框苏宁易购播放时长大.setText(缓存.get("输入框苏宁易购播放时长大")) }
    if (缓存.get("输入框苏宁易购总运行时长") != undefined) { ui.输入框苏宁易购总运行时长.setText(缓存.get("输入框苏宁易购总运行时长")) }
    if (缓存.get("输入框苏宁易购收藏比例") != undefined) { ui.输入框苏宁易购收藏比例.setText(缓存.get("输入框苏宁易购收藏比例")) }
    if (缓存.get("输入框苏宁易购换标签") != undefined) { ui.输入框苏宁易购换标签.setText(缓存.get("输入框苏宁易购换标签")) }
    if (缓存.get("选择框_苏宁易购搜索关键词") != null) { ui.选择框_苏宁易购搜索关键词.setChecked(缓存.get("选择框_苏宁易购搜索关键词")) }
    if (缓存.get("选择框_苏宁易购关键循环") != null) { ui.选择框_苏宁易购关键循环.setChecked(缓存.get("选择框_苏宁易购关键循环")) }
    if (缓存.get("选择框_苏宁易购关键单次") != null) { ui.选择框_苏宁易购关键单次.setChecked(缓存.get("选择框_苏宁易购关键单次")) }
    if (缓存.get("选择框_苏宁易购关键海尔双开门冰箱") != null) { ui.选择框_苏宁易购关键海尔双开门冰箱.setChecked(缓存.get("选择框_苏宁易购关键海尔双开门冰箱")) }
    if (缓存.get("选择框_苏宁易购关键高压锅") != null) { ui.选择框_苏宁易购关键高压锅.setChecked(缓存.get("选择框_苏宁易购关键高压锅")) }
    if (缓存.get("选择框_苏宁易购关键成人高考") != null) { ui.选择框_苏宁易购关键成人高考.setChecked(缓存.get("选择框_苏宁易购关键成人高考")) }
    if (缓存.get("选择框_苏宁易购关键保险") != null) { ui.选择框_苏宁易购关键保险.setChecked(缓存.get("选择框_苏宁易购关键保险")) }

    if (缓存.get("选择框_苏宁易购关键美的电饭煲基础知识") != null) { ui.选择框_苏宁易购关键美的电饭煲基础知识.setChecked(缓存.get("选择框_苏宁易购关键美的电饭煲基础知识")) }
    //苏宁易购---------------------------------------------------------
    if (缓存.get("选择框_手机天猫收藏") != null) { ui.选择框_手机天猫收藏.setChecked(缓存.get("选择框_手机天猫收藏")) }
    if (缓存.get("输入框手机天猫关键词内容") != undefined) { ui.输入框手机天猫关键词内容.setText(缓存.get("输入框手机天猫关键词内容")) }
    if (缓存.get("输入框手机天猫播放时长小") != undefined) { ui.输入框手机天猫播放时长小.setText(缓存.get("输入框手机天猫播放时长小")) }
    if (缓存.get("输入框手机天猫播放时长大") != undefined) { ui.输入框手机天猫播放时长大.setText(缓存.get("输入框手机天猫播放时长大")) }
    if (缓存.get("输入框手机天猫总运行时长") != undefined) { ui.输入框手机天猫总运行时长.setText(缓存.get("输入框手机天猫总运行时长")) }
    if (缓存.get("输入框手机天猫收藏比例") != undefined) { ui.输入框手机天猫收藏比例.setText(缓存.get("输入框手机天猫收藏比例")) }
    if (缓存.get("输入框手机天猫换标签") != undefined) { ui.输入框手机天猫换标签.setText(缓存.get("输入框手机天猫换标签")) }
    //手机天猫---------------------------------------------------------

    if (缓存.get("选择框_腾讯新搜索视频") != null) { ui.选择框_腾讯新搜索视频.setChecked(缓存.get("选择框_腾讯新搜索视频")) }
    if (缓存.get("选择框_腾讯新搜索咨询") != null) { ui.选择框_腾讯新搜索咨询.setChecked(缓存.get("选择框_腾讯新搜索咨询")) }
    if (缓存.get("选择框_腾讯新闻") != null) { ui.选择框_腾讯新闻.setChecked(缓存.get("选择框_腾讯新闻")) }
    if (缓存.get("选择框_腾讯新闻点赞") != null) { ui.选择框_腾讯新闻点赞.setChecked(缓存.get("选择框_腾讯新闻点赞")) }
    if (缓存.get("选择框_腾讯新闻浏览视频") != null) { ui.选择框_腾讯新闻浏览视频.setChecked(缓存.get("选择框_腾讯新闻浏览视频")) }
    if (缓存.get("选择框_腾讯新闻浏览要闻") != null) { ui.选择框_腾讯新闻浏览要闻.setChecked(缓存.get("选择框_腾讯新闻浏览要闻")) }
    if (缓存.get("选择框_腾讯新闻只浏览推荐要闻") != null) { ui.选择框_腾讯新闻只浏览推荐要闻.setChecked(缓存.get("选择框_腾讯新闻只浏览推荐要闻")) }
    if (缓存.get("选择框_腾讯新闻只浏览视频") != null) { ui.选择框_腾讯新闻只浏览视频.setChecked(缓存.get("选择框_腾讯新闻只浏览视频")) }

    if (缓存.get("输入框腾讯新闻点赞比例") != undefined) { ui.输入框腾讯新闻点赞比例.setText(缓存.get("输入框腾讯新闻点赞比例")) }
    if (缓存.get("输入框腾讯新闻浏览视频时长") != undefined) { ui.输入框腾讯新闻浏览视频时长.setText(缓存.get("输入框腾讯新闻浏览视频时长")) }
    if (缓存.get("输入框腾讯新闻关键词内容") != undefined) { ui.输入框腾讯新闻关键词内容.setText(缓存.get("输入框腾讯新闻关键词内容")) }
    if (缓存.get("输入框腾讯新闻播放时长小") != undefined) { ui.输入框腾讯新闻播放时长小.setText(缓存.get("输入框腾讯新闻播放时长小")) }
    if (缓存.get("输入框腾讯新闻播放时长大") != undefined) { ui.输入框腾讯新闻播放时长大.setText(缓存.get("输入框腾讯新闻播放时长大")) }
    if (缓存.get("输入框腾讯新闻总运行时长") != undefined) { ui.输入框腾讯新闻总运行时长.setText(缓存.get("输入框腾讯新闻总运行时长")) }
    if (缓存.get("输入框腾讯新闻浏览推荐时长") != undefined) { ui.输入框腾讯新闻浏览推荐时长.setText(缓存.get("输入框腾讯新闻浏览推荐时长")) }
    if (缓存.get("输入框腾讯新闻换标签") != undefined) { ui.输入框腾讯新闻换标签.setText(缓存.get("输入框腾讯新闻换标签")) }
    //腾讯新闻---------------------------------------------------------
    // if (缓存.get("输入框换号文本") != undefined) { ui.输入框换号文本.setText(缓存.get("输入框换号文本")) }
    threads.start(function () {
        let intranetIP = 抓系统版本()
        // alert(data);
        ui.run(() => {
            ui.系统版本.setText(intranetIP)
        })
    });

    log("保存")
})

ui.emitter.on("pause", () => {
    var 缓存 = storages.create("输入框1")
    缓存.put("浮窗状态", 浮窗状态);
    // 缓存.put("选择框_运行结束自动关闭后台", ui.选择框_运行结束自动关闭后台.isChecked());

    // log("保存:" + 浮窗状态)
    缓存.put("输入框抖音关键词内容", ui.输入框抖音关键词内容.text());
    缓存.put("输入框抖音关注比例", ui.输入框抖音关注比例.text());
    缓存.put("输入框抖音点赞比例", ui.输入框抖音点赞比例.text());
    缓存.put("输入框抖音播放时长小", ui.输入框抖音播放时长小.text());
    缓存.put("输入框抖音播放时长大", ui.输入框抖音播放时长大.text());
    缓存.put("输入框抖音直播播放时长小", ui.输入框抖音直播播放时长小.text());
    缓存.put("输入框抖音直播播放时长大", ui.输入框抖音直播播放时长大.text());
    缓存.put("输入框抖音购物比例", ui.输入框抖音购物比例.text());
    缓存.put("输入框抖音总运行时长", ui.输入框抖音总运行时长.text());
    缓存.put("输入框抖音评论比例", ui.输入框抖音评论比例.text());
    缓存.put("输入框抖音评论内容", ui.输入框抖音评论内容.text());
    缓存.put("输入框抖音浏览推荐时长", ui.输入框抖音浏览推荐时长.text());
    缓存.put("输入框抖音换标签", ui.输入框抖音换标签.text());
    缓存.put("输入框抖音收藏比例", ui.输入框抖音收藏比例.text());

    缓存.put("选择框_抖音搜索关键词", ui.选择框_抖音搜索关键词.isChecked());
    缓存.put("选择框_抖音关键循环", ui.选择框_抖音关键循环.isChecked());
    缓存.put("选择框_抖音关键单次", ui.选择框_抖音关键单次.isChecked());
    缓存.put("选择框_抖音关键传奇游戏推荐", ui.选择框_抖音关键传奇游戏推荐.isChecked());
    缓存.put("选择框_抖音关键仙侠游戏推荐", ui.选择框_抖音关键仙侠游戏推荐.isChecked());
    缓存.put("选择框_抖音关键诛仙攻略", ui.选择框_抖音关键诛仙攻略.isChecked());
    缓存.put("选择框_抖音关键原始传奇攻略", ui.选择框_抖音关键原始传奇攻略.isChecked());
    缓存.put("选择框_抖音关键旅游攻略", ui.选择框_抖音关键旅游攻略.isChecked());

    缓存.put("选择框_抖音关键交友软件排行", ui.选择框_抖音关键交友软件排行.isChecked());
    缓存.put("选择框_抖音关键交友软件推荐", ui.选择框_抖音关键交友软件推荐.isChecked());
    缓存.put("选择框_抖音关键旅游景点推荐", ui.选择框_抖音关键旅游景点推荐.isChecked());
    缓存.put("选择框_抖音关键北京旅游景点推荐", ui.选择框_抖音关键北京旅游景点推荐.isChecked());
    缓存.put("选择框_抖音关键大理旅游景点推荐", ui.选择框_抖音关键大理旅游景点推荐.isChecked());

    缓存.put("选择框_抖音收藏", ui.选择框_抖音收藏.isChecked());
    缓存.put("选择框_QQ浏览器", ui.选择框_QQ浏览器.isChecked());
    缓存.put("选择框_百度", ui.选择框_百度.isChecked());
    缓存.put("选择框_快手", ui.选择框_快手.isChecked());
    缓存.put("选择框_抖音", ui.选择框_抖音.isChecked());
    缓存.put("选择框_懂车帝", ui.选择框_懂车帝.isChecked());
    缓存.put("选择框_头条", ui.选择框_头条.isChecked());
    缓存.put("选择框_淘宝", ui.选择框_淘宝.isChecked());
    缓存.put("选择框_手机天猫", ui.选择框_手机天猫.isChecked());
    缓存.put("选择框_苏宁易购", ui.选择框_苏宁易购.isChecked());
    缓存.put("选择框_抖音关注", ui.选择框_抖音关注.isChecked());
    缓存.put("选择框_抖音点赞", ui.选择框_抖音点赞.isChecked());
    缓存.put("选择框_抖音评论", ui.选择框_抖音评论.isChecked());
    缓存.put("选择框_抖音购物", ui.选择框_抖音购物.isChecked());
    缓存.put("选择框_抖音直播", ui.选择框_抖音直播.isChecked());
    缓存.put("选择框_抖音综合", ui.选择框_抖音综合.isChecked());
    //----------------抖音---------------
    缓存.put("输入框快手关键词内容", ui.输入框快手关键词内容.text());
    缓存.put("输入框快手关注比例", ui.输入框快手关注比例.text());
    缓存.put("输入框快手点赞比例", ui.输入框快手点赞比例.text());
    缓存.put("输入框快手播放时长小", ui.输入框快手播放时长小.text());
    缓存.put("输入框快手播放时长大", ui.输入框快手播放时长大.text());
    缓存.put("输入框快手直播播放时长小", ui.输入框快手直播播放时长小.text());
    缓存.put("输入框快手直播播放时长大", ui.输入框快手直播播放时长大.text());
    缓存.put("输入框快手购物比例", ui.输入框快手购物比例.text());
    缓存.put("输入框快手总运行时长", ui.输入框快手总运行时长.text());
    缓存.put("输入框快手评论内容", ui.输入框快手评论内容.text());
    缓存.put("输入框快手评论比例", ui.输入框快手评论比例.text());
    缓存.put("输入框快手浏览推荐时长", ui.输入框快手浏览推荐时长.text());
    缓存.put("输入框快手换标签", ui.输入框快手换标签.text());
    缓存.put("下拉框快手排序", ui.下拉框快手排序.getSelectedItemPosition());
    缓存.put("下拉框快手发布时间", ui.下拉框快手发布时间.getSelectedItemPosition());
    缓存.put("下拉框快手作品时长", ui.下拉框快手作品时长.getSelectedItemPosition());
    缓存.put("下拉框快手搜索范围", ui.下拉框快手搜索范围.getSelectedItemPosition());
    缓存.put("输入框快手收藏比例", ui.输入框快手收藏比例.text());


    缓存.put("输入框快手直播点赞比例", ui.输入框快手直播点赞比例.text());
    缓存.put("输入框快手直播喊话比例", ui.输入框快手直播喊话比例.text());
    缓存.put("输入框快手直播评论内容", ui.输入框快手直播评论内容.text());
    缓存.put("选择框_快手直播点赞", ui.选择框_快手直播点赞.isChecked());
    缓存.put("选择框_快手直播喊话", ui.选择框_快手直播喊话.isChecked());

    缓存.put("选择框_快手收藏", ui.选择框_快手收藏.isChecked());
    缓存.put("选择框_快手评论", ui.选择框_快手评论.isChecked());
    缓存.put("选择框_快手关注", ui.选择框_快手关注.isChecked());
    缓存.put("选择框_快手点赞", ui.选择框_快手点赞.isChecked());
    缓存.put("选择框_快手筛选", ui.选择框_快手筛选.isChecked());
    缓存.put("选择框_快手视频", ui.选择框_快手视频.isChecked());

    缓存.put("选择框_快手购物", ui.选择框_快手购物.isChecked());
    缓存.put("选择框_快手直播", ui.选择框_快手直播.isChecked());
    缓存.put("选择框_快手综合", ui.选择框_快手综合.isChecked());

    缓存.put("选择框_快手搜索关键词", ui.选择框_快手搜索关键词.isChecked());
    缓存.put("选择框_快手关键循环", ui.选择框_快手关键循环.isChecked());
    缓存.put("选择框_快手关键单次", ui.选择框_快手关键单次.isChecked());
    缓存.put("选择框_快手关键股票大盘行情", ui.选择框_快手关键股票大盘行情.isChecked());
    缓存.put("选择框_快手关键财经股票", ui.选择框_快手关键财经股票.isChecked());
    缓存.put("选择框_快手关键北向资金连续加仓", ui.选择框_快手关键北向资金连续加仓.isChecked());
    缓存.put("选择框_快手关键财经新闻", ui.选择框_快手关键财经新闻.isChecked());

    缓存.put("选择框_快手关键护肝片", ui.选择框_快手关键护肝片.isChecked());
    缓存.put("选择框_快手关键鹿牌参茸颗粒", ui.选择框_快手关键鹿牌参茸颗粒.isChecked());
    缓存.put("选择框_快手关键成人高考", ui.选择框_快手关键成人高考.isChecked());
    缓存.put("选择框_快手关键保险", ui.选择框_快手关键保险.isChecked());

    缓存.put("选择框_快手关键财经股票基础知识", ui.选择框_快手关键财经股票基础知识.isChecked());
    缓存.put("选择框_快手关键股市基本知识从哪里学", ui.选择框_快手关键股市基本知识从哪里学.isChecked());
    缓存.put("选择框_快手关键财经股票分析学习", ui.选择框_快手关键财经股票分析学习.isChecked());
    缓存.put("选择框_快手关键怎么分析财经股票涨停", ui.选择框_快手关键怎么分析财经股票涨停.isChecked());
    缓存.put("选择框_快手关键财经用精准线能判断股票涨跌吗", ui.选择框_快手关键财经用精准线能判断股票涨跌吗.isChecked());
    //------------快手------------------
    缓存.put("输入框头条关键词内容", ui.输入框头条关键词内容.text());
    缓存.put("输入框头条关注比例", ui.输入框头条关注比例.text());
    缓存.put("输入框头条点赞比例", ui.输入框头条点赞比例.text());
    缓存.put("输入框头条播放时长小", ui.输入框头条播放时长小.text());
    缓存.put("输入框头条播放时长大", ui.输入框头条播放时长大.text());
    缓存.put("输入框头条直播播放时长小", ui.输入框头条直播播放时长小.text());
    缓存.put("输入框头条直播播放时长大", ui.输入框头条直播播放时长大.text());
    缓存.put("输入框头条总运行时长", ui.输入框头条总运行时长.text());
    缓存.put("输入框头条评论内容", ui.输入框头条评论内容.text());
    缓存.put("输入框头条评论比例", ui.输入框头条评论比例.text());
    缓存.put("输入框头条浏览推荐时长", ui.输入框头条浏览推荐时长.text());
    缓存.put("输入框头条换标签", ui.输入框头条换标签.text());

    缓存.put("选择框_头条搜索关键词", ui.选择框_头条搜索关键词.isChecked());
    缓存.put("选择框_头条关键循环", ui.选择框_头条关键循环.isChecked());
    缓存.put("选择框_头条关键单次", ui.选择框_头条关键单次.isChecked());
    缓存.put("选择框_头条关键奥迪A4L售价", ui.选择框_头条关键奥迪A4L售价.isChecked());
    缓存.put("选择框_头条关键奥迪A6L售价", ui.选择框_头条关键奥迪A6L售价.isChecked());
    缓存.put("选择框_头条关键游玩攻略", ui.选择框_头条关键游玩攻略.isChecked());
    缓存.put("选择框_头条关键旅游景点攻略", ui.选择框_头条关键旅游景点攻略.isChecked());

    缓存.put("选择框_头条关键爱聊交友", ui.选择框_头条关键爱聊交友.isChecked());

    缓存.put("选择框_头条关键冰箱销售排名", ui.选择框_头条关键冰箱销售排名.isChecked());
    缓存.put("选择框_头条关键电视销售排名", ui.选择框_头条关键电视销售排名.isChecked());
    缓存.put("选择框_头条关键交友软件排行", ui.选择框_头条关键交友软件排行.isChecked());
    缓存.put("选择框_头条关键交友软件推荐", ui.选择框_头条关键交友软件推荐.isChecked());
    缓存.put("选择框_头条关键面面交友", ui.选择框_头条关键面面交友.isChecked());

    缓存.put("选择框_头条评论", ui.选择框_头条评论.isChecked());
    缓存.put("选择框_头条关注", ui.选择框_头条关注.isChecked());
    缓存.put("选择框_头条点赞", ui.选择框_头条点赞.isChecked());
    缓存.put("选择框_头条直播", ui.选择框_头条直播.isChecked());
    缓存.put("选择框_头条综合", ui.选择框_头条综合.isChecked());
    //------------头条------------------
    缓存.put("输入框百度关键词内容", ui.输入框百度关键词内容.text());
    缓存.put("输入框百度播放时长小", ui.输入框百度播放时长小.text());
    缓存.put("输入框百度播放时长大", ui.输入框百度播放时长大.text());
    缓存.put("输入框百度总运行时长", ui.输入框百度总运行时长.text());
    缓存.put("输入框百度浏览推荐时长", ui.输入框百度浏览推荐时长.text());
    缓存.put("输入框百度换标签", ui.输入框百度换标签.text());
    //百度---------------------------------------------------------
    缓存.put("输入框QQ浏览器关键词内容", ui.输入框QQ浏览器关键词内容.text());
    缓存.put("输入框QQ浏览器播放时长小", ui.输入框QQ浏览器播放时长小.text());
    缓存.put("输入框QQ浏览器播放时长大", ui.输入框QQ浏览器播放时长大.text());
    缓存.put("输入框QQ浏览器总运行时长", ui.输入框QQ浏览器总运行时长.text());
    缓存.put("输入框QQ浏览器浏览推荐时长", ui.输入框QQ浏览器浏览推荐时长.text());
    缓存.put("输入框QQ浏览器换标签", ui.输入框QQ浏览器换标签.text());
    //QQ浏览器---------------------------------------------------------
    缓存.put("输入框懂车帝关键词内容", ui.输入框懂车帝关键词内容.text());
    缓存.put("输入框懂车帝关注比例", ui.输入框懂车帝关注比例.text());
    缓存.put("输入框懂车帝点赞比例", ui.输入框懂车帝点赞比例.text());
    缓存.put("输入框懂车帝播放时长小", ui.输入框懂车帝播放时长小.text());
    缓存.put("输入框懂车帝播放时长大", ui.输入框懂车帝播放时长大.text());
    缓存.put("输入框懂车帝直播播放时长小", ui.输入框懂车帝直播播放时长小.text());
    缓存.put("输入框懂车帝直播播放时长大", ui.输入框懂车帝直播播放时长大.text());
    缓存.put("输入框懂车帝收藏比例", ui.输入框懂车帝收藏比例.text());
    缓存.put("输入框懂车帝总运行时长", ui.输入框懂车帝总运行时长.text());
    缓存.put("输入框懂车帝评论比例", ui.输入框懂车帝评论比例.text());
    缓存.put("输入框懂车帝评论内容", ui.输入框懂车帝评论内容.text());
    缓存.put("输入框懂车帝浏览推荐时长", ui.输入框懂车帝浏览推荐时长.text());
    缓存.put("输入框懂车帝换标签", ui.输入框懂车帝换标签.text());
    缓存.put("选择框_懂车帝关注", ui.选择框_懂车帝关注.isChecked());
    缓存.put("选择框_懂车帝点赞", ui.选择框_懂车帝点赞.isChecked());
    缓存.put("选择框_懂车帝评论", ui.选择框_懂车帝评论.isChecked());
    缓存.put("选择框_懂车帝收藏", ui.选择框_懂车帝收藏.isChecked());
    缓存.put("选择框_懂车帝视频", ui.选择框_懂车帝视频.isChecked());
    缓存.put("选择框_懂车帝小视频", ui.选择框_懂车帝小视频.isChecked());
    缓存.put("选择框_懂车帝口碑", ui.选择框_懂车帝口碑.isChecked());
    //----------------懂车帝---------------
    缓存.put("选择框_淘宝收藏", ui.选择框_淘宝收藏.isChecked());
    缓存.put("输入框淘宝关键词内容", ui.输入框淘宝关键词内容.text());
    缓存.put("输入框淘宝播放时长小", ui.输入框淘宝播放时长小.text());
    缓存.put("输入框淘宝播放时长大", ui.输入框淘宝播放时长大.text());
    缓存.put("输入框淘宝总运行时长", ui.输入框淘宝总运行时长.text());
    缓存.put("输入框淘宝收藏比例", ui.输入框淘宝收藏比例.text());
    缓存.put("输入框淘宝换标签", ui.输入框淘宝换标签.text());
    //淘宝---------------------------------------------------------
    缓存.put("选择框_苏宁易购收藏", ui.选择框_苏宁易购收藏.isChecked());
    缓存.put("输入框苏宁易购关键词内容", ui.输入框苏宁易购关键词内容.text());
    缓存.put("输入框苏宁易购播放时长小", ui.输入框苏宁易购播放时长小.text());
    缓存.put("输入框苏宁易购播放时长大", ui.输入框苏宁易购播放时长大.text());
    缓存.put("输入框苏宁易购总运行时长", ui.输入框苏宁易购总运行时长.text());
    缓存.put("输入框苏宁易购收藏比例", ui.输入框苏宁易购收藏比例.text());
    缓存.put("输入框苏宁易购换标签", ui.输入框苏宁易购换标签.text());
    缓存.put("选择框_苏宁易购搜索关键词", ui.选择框_苏宁易购搜索关键词.isChecked());
    缓存.put("选择框_苏宁易购关键循环", ui.选择框_苏宁易购关键循环.isChecked());
    缓存.put("选择框_苏宁易购关键单次", ui.选择框_苏宁易购关键单次.isChecked());
    缓存.put("选择框_苏宁易购关键小米曲屏电视", ui.选择框_苏宁易购关键小米曲屏电视.isChecked());
    缓存.put("选择框_苏宁易购关键美的电饭煲", ui.选择框_苏宁易购关键美的电饭煲.isChecked());
    缓存.put("选择框_苏宁易购关键美的电磁炉", ui.选择框_苏宁易购关键美的电磁炉.isChecked());
    缓存.put("选择框_苏宁易购关键西门子冰箱", ui.选择框_苏宁易购关键西门子冰箱.isChecked());

    缓存.put("选择框_苏宁易购关键海尔双开门冰箱", ui.选择框_苏宁易购关键海尔双开门冰箱.isChecked());
    缓存.put("选择框_苏宁易购关键高压锅", ui.选择框_苏宁易购关键高压锅.isChecked());
    //苏宁易购---------------------------------------------------------
    缓存.put("选择框_手机天猫收藏", ui.选择框_手机天猫收藏.isChecked());
    缓存.put("输入框手机天猫关键词内容", ui.输入框手机天猫关键词内容.text());
    缓存.put("输入框手机天猫播放时长小", ui.输入框手机天猫播放时长小.text());
    缓存.put("输入框手机天猫播放时长大", ui.输入框手机天猫播放时长大.text());
    缓存.put("输入框手机天猫总运行时长", ui.输入框手机天猫总运行时长.text());
    缓存.put("输入框手机天猫收藏比例", ui.输入框手机天猫收藏比例.text());
    缓存.put("输入框手机天猫换标签", ui.输入框手机天猫换标签.text());
    //手机天猫---------------------------------------------------------

    缓存.put("选择框_腾讯新搜索咨询", ui.选择框_腾讯新搜索咨询.isChecked());
    缓存.put("选择框_腾讯新搜索视频", ui.选择框_腾讯新搜索视频.isChecked());
    缓存.put("选择框_腾讯新闻点赞", ui.选择框_腾讯新闻点赞.isChecked());
    缓存.put("选择框_腾讯新闻", ui.选择框_腾讯新闻.isChecked());
    缓存.put("选择框_腾讯新闻浏览要闻", ui.选择框_腾讯新闻浏览要闻.isChecked());
    缓存.put("选择框_腾讯新闻浏览视频", ui.选择框_腾讯新闻浏览视频.isChecked());
    缓存.put("选择框_腾讯新闻只浏览视频", ui.选择框_腾讯新闻只浏览视频.isChecked());
    缓存.put("选择框_腾讯新闻只浏览推荐要闻", ui.选择框_腾讯新闻只浏览推荐要闻.isChecked());

    缓存.put("输入框腾讯新闻点赞比例", ui.输入框腾讯新闻点赞比例.text());
    缓存.put("输入框腾讯新闻浏览视频时长", ui.输入框腾讯新闻浏览视频时长.text());
    缓存.put("输入框腾讯新闻关键词内容", ui.输入框腾讯新闻关键词内容.text());
    缓存.put("输入框腾讯新闻播放时长小", ui.输入框腾讯新闻播放时长小.text());
    缓存.put("输入框腾讯新闻播放时长大", ui.输入框腾讯新闻播放时长大.text());
    缓存.put("输入框腾讯新闻总运行时长", ui.输入框腾讯新闻总运行时长.text());
    缓存.put("输入框腾讯新闻浏览推荐时长", ui.输入框腾讯新闻浏览推荐时长.text());
    缓存.put("输入框腾讯新闻换标签", ui.输入框腾讯新闻换标签.text());
    //腾讯新闻---------------------------------------------------------
    // 缓存.put("输入框换号文本", ui.输入框换号文本.text());


});

function 启动保存() {
    //程序开始运行之前判断无障碍服务
    if (auto.service == null) {
        toast("左上角点击[三] 请先开启无障碍服务！");
        return;
    } else {
        main();
    }

}

function main() {
    // 这里写脚本的主逻辑

    if (浮窗状态 == false) {
        home();
        threads.start(开启脚本)
    } else {
        threads.start(function () {
            home();
            if (浮窗开过了 == false) {
                floatyControlThread = threads.start(floatyControlInit);
                threads.start(function () {
                    isAndroid7 = whetherAndroid7()
                    floatyLogInit(6, 0, device.height * 0.6, true)
                    device.keepScreenOn(3600 * 24 * 1000)
                    requestScreenCaptureAuto()
                })

                浮窗开过了 = true

            }

        });
    }
}

function requestScreenCaptureAuto() {
    try {
        sleep(200)
        let _req_result = false;
        let autoThread = threads.start(function () {
            for (let i = 0; i < 20; i++) {
                let rememberNode = id('com.android.systemui:id/remember').findOnce()
                if (rememberNode) click(rememberNode.bounds().left + 20, rememberNode.bounds().centerY()) && sleep(500)
                if (click('立即开始') || click('START NOW') || click('允许')) return true;
                sleep(300)
            }
        })
        let _thread_monitor = threads.start(function () {
            let _check_time = 2000;
            let _check_interval = 500;
            while (!_req_result && _check_time >= 0) {
                sleep(_check_interval);
                _check_time -= _check_interval;
            }
            autoThread.interrupt();
            log("截图权限申请结果: " + _req_result)
        })
        sleep(100);
        _req_result = images.requestScreenCapture();
        sleep(300);
        _thread_monitor.join(2400);
        _thread_monitor.interrupt();
        return _req_result;
    } catch (error) {
        log('[ERROR]requestScreenCaptureAuto', error.message + '\n\r' + error.stack);
    }
}

function whetherAndroid7() {
    try {
        if (device.sdkInt < 24) {
            ra = new RootAutomator();
            return false
        } else return true;
    } catch (error) {
        log('[Error]whetherAndroid7', error.message + '\n\r' + error.stack);
        return false
    }
}

function 开启脚本() {
    sleep(2000)
    whetherRoot()
    if (是否运行过 == false) {
        if (浮窗状态 == false) {
            let autoThread = threads.start(function () {
                for (let i = 0; i < 10; i++) {
                    if (awcontrol(/立即开始/, 0) || awcontrol(/允许/, 0) || awcontrol(/START NOW/, 0) || aw找文字节点("立即开始", 0, 0, false)) {
                        break
                    }
                    sleep(500)
                }
            })
            if (!requestScreenCapture()) {
                toast("请求截图失败");
                sleep(2000)
                exit();
            }
            floatyLogInit(6, 0, device.height * 0.6, true)
            // } else {
            //     toastLog('[隐藏日志]');
            //     try { floatyLogHide() } catch (error) { }
        }
        threads.start(function isKeyDown() {
            //监听音量下键是否按下，退出脚本
            threads.start(function () {
                events.setKeyInterceptionEnabled("volume_down", true);
                //监听按键
                events.observeKey();
                events.onKeyDown("volume_down", function (event) {
                    toast("已关闭脚本！");
                    engines.myEngine().forceStop();
                });
            });
        });
        是否运行过 = true


    }
    var state = true, statey = true//
    var 缓存 = storages.create("输入框1")
    var xsx = 缓存.get("激活码")
    log(xsx)

    log("你好:" + 缓存.get("输入框快手换标签"))

    // floatySetInfo([缓存.get("输入框设备编号")])//置顶显示
    登录验证(xsx)
    if (缓存.get("选择框_抖音")) {
        抖音方案程序()
        关闭其他应用()
    }
    if (缓存.get("选择框_快手")) {
        快手方案程序()
        关闭其他应用()
    }
    if (缓存.get("选择框_头条")) {
        头条方案程序()
        关闭其他应用()
    }
    if (缓存.get("选择框_百度")) {
        百度方案程序()
        关闭其他应用()
    }
    if (缓存.get("选择框_QQ浏览器")) {
        QQ浏览器方案程序()
        关闭其他应用()
    }
    if (缓存.get("选择框_懂车帝")) {
        懂车帝方案程序()
        关闭其他应用()
    }
    if (缓存.get("选择框_淘宝")) {
        淘宝方案程序()
        关闭其他应用()
    }
    if (缓存.get("选择框_苏宁易购")) {
        苏宁易购方案程序()
        关闭其他应用()
    }
    if (缓存.get("选择框_手机天猫")) {
        手机天猫方案程序()
        关闭其他应用()
    }
    if (缓存.get("选择框_腾讯新闻")) {
        腾讯新闻方案程序()
        关闭其他应用()
    }

    // if (xsx == "w250" || xsx == "aw35") {

    // } else {
    //     alert("内测公告", "内侧中,仅限制定用户能使用,稍后将开发")
    // }
    // if (缓存.get("选择框_运行结束自动关闭后台")) {
    //     关闭其他应用()
    // }
    home()
    sleep(2000)
    floatyLog("-全部任务运行完毕-")
}


function 腾讯新闻方案程序() {
    floatySetInfo(["--腾讯新闻搜索--"])//置顶显示
    var 打开pp的名字 = "腾讯新闻"
    aw打开app(打开pp的名字)
    sleep(8000)
    返回腾讯新闻首页()
    sleep(2000)
    try {
        var 缓存 = storages.create("输入框1")
        var 关键词内容 = 缓存.get("输入框腾讯新闻关键词内容")
        var 时间小 = 缓存.get("输入框腾讯新闻播放时长小") * 1
        var 时间大 = 缓存.get("输入框腾讯新闻播放时长大") * 1
        var 总时长 = 缓存.get("输入框腾讯新闻总运行时长") * 1
        var 浏览推荐时长 = 缓存.get("输入框腾讯新闻浏览推荐时长") * 1
        var 浏览视频时长 = 缓存.get("输入框腾讯新闻浏览视频时长") * 1
        var 点赞比例 = 缓存.get("输入框腾讯新闻点赞比例") * 1
        var 换标签时长 = 缓存.get("输入框腾讯新闻换标签") * 60
    } catch (error) {
        alert(打开pp的名字, "脚本时间参数务必填写完整");
        exit()
    }

    log("换标签时长:" + 换标签时长)
    var 先推荐 = true
    var 先视频 = true
    if (缓存.get("选择框_腾讯新闻浏览要闻") == false) {
        先推荐 = false
    }
    if (缓存.get("选择框_腾讯新闻浏览视频") == false) {
        先视频 = false
    }
    var 首次换标签 = true
    aw定时判断("标签")
    aw定时判断("总运行时长")
    aw定时判断("推荐运行")
    aw定时判断("视频运行")
    aw定时判断("识别")
    while (true) {  //调节循环
        var 点文字没 = false
        if (aw定时判断("总运行时长", 总时长 * 60)) {
            return false
        }
        if (先推荐 && awcontrol(/精选/, 0)) {
            sleep(4200)//等待
        }
        var 什么都识别不到 = false
        if (awcontrol(/暂时不要/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/暂不使用|暂不更新/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/开启青少年模式|长按评论可操作复制.*/, 1)) {
            back()
            sleep(2200)//等待
        } else if (awcontrol(/以后再说|我知道了/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/关闭应用|确定/, 0)) {
            sleep(4200)//等待

        } else if (awcontrol(/搜索你感兴趣的内容|要闻/, 1)) {
            var 是否换词 = false
            if (先推荐 || 先视频) {
                if (awcontrol(/\d+评/, 0)) {
                    sleep(4000)
                } else {
                    var 水机点 = aw随机(h * 0.3, h * 0.8)
                    全能点击(w * 0.4, 水机点)
                    sleep(8000)

                }
                点文字没 = true
            }
            if (先推荐 && aw定时判断("推荐运行", 浏览推荐时长 * 60)) {
                先推荐 = false
                返回腾讯新闻首页()
                sleep(2000)
                aw定时判断("视频运行")
                if (缓存.get("选择框_腾讯新闻只浏览推荐要闻")) {
                    return
                }
                awcontrol(/视频/, 0) && sleep(2000)
                floatyLog("-视频-")
            } else if (先推荐 == false && 先视频 && aw定时判断("视频运行", 浏览视频时长)) {
                返回腾讯新闻首页()
                sleep(2000)
                if (缓存.get("选择框_腾讯新闻只浏览视频")) {
                    return
                }
                先视频 = false
                是否换词 = true
            } else if (先推荐 == false && 先视频 == false && aw定时判断("标签", 换标签时长)) {
                返回腾讯新闻首页()
                sleep(2000)
                aw定时判断("标签")
                是否换词 = true
            } else if (首次换标签 && 先推荐 == false && 先视频 == false) {
                首次换标签 = false
                返回腾讯新闻首页()
                sleep(2000)
                aw定时判断("标签")
                是否换词 = true
            }
            if (是否换词) {
                floatyLog("-换词-")
                awcontrol("com.tencent.news:id/tv_left_curr", 0, "id") && sleep(4200)//等待
                var 剪贴板设置内容 = 输出话术(关键词内容)
                aw输入(剪贴板设置内容);//设置剪贴板
                sleep(2200)//等待
                awcontrol(/搜索/, 0, "desc") && sleep(4000)
                if (缓存.get("选择框_腾讯新搜索视频")) {
                    awcontrol(/视频.*/, 0, "desc") && sleep(4000)
                } else {
                    awcontrol(/咨询.*/, 0, "desc") && sleep(4000)
                }
                aw定时判断("标签")
            }
            if (先推荐 == false && 先视频 == false) {
                if (awcontrol(/\d+评/, 0)) {
                    sleep(8000)
                } else {
                    var 水机点4 = aw随机(h * 0.3, h * 0.8)
                    全能点击(w * 0.4, 水机点4)
                    sleep(8000)
                }
                点文字没 = true
            }
        } else if (awcontrol(/搜索/, 1, "desc")) {
            if (aw定时判断("标签", 换标签时长)) {
                返回腾讯新闻首页()
                sleep(2000)
                aw定时判断("标签")
            } else {
                var 水机点4 = aw随机(h * 0.3, h * 0.8)
                全能点击(w * 0.4, 水机点4)
                sleep(8000)
                点文字没 = true
            }
        } else if (aw找文字节点(打开pp的名字, 0)) {
            aw打开app(打开pp的名字)
            sleep(4200)//等待//
        } else if (awcontrol(/允许|始终允许/, 0)) {
            sleep(2000)
        } else if (aw找点("以后再说", 0, 0.2)) {
            sleep(2000)
        } else {
            什么都识别不到 = true
            sleep(300)
        }
        if (点文字没) {
            var 当前随机时间 = aw随机(时间小, 时间大)
            floatyLog("-当前文章随机:" + 当前随机时间 + "秒-")
            aw定时判断("文章")
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(2000)
            if (awcontrol("com.tencent.news:id/icon_placeholder", 1, "id")) {
                awcontrol("com.tencent.news:id/video_play", 0, "id")

                sleep(1000 * 当前随机时间)
                if (缓存.get("选择框_腾讯新闻点赞") && aw随机(1, 100) <= 点赞比例) {
                    awcontrol("com.tencent.news:id/icon_placeholder", 0, 1, "id")
                    sleep(1200)//等待
                }
                全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                sleep(aw随机(1000, 6000))
            } else if (awcontrol(/更多推荐/, 1)) {
                sleep(1000 * 当前随机时间)
            } else {
                for (let index = 0; index < 50; index++) {
                    全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                    sleep(aw随机(1000, 6000))
                    全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                    sleep(aw随机(1000, 6000))
                    if (aw定时判断("文章", 当前随机时间)) {
                        if (缓存.get("选择框_腾讯新闻点赞") && aw随机(1, 100) <= 点赞比例) {
                            awcontrol(/\d+赞/, 0, "desc")
                            sleep(1200)//等待
                        }
                        break
                    }

                }
            }
            back()
            sleep(2000)
            launchApp(打开pp的名字)
            sleep(4200)//等待//
            返回腾讯新闻搜索()
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.3, aw随机(800, 1200))
            sleep(4200)//等待
        }

        if (什么都识别不到 && aw定时判断("识别", 20)) {
            back()
            sleep(3000)
            aw定时判断("识别")
        } else if (什么都识别不到 == false) {
            aw定时判断("识别")
        }


    }
}
function 返回腾讯新闻搜索() {
    for (let index = 0; index < 6; index++) {
        if (awcontrol(/已选中综合/, 1, 2000, "desc")) {
            return true
        } else if (awcontrol(/搜索你感兴趣的内容|要闻/, 1)) {
            return true
        } else {
            back()
            sleep(2000)
        }

    }
}

function 返回腾讯新闻首页() {
    for (let index = 0; index < 6; index++) {
        if (awcontrol(/搜索你感兴趣的内容|要闻/, 1, 2000)) {
            return true
        } else {
            back()
            sleep(2000)
        }

    }
}

function 手机天猫方案程序() {
    floatySetInfo(["--手机天猫搜索--"])//置顶显示
    var 打开pp的名字 = "手机天猫"
    aw打开app(打开pp的名字)
    sleep(8000)
    返回手机天猫首页()
    关闭其他应用()
    aw打开app(打开pp的名字)
    sleep(8000)
    返回手机天猫首页()
    sleep(2000)
    try {
        var 缓存 = storages.create("输入框1")
        var 关键词内容 = 缓存.get("输入框手机天猫关键词内容")
        var 时间小 = 缓存.get("输入框手机天猫播放时长小") * 1
        var 时间大 = 缓存.get("输入框手机天猫播放时长大") * 1
        var 总时长 = 缓存.get("输入框手机天猫总运行时长") * 1
        var 收藏比例 = 缓存.get("输入框手机天猫收藏比例") * 1
        var 换标签时长 = 缓存.get("输入框手机天猫换标签") * 60
    } catch (error) {
        alert(打开pp的名字, "脚本时间参数务必填写完整");
        exit()
    }

    log("换标签时长:" + 换标签时长)
    var 先推荐 = true

    aw定时判断("标签")
    aw定时判断("总运行时长")
    aw定时判断("推荐运行")
    aw定时判断("识别")
    while (true) {  //调节循环
        var 点文字没 = false
        if (aw定时判断("总运行时长", 总时长 * 60)) {
            return false
        }
        var 什么都识别不到 = false
        if (awcontrol(/暂时不要/, 0)) {
            sleep(1200)//等待

        } else if (awcontrol(/以后再说|我知道了/, 0)) {
            sleep(1200)//等待

        } else if (awcontrol(/关闭应用|确定/, 0)) {
            sleep(4200)//等待
            // awcontrol(/资讯/, 1) && awcontrol(/资讯/, 5).selected()
        } else if (awcontrol(/关闭|浮层关闭按钮/, 0, "desc")) {
            sleep(3000)
        } else if (awcontrol(/淘宝账户快捷.*/, 1)) {
            back()
            sleep(3000)
        } else if (awcontrol(/加入购物车/, 1)) {
            var 时间 = awcontrol("com.tmall.wireless:id/new_gallery_text_indicator", 3, "id")
            if (时间) {
                var 分割后 = 时间.split("/")
                if (isNaN(分割后[1]) == false) {
                    floatyLog("-图片:" + 分割后[1] + "-")
                    for (let index = 1; index < 分割后[1] * 1; index++) {
                        全能滑动(w * 0.9, h * 0.3, w * 0.1, h * 0.3, 700)
                        sleep(aw随机(2200, 5000))
                    }
                }
            }
            if (缓存.get("选择框_手机天猫收藏") && aw随机(1, 100) <= 收藏比例) {
                awcontrol(/收藏/, 0) && sleep(1200)//等待
            }
            //下翻查看
            var 当前随机时间 = aw随机(时间小, 时间大)
            floatyLog("-当前商品随机:" + 当前随机时间 + "秒-")
            aw定时判断("商品")
            var 点看评论 = true
            for (let index = 0; index < 50; index++) {
                全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                sleep(aw随机(1000, 6000))
                if (点看评论 && awcontrol(/.*条评论/, 0)) {
                    点看评论 = false
                    sleep(aw随机(1000, 6000))
                }
                if (aw定时判断("商品", 当前随机时间)) {
                    break
                }
            }

            for (let index = 0; index < 6; index++) {
                if (awcontrol("com.tmall.wireless:id/refactor_tms_prefilter_item_title", 1, 2000, "id")) {
                    break
                } else if (awcontrol(/允许|始终允许|取消/, 0)) {
                    sleep(2000)
                } else {
                    back()
                    sleep(2000)
                }
            }
            if (aw定时判断("标签", 换标签时长)) {
                返回手机天猫首页()
                sleep(2000)
                aw定时判断("标签")

            }
        } else if (awcontrol("com.tmall.wireless:id/refactor_tms_prefilter_item_title", 1, "id")) {
            sleep(2200)
            for (let index = 0; index < aw随机(1, 3); index++) {
                全能滑动(w * 0.8, h * 0.7, w * 0.8, h * 0.1, aw随机(800, 1200))
                sleep(2200)
            }
            awcontrol(/月销.*笔/, 0, aw随机(0, 3)) && sleep(3200)

        } else if (awcontrol(/搜索发现/, 1)) {
            floatyLog("搜索栏")
            sleep(1500)
            if (awcontrol(/关闭按钮/, 0, "desc")) {
                sleep(3000)
            }
            aw输入(输出话术(关键词内容))
            sleep(1000)
            if (awcontrol(/搜索/, 0)) {
                sleep(7000)
            }
            aw定时判断("标签")
        } else if (awcontrol(/我/, 1)) {
            var 搜索位置 = awcontrol(/搜索/, 2)
            if (搜索位置) {
                全能点击(w * 0.5, 搜索位置[1])
                sleep(2000)
            }

        } else if (aw找文字节点(打开pp的名字, 0)) {
            aw打开app(打开pp的名字)
            sleep(4200)//等待//

        } else if (awcontrol(/允许|始终允许/, 0)) {
            sleep(2000)

        } else {
            什么都识别不到 = true
            sleep(300)
        }

        if (什么都识别不到 && aw定时判断("识别", 20)) {
            back()
            sleep(3000)
            aw定时判断("识别")
        } else if (什么都识别不到 == false) {
            aw定时判断("识别")
        }


    }
}
function 返回手机天猫首页() {
    for (let index = 0; index < 6; index++) {
        if (awcontrol(/我/, 1, 2000)) {
            return true
        } else if (awcontrol(/关闭|浮层关闭按钮/, 0, "desc")) {
            sleep(2000)
        } else if (awcontrol(/允许|始终允许|取消/, 0)) {
            sleep(2000)
        } else {
            back()
            sleep(2000)
        }

    }
}

function 苏宁易购方案程序() {
    floatySetInfo(["--苏宁易购搜索--"])//置顶显示
    var 打开pp的名字 = "苏宁易购"
    aw打开app(打开pp的名字)
    sleep(8000)
    返回苏宁易购首页()
    sleep(2000)
    try {
        var 缓存 = storages.create("输入框1")
        var 关键词内容 = 缓存.get("输入框苏宁易购关键词内容")
        var 时间小 = 缓存.get("输入框苏宁易购播放时长小") * 1
        var 时间大 = 缓存.get("输入框苏宁易购播放时长大") * 1
        var 总时长 = 缓存.get("输入框苏宁易购总运行时长") * 1
        var 收藏比例 = 缓存.get("输入框苏宁易购收藏比例") * 1
        var 换标签时长 = 缓存.get("输入框苏宁易购换标签") * 60
    } catch (error) {
        alert(打开pp的名字, "脚本时间参数务必填写完整");
        exit()
    }
    var 系统关键词序号 = 0
    var 系统内部关键词 = []
    if (缓存.get("选择框_苏宁易购关键小米曲屏电视")) {
        系统内部关键词.push("小米曲屏电视")
    }
    if (缓存.get("选择框_苏宁易购关键美的电饭煲")) {
        系统内部关键词.push("美的电饭煲")
    }
    if (缓存.get("选择框_苏宁易购关键美的电磁炉")) {
        系统内部关键词.push("美的电磁炉")
    }
    if (缓存.get("选择框_苏宁易购关键西门子冰箱")) {
        系统内部关键词.push("西门子冰箱")
    }
    if (缓存.get("选择框_苏宁易购关键海尔双开门冰箱")) {
        系统内部关键词.push("海尔双开门冰箱")
    }
    if (缓存.get("选择框_苏宁易购关键高压锅")) {
        系统内部关键词.push("高压锅")
    }



    log("换标签时长:" + 换标签时长)
    var 先推荐 = true

    aw定时判断("标签")
    aw定时判断("总运行时长")
    aw定时判断("推荐运行")
    aw定时判断("识别")
    while (true) {  //调节循环
        var 点文字没 = false
        if (aw定时判断("总运行时长", 总时长 * 60)) {
            return false
        }
        var 什么都识别不到 = false
        if (awcontrol(/暂时不要/, 0)) {
            sleep(1200)//等待

        } else if (awcontrol(/以后再说|我知道了/, 0)) {
            sleep(1200)//等待

        } else if (awcontrol(/关闭应用|确定/, 0)) {
            sleep(4200)//等待
            // awcontrol(/资讯/, 1) && awcontrol(/资讯/, 5).selected()
        } else if (awcontrol(/加入购物车/, 1)) {
            var 时间 = awcontrol("com.suning.mobile.ebuy:id/tv_commdoity_content_pager", 3, "id")
            if (时间) {
                var 分割后 = 时间.split("/")
                if (isNaN(分割后[1]) == false) {
                    floatyLog("-图片:" + 分割后[1] + "-")
                    for (let index = 1; index < 分割后[1] * 1; index++) {
                        全能滑动(w * 0.9, h * 0.3, w * 0.1, h * 0.3, 700)
                        sleep(aw随机(2200, 5000))
                    }
                }

            }
            if (缓存.get("选择框_苏宁易购收藏") && aw随机(1, 100) <= 收藏比例) {
                awcontrol("com.suning.mobile.ebuy:id/iv_commodity_ord_farvor", 0, "id") && sleep(1200)//等待
            }
            //下翻查看
            var 当前随机时间 = aw随机(时间小, 时间大)
            floatyLog("-当前商品随机:" + 当前随机时间 + "秒-")
            aw定时判断("商品")
            var 点看评论 = true
            for (let index = 0; index < 50; index++) {
                全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                sleep(aw随机(1000, 6000))
                if (点看评论 && awcontrol(/查看全部/, 0)) {
                    点看评论 = false
                    sleep(aw随机(1000, 6000))
                }
                if (aw定时判断("商品", 当前随机时间)) {
                    break
                }
            }

            for (let index = 0; index < 6; index++) {
                if (awcontrol(/苏宁服务/, 1, 2000)) {
                    break
                } else if (awcontrol(/允许|始终允许|取消/, 0)) {
                    sleep(2000)
                } else {
                    back()
                    sleep(2000)
                }
            }
            if (aw定时判断("标签", 换标签时长)) {
                返回苏宁易购首页()
                sleep(2000)
                aw定时判断("标签")

            }
        } else if (awcontrol(/苏宁服务/, 1)) {
            sleep(2200)
            for (let index = 0; index < aw随机(1, 3); index++) {
                全能滑动(w * 0.8, h * 0.7, w * 0.8, h * 0.1, aw随机(800, 1200))
                sleep(2200)
            }
            awcontrol(/进店/, "+0,-150", aw随机(0, 3)) && sleep(3200)

        } else if (awcontrol("com.suning.mobile.ebuy:id/home_fragment_search_view_flipper", 0, "id")) {
            floatyLog("搜索栏")
            sleep(1500)
            if (awcontrol(/关闭按钮/, 0, "desc")) {
                sleep(3000)
            }
            awcontrol("com.suning.mobile.ebuy:id/home_fragment_search_view_flipper", 0, "id") && sleep(1000)
            if (缓存.get("选择框_苏宁易购搜索关键词")) {
                aw输入(输出话术(关键词内容))
            } else {
                if (系统内部关键词[系统关键词序号]) {
                    aw输入(系统内部关键词[系统关键词序号])
                    系统关键词序号 = 系统关键词序号 + 1
                } else if (缓存.get("选择框_苏宁易购关键单次")) {
                    floatyLog("单次执行")
                    return true
                } else {
                    系统关键词序号 = 0
                }

            }
            sleep(1000)
            if (awcontrol(/搜索/, 0)) {
                sleep(7000)
            }
            aw定时判断("标签")
        } else if (awcontrol("com.suning.mobile.ebuy:id/iv_secret_free_back", 0, "id")) {
            sleep(2000)
        } else if (awcontrol(/关闭/, 0, "desc")) {
            sleep(3000)
        } else if (aw找文字节点(打开pp的名字, 0)) {
            aw打开app(打开pp的名字)
            sleep(4200)//等待//

        } else if (awcontrol(/允许|始终允许/, 0)) {
            sleep(2000)

        } else {
            什么都识别不到 = true
            sleep(300)
        }

        if (什么都识别不到 && aw定时判断("识别", 20)) {
            back()
            sleep(3000)
            aw定时判断("识别")
        } else if (什么都识别不到 == false) {
            aw定时判断("识别")
        }


    }
}
function 返回苏宁易购首页() {
    for (let index = 0; index < 6; index++) {
        if (awcontrol(/我的/, 1, 2000, "desc")) {
            return true
        } else if (awcontrol(/关闭/, 0, "desc")) {
            sleep(2000)
        } else if (awcontrol(/允许|始终允许|取消/, 0)) {
            sleep(2000)
        } else {
            back()
            sleep(2000)
        }

    }
}

function 淘宝方案程序() {
    floatySetInfo(["--淘宝搜索--"])//置顶显示
    var 打开pp的名字 = "淘宝"
    aw打开app(打开pp的名字)
    sleep(8000)
    返回淘宝首页()
    sleep(2000)
    try {
        var 缓存 = storages.create("输入框1")
        var 关键词内容 = 缓存.get("输入框淘宝关键词内容")
        var 时间小 = 缓存.get("输入框淘宝播放时长小") * 1
        var 时间大 = 缓存.get("输入框淘宝播放时长大") * 1
        var 总时长 = 缓存.get("输入框淘宝总运行时长") * 1
        var 收藏比例 = 缓存.get("输入框淘宝收藏比例") * 1
        var 换标签时长 = 缓存.get("输入框淘宝换标签") * 60
    } catch (error) {
        alert(打开pp的名字, "脚本时间参数务必填写完整");
        exit()
    }

    log("换标签时长:" + 换标签时长)
    var 先推荐 = true

    aw定时判断("标签")
    aw定时判断("总运行时长")
    aw定时判断("推荐运行")
    aw定时判断("识别")
    while (true) {  //调节循环
        var 点文字没 = false
        if (aw定时判断("总运行时长", 总时长 * 60)) {
            return false
        }
        var 什么都识别不到 = false
        if (awcontrol(/暂时不要/, 0)) {
            sleep(1200)//等待

        } else if (awcontrol(/以后再说|我知道了/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/关闭应用|确定/, 0)) {
            sleep(4200)//等待
            // awcontrol(/资讯/, 1) && awcontrol(/资讯/, 5).selected()
        } else if (awcontrol(/加入购物车/, 1)) {
            var 时间 = awcontrol("com.taobao.taobao:id/mainpic_text_indicator", 3, "id")
            if (时间) {
                var 分割后 = 时间.split("/")
                if (isNaN(分割后[1]) == false) {
                    floatyLog("-图片:" + 分割后[1] + "-")
                    for (let index = 1; index < 分割后[1] * 1; index++) {
                        全能滑动(w * 0.9, h * 0.3, w * 0.1, h * 0.3, 700)
                        sleep(aw随机(2200, 5000))
                    }
                }

            }
            //下翻查看
            var 当前随机时间 = aw随机(时间小, 时间大)
            floatyLog("-当前商品随机:" + 当前随机时间 + "秒-")
            aw定时判断("商品")
            var 点看评论 = true
            for (let index = 0; index < 50; index++) {
                全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                sleep(aw随机(1000, 6000))
                if (点看评论 && awcontrol(/查看全部/, 0)) {
                    点看评论 = false
                    sleep(aw随机(1000, 6000))
                }
                if (aw定时判断("商品", 当前随机时间)) {
                    break
                }
            }
            if (缓存.get("选择框_淘宝收藏") && aw随机(1, 100) <= 收藏比例) {
                awcontrol(/收藏/, 0) && sleep(1200)//等待
            }
            for (let index = 0; index < 6; index++) {
                if (awcontrol("com.taobao.taobao:id/uik_public_menu_action_icon", 1, 2000, "id") && awcontrol(/加入购物车|评价详情/, 1) == false) {
                    break
                } else if (awcontrol(/允许|始终允许|取消/, 0)) {
                    sleep(2000)
                } else {
                    back()
                    sleep(2000)
                }
            }
            if (aw定时判断("标签", 换标签时长)) {
                返回淘宝首页()
                sleep(2000)
                aw定时判断("标签")

            }


        } else if (awcontrol("com.taobao.taobao:id/uik_public_menu_action_icon", 1, "id")) {
            sleep(2200)
            for (let index = 0; index < aw随机(1, 3); index++) {
                全能滑动(w * 0.8, h * 0.7, w * 0.8, h * 0.1, aw随机(800, 1200))
                sleep(2200)
            }
            var 高位 = awcontrol(/进店/, 2, aw随机(0, 3), "desc")
            if (高位 && 高位[1] >= h * 0.2) {
                全能点击(高位[0], 高位[1] + 150)
                sleep(3200)
            }
        } else if (awcontrol(/搜索栏/, 0, "desc")) {
            floatyLog("搜索栏")
            sleep(1500)
            if (awcontrol(/关闭按钮/, 0, "desc")) {
                sleep(3000)
            }
            awcontrol(/搜索栏/, 0, 1000, "desc") && sleep(1000)
            aw输入(输出话术(关键词内容))
            sleep(1000)
            if (awcontrol(/搜索/, 0, "desc")) {
                sleep(7000)
            }
            aw定时判断("标签")
        } else if (aw找文字节点(打开pp的名字, 0)) {
            aw打开app(打开pp的名字)
            sleep(4200)//等待//

        } else if (awcontrol("com.taobao.taobao:id/update_imageview_cancel_v2", 0, "id")) {
            sleep(2500)
        } else if (awcontrol(/允许|始终允许/, 0)) {
            sleep(2000)
        } else if (awcontrol(/关闭按钮/, 0, "desc")) {
            sleep(3000)
        } else if (aw找点("以后再说", 0, 0.2)) {
            sleep(2000)
        } else {
            什么都识别不到 = true
            sleep(300)
        }

        if (什么都识别不到 && aw定时判断("识别", 20)) {
            back()
            sleep(3000)
            aw定时判断("识别")
        } else if (什么都识别不到 == false) {
            aw定时判断("识别")
        }


    }
}
function 返回淘宝首页() {
    for (let index = 0; index < 6; index++) {
        if (awcontrol(/搜索栏/, 1, 2000, "desc") || awcontrol(/我的淘宝/, 1, "desc")) {
            return true
        } else if (awcontrol(/允许|始终允许|取消/, 0)) {
            sleep(2000)
        } else {
            back()
            sleep(2000)
        }

    }
}

function 懂车帝方案程序() {
    floatySetInfo(["--懂车帝搜索--"])//置顶显示
    var 打开pp的名字 = "懂车帝"
    aw打开app(打开pp的名字)
    sleep(8000)
    返回懂车帝首页()
    sleep(2000)
    try {
        var 缓存 = storages.create("输入框1")
        var 关键词内容 = 缓存.get("输入框懂车帝关键词内容")
        var 点赞比例 = 缓存.get("输入框懂车帝点赞比例") * 1
        var 关注比例 = 缓存.get("输入框懂车帝关注比例") * 1
        // var 购物比例 = 缓存.get("输入框懂车帝收藏比例") * 1
        var 评论比例 = 缓存.get("输入框懂车帝评论比例") * 1
        var 收藏比例 = 缓存.get("输入框懂车帝收藏比例") * 1
        var 时间小 = 缓存.get("输入框懂车帝播放时长小") * 1
        var 时间大 = 缓存.get("输入框懂车帝播放时长大") * 1
        var 直播时间小 = 缓存.get("输入框懂车帝直播播放时长小") * 1
        var 直播时间大 = 缓存.get("输入框懂车帝直播播放时长大") * 1
        var 总时长 = 缓存.get("输入框懂车帝总运行时长") * 1
        var 浏览推荐时长 = 缓存.get("输入框懂车帝浏览推荐时长") * 1
        var 换标签时长 = 缓存.get("输入框懂车帝换标签") * 60
    } catch (error) {
        alert(打开pp的名字, "脚本时间参数务必填写完整");
        exit()
    }
    var 先推荐 = true
    aw定时判断("标签")
    aw定时判断("总运行时长")
    aw定时判断("推荐运行")
    aw定时判断("识别")
    while (true) {  //调节循环
        if (先推荐 == false && aw定时判断("标签", 换标签时长)) {
            返回懂车帝首页()
            sleep(2000)
            aw定时判断("标签")
        }
        if (先推荐 && aw定时判断("推荐运行", 浏览推荐时长 * 60)) {
            先推荐 = false
            sleep(2000)
        }
        if (aw定时判断("总运行时长", 总时长 * 60)) {
            return false
        }
        var 什么都识别不到 = false
        if (awcontrol(/暂时不要/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/暂不使用/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/开启青少年模式|长按评论可操作复制.*/, 1)) {
            back()
            sleep(2200)//等待
        } else if (awcontrol(/以后再说|我知道了/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/关闭应用|确定/, 0)) {
            sleep(4200)//等待
        } else if (先推荐 && awcontrol(/推荐/, 1)) {
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(4200)//等待
            var 水机点 = aw随机(h * 0.3, h * 0.8)
            全能点击(w * 0.8, 水机点)
            sleep(8000)
        } else if (先推荐 == false && awcontrol(/小视频/, 1)) {
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(4200)//等待
            var 水机点 = aw随机(h * 0.3, h * 0.8)
            全能点击(w * 0.4, 水机点)
            sleep(8000)

        } else if (awcontrol(/说点什么.*/, 1)) {
            var 当前随机时间 = aw随机(时间小, 时间大)
            floatyLog("-当前视频随机:" + 当前随机时间 + "秒-")
            sleep(当前随机时间 * 1000)
            var 位置说点 = awcontrol(/说点什么.*/, 2)
            if (位置说点 && 缓存.get("选择框_懂车帝点赞") && aw随机(1, 100) <= 点赞比例) {
                全能点击(w * 0.62, 位置说点[1])
                sleep(1200)//等待
            }
            if (位置说点 && 缓存.get("选择框_懂车帝收藏") && aw随机(1, 100) <= 收藏比例) {
                全能点击(w * 0.74, 位置说点[1])
                sleep(1200)//等待
            }
            if (位置说点 && 缓存.get("选择框_懂车帝关注") && aw随机(1, 100) <= 关注比例) {
                awcontrol(/关注/, 0) && sleep(1200)//等待
                if (awcontrol(/说点什么.*/, 1, 2000) == false) {
                    back()
                    sleep(2000)
                }
            }
            if (位置说点 && 缓存.get("选择框_懂车帝评论") && aw随机(1, 100) <= 评论比例) {
                // awcontrol(/评论.*按钮/, 0, "desc") && sleep(1200)//等待
                awcontrol(/说点什么.*/, 0) && sleep(3200)//等待
                aw输入(输出话术(缓存.get("输入框懂车帝评论内容")))
                sleep(2200)//等待
                awcontrol(/发布/, 0) && sleep(2200)//等待
                if (awcontrol(/说点什么.*/, 1, 2000) == false) {
                    back()
                    sleep(2000)
                }
            }
            if (awcontrol(/说点什么.*/, 1, 2000)) {
                back()
                sleep(2000)
            }

        } else if (awcontrol(/写评论.*/, 1)) {  //留给直播
            var 当前直播随机时间 = aw随机(直播时间小, 直播时间大)
            floatyLog("-当前文章随机:" + 当前直播随机时间 + "分钟-")
            aw定时判断("文章")
            for (let index = 0; index < 当前直播随机时间 * 10; index++) {
                全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                sleep(aw随机(1000, 6000))
                全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                sleep(aw随机(1000, 6000))
                if (aw定时判断("文章", 当前直播随机时间 * 60)) {
                    break
                }
            }
            var 位置写评论 = awcontrol(/写评论.*/, 2)
            if (位置写评论 && 缓存.get("选择框_懂车帝点赞") && aw随机(1, 100) <= 点赞比例) {
                全能点击(w * 0.74, 位置写评论[1])
                sleep(2120)
            }
            if (缓存.get("选择框_懂车帝评论") && aw随机(1, 100) <= 评论比例) {
                awcontrol(/写评论.*/, 0) && sleep(3200)//等待
                aw输入(输出话术(缓存.get("输入框懂车帝评论内容")))
                sleep(2200)//等待
                awcontrol(/发布/, 0) && sleep(2200)//等待
                if (awcontrol(/写评论.*/, 1, 2000) == false) {
                    back()
                    sleep(2000)
                }
            }
            if (缓存.get("选择框_懂车帝关注") && aw随机(1, 100) <= 关注比例) {
                awcontrol(/关注/, 0) && sleep(4200)//等待
            }
            if (awcontrol(/写评论.*/, 1, 2000) == false) {
                back()
                sleep(2000)
            }
            if (awcontrol(/写评论.*/, 1, 2000)) {
                back()
                sleep(2000)
            }
        } else if (awcontrol(/本视频源自.*|全屏观看|发条有爱评论.*|喜欢TA.*|平等表达.*|一句暖心话.*/, 1)) {
            var 当前随机时间 = aw随机(时间小, 时间大)
            floatyLog("-当前视频随机:" + 当前随机时间 + "秒-")
            sleep(当前随机时间 * 1000)
            if (缓存.get("选择框_懂车帝点赞") && aw随机(1, 100) <= 点赞比例) {
                awcontrol(/点赞/, 0) && sleep(1200)//等待
            }
            if (缓存.get("选择框_懂车帝收藏") && aw随机(1, 100) <= 收藏比例) {
                awcontrol(/收藏/, 0) && sleep(1200)//等待
                sleep(1200)//等待
            }
            if (缓存.get("选择框_懂车帝评论") && aw随机(1, 100) <= 评论比例) {
                // awcontrol(/评论.*按钮/, 0, "desc") && sleep(1200)//等待
                awcontrol(/评论/, 0) && sleep(3200)//等待
                awcontrol(/说点什么.*/, 0) && sleep(3200)//等待
                aw输入(输出话术(缓存.get("输入框懂车帝评论内容")))
                sleep(2200)//等待
                awcontrol(/发布/, 0) && sleep(2200)//等待
            }
            if (awcontrol(/本视频源自.*|全屏观看|发条有爱评论.*|喜欢TA.*|平等表达.*|一句暖心话.*/, 1) == false) {
                back()
                sleep(2000)
            }
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(4200)//等待
        } else if (awcontrol(/推荐/, 1)) {
            var 搜索位置 = awcontrol(/搜索/, 2)
            if (搜索位置) {
                全能点击(w * 0.5, 搜索位置[1])
                sleep(4200)//等待
                aw输入(输出话术(关键词内容))
                sleep(1200)//等待
                awcontrol(/搜索/, 0) && sleep(4200)//等待
                floatyLog("综合-话题")
                if (缓存.get("选择框_懂车帝视频")) {
                    floatyLog("视频")
                    awcontrol(/视频/, 0) && sleep(4200)//等待
                } else if (缓存.get("选择框_懂车帝小视频")) {
                    floatyLog("小视频")
                    awcontrol(/小视频/, 0) && sleep(4200)//等待
                    if (awcontrol(/相关小视频/, 1, 3000)) {
                        awcontrol(/相关小视频/, "+0,400") && sleep(4200)//等待
                    }
                } else if (缓存.get("选择框_懂车帝口碑")) {
                    floatyLog("口碑")
                    awcontrol(/口碑/, 0) && sleep(4200)//等待
                }
                aw定时判断("标签")
            }
            sleep(2200)//等待
        } else if (awcontrol(/点击进入直播间/, 1)) {
            全能滑动(w * 0.8 + aw随机(-50, 50), h * 0.6 + aw随机(-50, 50), w * 0.8 + aw随机(-50, 50), h * 0.05 + aw随机(-50, 50), aw随机(700, 1200))
            sleep(4200)//等待

        } else if (aw找文字节点(打开pp的名字, 0)) {
            aw打开app(打开pp的名字)
            sleep(4200)//等待//
        } else if (awcontrol(/允许/, 0)) {
            sleep(2000)
        } else if (aw找点("以后再说", 0, 0.2)) {
            sleep(2000)
        } else {
            什么都识别不到 = true
            sleep(300)
        }
        if (什么都识别不到 && aw定时判断("识别", 20)) {
            back()
            sleep(3000)
            aw定时判断("识别")
        } else if (什么都识别不到 == false) {
            aw定时判断("识别")
        }
    }
}
function 返回懂车帝首页() {
    for (let index = 0; index < 6; index++) {
        if (awcontrol(/推荐/, 1, 2000) || awcontrol(/我的/, 1)) {
            return true
        } else if (awcontrol(/允许|始终允许|取消/, 0)) {
            sleep(2000)
        } else {
            back()
            sleep(2000)
        }

    }
}

function QQ浏览器方案程序() {
    floatySetInfo(["--QQ浏览器搜索--"])//置顶显示
    var 打开pp的名字 = "QQ浏览器"
    aw打开app(打开pp的名字)
    sleep(8000)
    返回QQ浏览器首页()
    sleep(2000)
    try {
        var 缓存 = storages.create("输入框1")
        var 关键词内容 = 缓存.get("输入框QQ浏览器关键词内容")
        var 时间小 = 缓存.get("输入框QQ浏览器播放时长小") * 1
        var 时间大 = 缓存.get("输入框QQ浏览器播放时长大") * 1
        var 总时长 = 缓存.get("输入框QQ浏览器总运行时长") * 1
        var 浏览推荐时长 = 缓存.get("输入框QQ浏览器浏览推荐时长") * 1
        var 换标签时长 = 缓存.get("输入框QQ浏览器换标签") * 60
    } catch (error) {
        alert(打开pp的名字, "脚本时间参数务必填写完整");
        exit()
    }

    log("换标签时长:" + 换标签时长)
    var 先推荐 = true

    aw定时判断("标签")
    aw定时判断("总运行时长")
    aw定时判断("推荐运行")
    aw定时判断("识别")
    while (true) {  //调节循环
        var 点文字没 = false
        if (aw定时判断("总运行时长", 总时长 * 60)) {
            return false
        }
        if (先推荐 && awcontrol(/精选/, 0)) {
            sleep(4200)//等待
        }
        var 什么都识别不到 = false
        if (awcontrol(/暂时不要/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/暂不使用|立即领取/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/开启青少年模式|长按评论可操作复制.*/, 1)) {
            back()
            sleep(2200)//等待
        } else if (awcontrol(/以后再说|我知道了/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/关闭应用|确定/, 0)) {
            sleep(4200)//等待
            // awcontrol(/资讯/, 1) && awcontrol(/资讯/, 5).selected()
        } else if (awcontrol(/.*输入新内容后搜索|全部/, 1, "desc")) {
            var 是否换词 = false
            if (先推荐) {
                var 水机点 = aw随机(h * 0.3, h * 0.8)
                全能点击(w * 0.4, 水机点)
                sleep(8000)
                点文字没 = true
            }
            if (先推荐 && aw定时判断("推荐运行", 浏览推荐时长 * 60)) {
                先推荐 = false
                返回QQ浏览器首页()
                sleep(2000)
                是否换词 = true
            } else if (先推荐 == false && aw定时判断("标签", 换标签时长)) {
                返回QQ浏览器首页()
                sleep(2000)
                aw定时判断("标签")
                是否换词 = true
            }
            if (是否换词) {
                awcontrol(/.*输入新内容后搜索/, 0, "desc") && sleep(4200)//等待
                var 剪贴板设置内容 = 输出话术(关键词内容)
                setClip(剪贴板设置内容);//设置剪贴板
                var 长按位置 = awcontrol(/搜索/, 2)
                if (长按位置) {
                    press(w * 0.3, 长按位置[1], 1500)//点击加时
                    sleep(2000)
                }
                awcontrol(/粘贴/, 0) && sleep(2200)//等待
                awcontrol(/粘贴/, 0, "desc") && sleep(2200)//等待
                awcontrol(/搜索/, 0) && sleep(4200)//等待
                aw定时判断("标签")
            }
            if (先推荐 == false) {
                var 水机点4 = aw随机(h * 0.3, h * 0.8)
                全能点击(w * 0.4, 水机点4)
                sleep(8000)
                点文字没 = true
            }
        } else if (awcontrol(/搜索/, 1)) {
            if (aw定时判断("标签", 换标签时长)) {
                返回QQ浏览器首页()
                sleep(2000)
                aw定时判断("标签")
            } else {
                var 水机点4 = aw随机(h * 0.3, h * 0.8)
                全能点击(w * 0.4, 水机点4)
                sleep(8000)
                点文字没 = true
            }

        } else if (aw找文字节点(打开pp的名字, 0)) {
            aw打开app(打开pp的名字)
            sleep(4200)//等待//
        } else if (awcontrol(/允许|始终允许/, 0)) {
            sleep(2000)
        } else if (aw找点("以后再说", 0, 0.2)) {
            sleep(2000)
        } else {
            什么都识别不到 = true
            sleep(300)
        }
        if (点文字没) {
            var 当前随机时间 = aw随机(时间小, 时间大)
            floatyLog("-当前文章随机:" + 当前随机时间 + "秒-")
            aw定时判断("文章")
            if (awcontrol(/放映厅|点赞/, 1, "desc")) {
                sleep(1000 * 当前随机时间)
            } else {
                for (let index = 0; index < 50; index++) {
                    全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                    sleep(aw随机(1000, 6000))
                    全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                    sleep(aw随机(1000, 6000))
                    if (aw定时判断("文章", 当前随机时间)) {
                        break
                    }
                }
            }
            aw打开app(打开pp的名字)
            sleep(4200)//等待//
            返回QQ浏览器搜索()
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(4200)//等待
        }

        if (什么都识别不到 && aw定时判断("识别", 20)) {
            back()
            sleep(3000)
            aw定时判断("识别")
        } else if (什么都识别不到 == false) {
            aw定时判断("识别")
        }


    }
}
function 返回QQ浏览器搜索() {
    for (let index = 0; index < 6; index++) {
        if (awcontrol(/搜索/, 1, 2000) || awcontrol(/.*输入新内容后搜索/, 1, "desc")) {
            return true
        } else if (awcontrol(/允许|始终允许|取消/, 0)) {
            sleep(2000)
        } else {
            back()
            sleep(2000)
        }

    }
}

function 返回QQ浏览器首页() {
    for (let index = 0; index < 6; index++) {
        if (awcontrol(/.*输入新内容后搜索/, 1, 2000, "desc")) {
            return true
        } else if (awcontrol(/允许|始终允许|取消/, 0)) {
            sleep(2000)
        } else {
            back()
            sleep(2000)
        }

    }
}
function 百度方案程序() {
    floatySetInfo(["--百度搜索--"])//置顶显示
    var 打开pp的名字 = "百度"
    aw打开app(打开pp的名字)
    sleep(8000)
    返回百度首页()
    sleep(2000)
    try {
        var 缓存 = storages.create("输入框1")
        var 关键词内容 = 缓存.get("输入框百度关键词内容")
        var 时间小 = 缓存.get("输入框百度播放时长小") * 1
        var 时间大 = 缓存.get("输入框百度播放时长大") * 1
        var 总时长 = 缓存.get("输入框百度总运行时长") * 1
        var 浏览推荐时长 = 缓存.get("输入框百度浏览推荐时长") * 1
        var 换标签时长 = 缓存.get("输入框百度换标签") * 60
    } catch (error) {
        alert(打开pp的名字, "脚本时间参数务必填写完整");
        exit()
    }

    log("换标签时长:" + 换标签时长)
    var 先推荐 = true

    aw定时判断("标签")
    aw定时判断("总运行时长")
    aw定时判断("推荐运行")
    aw定时判断("识别")
    while (true) {  //调节循环
        var 点文字没 = false
        if (aw定时判断("总运行时长", 总时长 * 60)) {
            return false
        }
        if (先推荐 && awcontrol(/精选/, 0)) {
            sleep(4200)//等待
        }
        var 什么都识别不到 = false
        if (awcontrol(/暂时不要/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/暂不使用|立即领取/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/开启青少年模式|长按评论可操作复制.*/, 1)) {
            back()
            sleep(2200)//等待
        } else if (awcontrol(/以后再说|我知道了/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/关闭应用|确定/, 0)) {
            sleep(4200)//等待
            // awcontrol(/资讯/, 1) && awcontrol(/资讯/, 5).selected()
        } else if (awcontrol(/拍照搜索/, 1, "desc")) {
            var 是否换词 = false
            if (先推荐) {
                var 水机点 = aw随机(h * 0.3, h * 0.8)
                全能点击(w * 0.4, 水机点)
                sleep(8000)
                点文字没 = true
            }
            if (先推荐 && aw定时判断("推荐运行", 浏览推荐时长 * 60)) {
                先推荐 = false
                返回百度首页()
                sleep(2000)
                是否换词 = true
            } else if (先推荐 == false && aw定时判断("标签", 换标签时长)) {
                返回百度首页()
                sleep(2000)
                aw定时判断("标签")
                是否换词 = true
            }
            if (是否换词) {
                awcontrol(/拍照搜索/, "-400,0", "desc") && sleep(4200)//等待
                aw输入(输出话术(关键词内容))
                sleep(2200)//等待
                awcontrol(/搜索/, 0) && sleep(4200)//等待
                aw定时判断("标签")
            }
            if (先推荐 == false) {
                var 水机点4 = aw随机(h * 0.3, h * 0.8)
                全能点击(w * 0.4, 水机点4)
                sleep(8000)
                点文字没 = true
            }
        } else if (aw找文字节点(打开pp的名字, 0)) {
            aw打开app(打开pp的名字)
            sleep(4200)//等待//
        } else if (awcontrol(/允许|始终允许/, 0)) {
            sleep(2000)
        } else if (aw找点("以后再说", 0, 0.2)) {
            sleep(2000)
        } else {
            什么都识别不到 = true
            sleep(300)
        }
        if (点文字没) {
            var 当前随机时间 = aw随机(时间小, 时间大)
            floatyLog("-当前文章随机:" + 当前随机时间 + "秒-")
            aw定时判断("文章")
            if (awcontrol(/写评论/, 1)) {
                sleep(1000 * 当前随机时间)
            } else {
                for (let index = 0; index < 50; index++) {
                    全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                    sleep(aw随机(1000, 6000))
                    全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                    sleep(aw随机(1000, 6000))
                    if (aw定时判断("文章", 当前随机时间)) {
                        break
                    }
                }
            }
            aw打开app(打开pp的名字)
            sleep(4200)//等待//
            返回百度首页()
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(4200)//等待
        }

        if (什么都识别不到 && aw定时判断("识别", 20)) {
            back()
            sleep(3000)
            aw定时判断("识别")
        } else if (什么都识别不到 == false) {
            aw定时判断("识别")
        }


    }
}
function 返回百度首页() {
    for (let index = 0; index < 6; index++) {
        if (awcontrol(/拍照搜索/, 1, 2000, "desc")) {
            return true
        } else {
            back()
            sleep(2000)
        }

    }
}

function 头条方案程序() {
    floatySetInfo(["--头条搜索--"])//置顶显示
    var 打开pp的名字 = "今日头条"
    aw打开app(打开pp的名字)
    sleep(8000)
    返回头条首页()
    sleep(2000)
    try {
        var 缓存 = storages.create("输入框1")
        var 关键词内容 = 缓存.get("输入框头条关键词内容")
        var 点赞比例 = 缓存.get("输入框头条点赞比例") * 1
        var 关注比例 = 缓存.get("输入框头条关注比例") * 1
        var 评论比例 = 缓存.get("输入框头条评论比例") * 1
        var 时间小 = 缓存.get("输入框头条播放时长小") * 1
        var 时间大 = 缓存.get("输入框头条播放时长大") * 1
        var 直播时间小 = 缓存.get("输入框头条直播播放时长小") * 1
        var 直播时间大 = 缓存.get("输入框头条直播播放时长大") * 1
        var 总时长 = 缓存.get("输入框头条总运行时长") * 1
        var 浏览推荐时长 = 缓存.get("输入框头条浏览推荐时长") * 1
        var 换标签时长 = 缓存.get("输入框头条换标签") * 60
    } catch (error) {
        alert(打开pp的名字, "脚本时间参数务必填写完整");
        exit()
    }


    var 系统关键词序号 = 0
    var 系统内部关键词 = []
    if (缓存.get("选择框_头条关键奥迪A4L售价")) {
        系统内部关键词.push("奥迪A4L售价")
    }
    if (缓存.get("选择框_头条关键奥迪A6L售价")) {
        系统内部关键词.push("奥迪A6L售价")
    }
    if (缓存.get("选择框_头条关键游玩攻略")) {
        系统内部关键词.push("游玩攻略")
    }
    if (缓存.get("选择框_头条关键旅游景点攻略")) {
        系统内部关键词.push("旅游景点攻略")
    }
    if (缓存.get("选择框_头条关键爱聊交友")) {
        系统内部关键词.push("爱聊交友")
    }
    if (缓存.get("选择框_头条关键冰箱销售排名")) {
        系统内部关键词.push("冰箱销售排名")
    }
    if (缓存.get("选择框_头条关键电视销售排名")) {
        系统内部关键词.push("电视销售排名")
    }
    if (缓存.get("选择框_头条关键交友软件排行")) {
        系统内部关键词.push("交友软件排行")
    }
    if (缓存.get("选择框_头条关键交友软件推荐")) {
        系统内部关键词.push("交友软件推荐")
    }
    if (缓存.get("选择框_头条关键面面交友")) {
        系统内部关键词.push("面面交友")
    }
    log("换标签时长:" + 换标签时长)

    log("换标签时长:" + 换标签时长)
    var 先推荐 = true

    aw定时判断("标签")
    aw定时判断("总运行时长")
    aw定时判断("推荐运行")
    aw定时判断("识别")
    while (true) {  //调节循环
        if (先推荐 == false && aw定时判断("标签", 换标签时长)) {
            返回头条首页()
            sleep(2000)
            aw定时判断("标签")
        }
        if (aw定时判断("总运行时长", 总时长 * 60)) {
            return false
        }
        if (先推荐 && awcontrol(/精选/, 0)) {
            sleep(4200)//等待
        }
        var 什么都识别不到 = false
        if (awcontrol(/暂时不要/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/暂不使用|立即领取/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/开启青少年模式|长按评论可操作复制.*/, 1)) {
            back()
            sleep(2200)//等待
        } else if (awcontrol(/以后再说|我知道了/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/关闭应用|确定/, 0)) {
            sleep(4200)//等待
            // awcontrol(/资讯/, 1) && awcontrol(/资讯/, 5).selected()
        } else if (awcontrol(/抢沙发|写评论|写评论.*|友善评论/, 1)) {
            var 当前随机时间 = aw随机(时间小, 时间大)
            floatyLog("-当前视频随机:" + 当前随机时间 + "秒-")
            sleep(当前随机时间 * 1000)
            if (缓存.get("选择框_头条点赞") && aw随机(1, 100) <= 点赞比例) {
                全能点击(w * 0.4, h * 0.4)
                sleep(120)
                全能点击(w * 0.4, h * 0.4)
                sleep(120)
                全能点击(w * 0.4, h * 0.4)
                sleep(1200)//等待
            }
            if (缓存.get("选择框_头条关注") && aw随机(1, 100) <= 关注比例) {
                awcontrol(/加关注/, 0, "desc") && sleep(1200)//等待
            }
            if (缓存.get("选择框_头条评论") && aw随机(1, 100) <= 评论比例) {
                // awcontrol(/评论.*按钮/, 0, "desc") && sleep(1200)//等待
                awcontrol(/抢沙发|写评论|写评论.*|友善评论/, 0) && sleep(3200)//等待
                aw输入(输出话术(缓存.get("输入框头条评论内容")))
                sleep(2200)//等待
                awcontrol(/发布/, 0) && sleep(2200)//等待
            }
            if (awcontrol(/抢沙发|写评论|写评论.*|友善评论/, 1) == false) {
                back()
                sleep(2000)
            }
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(4200)//等待
            if (先推荐 && aw定时判断("推荐运行", 浏览推荐时长 * 60)) {
                先推荐 = false
                返回头条首页()
                sleep(2000)
            }
        } else if (awcontrol(/搜索/, 1) && awcontrol(/首页/, 1) == false) {
            if (awcontrol(/清除/, 1, "desc")) {
                var 水机点 = aw随机(h * 0.3, h * 0.8)
                全能点击(w * 0.4, 水机点)
                sleep(8000)
            }
            if (awcontrol(/赞/, 1, "desc")) {
                var 当前直播随机时间 = aw随机(直播时间小, 直播时间大)
                floatyLog("-当前文章随机:" + 当前直播随机时间 + "分钟-")
                aw定时判断("文章定时")
                for (let index = 0; index < 120; index++) {
                    全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                    sleep(aw随机(1000, 6000))//等待
                    if (aw定时判断("文章定时", 当前直播随机时间 * 60)) {
                        break
                    } else if (awcontrol(/相关推荐|暂无评论.*/, 1)) {
                        floatyLog("-已经阅读完毕-")
                        break
                    }
                }
                if (缓存.get("选择框_头条点赞") && aw随机(1, 100) <= 点赞比例) {
                    awcontrol(/赞/, 0, "desc") && sleep(2000)
                }
                if (缓存.get("选择框_头条关注") && aw随机(1, 100) <= 关注比例) {
                    awcontrol(/关注/, 0, "desc") && sleep(4200)//等待
                }
                back()
                sleep(2200)//等待
                全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
                sleep(4200)//等待
            }

        } else if (先推荐 && awcontrol(/首页/, 1)) {
            floatyLog("-推荐阅读-")
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(aw随机(1000, 6000))//等待
            if (aw随机(1, 2) == 1) {
                var 水机点2 = aw随机(h * 0.3, h * 0.8)
                全能点击(w * 0.4, 水机点2)
            }
            if (aw随机(1, 7) == 1) {
                返回头条首页()
            }
            if (先推荐 && aw定时判断("推荐运行", 浏览推荐时长 * 60)) {
                先推荐 = false
                返回头条首页()
                sleep(2000)
            }
        } else if (awcontrol(/首页/, 1)) {
            awcontrol(/搜索框.*/, 0, "desc") && sleep(3200)//等待
            if (缓存.get("选择框_头条搜索关键词")) {
                aw输入(输出话术(关键词内容))
            } else {
                if (系统内部关键词[系统关键词序号]) {
                    aw输入(系统内部关键词[系统关键词序号])
                    系统关键词序号 = 系统关键词序号 + 1
                } else if (缓存.get("选择框_头条关键单次")) {
                    floatyLog("单次执行")
                    return true
                } else {
                    系统关键词序号 = 0
                }
            }
            sleep(2200)//等待
            awcontrol(/搜索/, 0) && sleep(4200)//等待
            if (awcontrol(/小视频|咨询|全网/, 1, 3000)) {
                floatyLog("综合")
                if (缓存.get("选择框_头条直播")) {
                    floatyLog("小视频")
                    var 筛选位置 = awcontrol(/筛选/, 2)
                    for (let index = 0; index < 5; index++) {
                        if (awcontrol(/小视频/, 0)) {
                            sleep(3200)
                            break
                        }
                        全能滑动(w * 0.8, 筛选位置[1], w * 0.8, 筛选位置[1], 1000)
                        sleep(1200)
                    }
                    全能点击(w * 0.2, h * 0.3)
                    sleep(3200)
                } else {
                    floatyLog("资讯")
                    var 筛选位置额 = awcontrol(/筛选/, 2)
                    for (let index = 0; index < 5; index++) {
                        if (awcontrol(/资讯/, 0)) {
                            sleep(3200)
                            break
                        }
                        全能滑动(w * 0.8, 筛选位置额[1], w * 0.8, 筛选位置额[1], 1000)
                        sleep(1200)
                    }
                    awcontrol(/.*player.*cover/, 0, 3000, "id") && sleep(4200)//等待
                }
            }
        } else if (awcontrol(/点击进入直播间/, 1)) {
            全能滑动(w * 0.8 + aw随机(-50, 50), h * 0.6 + aw随机(-50, 50), w * 0.8 + aw随机(-50, 50), h * 0.05 + aw随机(-50, 50), aw随机(700, 1200))
            sleep(4200)//等待
        } else if (awcontrol("com.smile.gifmaker:id/iv_close", 0, "id")) {
            sleep(4200)//等待
        } else if (aw找文字节点(打开pp的名字, 0)) {
            aw打开app(打开pp的名字)
            sleep(4200)//等待//
        } else if (awcontrol(/允许/, 0)) {
            sleep(2000)
        } else if (aw找点("以后再说", 0, 0.2)) {
            sleep(2000)
        } else {
            什么都识别不到 = true
            sleep(300)
        }
        if (什么都识别不到 && aw定时判断("识别", 20)) {
            back()
            sleep(3000)
            aw定时判断("识别")
        } else if (什么都识别不到 == false) {
            aw定时判断("识别")
        }
    }
}
function 返回头条首页() {
    for (let index = 0; index < 6; index++) {
        if (awcontrol(/首页/, 1, 2000)) {
            return true
        } else if (awcontrol(/退出/, 0)) {
            sleep(3000)
        } else {
            back()
            sleep(2000)
        }

    }
}

function 快手方案程序() {
    floatySetInfo(["--快手搜索--"])//置顶显示
    var 打开pp的名字 = "快手"
    aw打开app(打开pp的名字)
    sleep(8000)
    app.startActivity({
        data: "kwai://home/hot"
    })//快手首页
    sleep(2000)
    try {
        var 缓存 = storages.create("输入框1")
        var 关键词内容 = 缓存.get("输入框快手关键词内容")
        var 点赞比例 = 缓存.get("输入框快手点赞比例") * 1
        var 直播点赞比例 = 缓存.get("输入框快手直播点赞比例") * 1
        var 关注比例 = 缓存.get("输入框快手关注比例") * 1
        var 购物比例 = 缓存.get("输入框快手购物比例") * 1
        var 评论比例 = 缓存.get("输入框快手评论比例") * 1
        var 收藏比例 = 缓存.get("输入框快手收藏比例") * 1
        var 时间小 = 缓存.get("输入框快手播放时长小") * 1
        var 时间大 = 缓存.get("输入框快手播放时长大") * 1
        var 喊话比例 = 缓存.get("输入框快手直播喊话比例") * 1

        var 直播时间小 = 缓存.get("输入框快手直播播放时长小") * 1
        var 直播时间大 = 缓存.get("输入框快手直播播放时长大") * 1
        var 总时长 = 缓存.get("输入框快手总运行时长") * 1
        var 浏览推荐时长 = 缓存.get("输入框快手浏览推荐时长") * 1
        var 换标签时长 = 缓存.get("输入框快手换标签") * 60
    } catch (error) {
        alert(打开pp的名字, "脚本时间参数务必填写完整");
        exit()
    }

    var 系统关键词序号 = 0
    var 系统内部关键词 = []
    if (缓存.get("选择框_快手关键股票大盘行情")) {
        系统内部关键词.push("股票大盘行情")
    }
    if (缓存.get("选择框_快手关键财经股票")) {
        系统内部关键词.push("财经股票")
    }
    if (缓存.get("选择框_快手关键北向资金连续加仓")) {
        系统内部关键词.push("北向资金连续加仓")
    }
    if (缓存.get("选择框_快手关键财经新闻")) {
        系统内部关键词.push("财经新闻")
    }
    if (缓存.get("选择框_快手关键护肝片")) {
        系统内部关键词.push("护肝片")
    }
    if (缓存.get("选择框_快手关键鹿牌参茸颗粒")) {
        系统内部关键词.push("鹿牌参茸颗粒")
    }
    if (缓存.get("选择框_快手关键成人高考")) {
        系统内部关键词.push("成人高考")
    }
    if (缓存.get("选择框_快手关键保险")) {
        系统内部关键词.push("保险")
    }

    if (缓存.get("选择框_快手关键财经股票基础知识")) {
        系统内部关键词.push("财经股票基础知识")
    }
    if (缓存.get("选择框_快手关键股市基本知识从哪里学")) {
        系统内部关键词.push("股市基本知识从哪里学")
    }
    if (缓存.get("选择框_快手关键财经股票分析学习")) {
        系统内部关键词.push("财经股票分析学习")
    }
    if (缓存.get("选择框_快手关键怎么分析财经股票涨停")) {
        系统内部关键词.push("怎么分析财经股票涨停")
    }
    if (缓存.get("选择框_快手关键财经用精准线能判断股票涨跌吗")) {
        系统内部关键词.push("财经用精准线能判断股票涨跌吗")
    }
    log("换标签时长:" + 换标签时长)
    var 先推荐 = true

    aw定时判断("标签")
    aw定时判断("总运行时长")
    aw定时判断("推荐运行")
    aw定时判断("识别")
    while (true) {  //调节循环
        if (先推荐 == false && aw定时判断("标签", 换标签时长)) {
            app.startActivity({
                data: "kwai://home/hot"
            })//快手首页
            sleep(2000)
            aw定时判断("标签")
        }
        if (aw定时判断("总运行时长", 总时长 * 60)) {
            return false
        }
        if (先推荐 && awcontrol(/精选/, 0)) {
            sleep(4200)//等待
        }
        var 表情组 = ['[一起加油]', '[戴口罩]', '[勤洗手]', '[不信谣言]', '[情书]', '[iloveyou]', '[巧克力]', '[戒指]', '[微笑]', '[色]', '[发呆]', '[酷拽]', '[抠鼻]', '[流泪]', '[捂脸]', '[发怒]', '[呲牙]', '[睡]', '[害羞]', '[调皮]', '[晕]', '[衰]', '[闭嘴]', '[机智]', '[赞]', '[鼓掌]', '[感谢]', '[来看我]', '[灵机一动]', '[耶]', '[打脸]', '[大笑]', '[哈欠]', '[震惊]', '[送心]', '[困]', '[疑问]', '[泣不成声]', '[小鼓掌]', '[大金牙]', '[偷笑]', '[石化]', '[思考]', '[吐血]', '[可怜]', '[嘘]', '[撇嘴]', '[尴尬]', '[笑哭]', '[生病]', '[得意]', '[憨笑]', '[坏笑]', '[抓狂]', '[泪奔]', '[钱]', '[亲亲]', '[恐惧]', '[愉快]', '[快哭了]', '[翻白眼]', '[互粉]', '[我想静静]', '[委屈]', '[舔屏]', '[鄙视]', '[飞吻]', '[再见]', '[紫薇别走]', '[听歌]', '[拥抱]', '[绝望的凝视]', '[不失礼貌的微笑]', '[吐舌]', '[呆无辜]', '[看]', '[白眼]', '[熊吉]', '[猪头]', '[不看]', '[骷髅]', '[黑脸]', '[吃瓜群众]', '[绿帽子]', '[流汗]', '[摸头]', '[皱眉]', '[擦汗]', '[红脸]', '[尬笑]', '[做鬼脸]', '[强]', '[如花]', '[吐]', '[惊喜]', '[敲打]', '[奋斗]', '[吐彩虹]', '[大哭]', '[嘿哈]',]
        var 什么都识别不到 = false
        if (awcontrol(/暂时不要/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/暂不使用/, 0)) {//|立即领取
            sleep(1200)//等待
        } else if (awcontrol(/开启青少年模式|长按评论可操作复制.*/, 1)) {
            back()
            sleep(2200)//等待
        } else if (awcontrol(/以后再说|我知道了/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/关闭应用|确定/, 0)) {
            sleep(4200)//等待

        } else if (awcontrol(/说点什么.*|聊一聊|更多直播|卖货频道/, 1) || awcontrol("com.smile.gifmaker:id/live_side_bar_pendant_text_view", 1, "id")) {
            var 当前直播随机时间 = aw随机(直播时间小, 直播时间大)
            floatyLog("-当前视频随机:" + 当前直播随机时间 + "分钟-")
            for (let index = 0; index < 当前直播随机时间; index++) {
                if (缓存.get("选择框_快手直播点赞") && aw随机(1, 100) <= 直播点赞比例) {
                    全能点击(w * 0.4, h * 0.4)
                    sleep(120)
                    全能点击(w * 0.4, h * 0.4)
                    sleep(120)
                    全能点击(w * 0.4, h * 0.4)
                    sleep(120)
                }
                sleep(60000)
                if (缓存.get("选择框_快手购物") && aw随机(1, 100) <= 购物比例) {
                    awcontrol("com.smile.gifmaker:id/live_shop_icon_shape_view", 0, "id") && sleep(4200)//等待
                    awcontrol("com.smile.gifmaker:id/live_add_cart_button", 0, "id") && sleep(4200)//等待
                    全选快手sku()
                    awcontrol(/加入购物车/, 0) && sleep(4200)//等待
                    if (awcontrol(/说点什么.*|聊一聊|更多直播|卖货频道/, 1, 2000) == false && awcontrol("com.smile.gifmaker:id/live_side_bar_pendant_text_view", 1, "id") == false) {
                        back()
                        sleep(2000)
                    }
                }
                if (缓存.get("选择框_快手直播喊话") && aw随机(1, 100) <= 喊话比例) {
                    awcontrol(/说点什么.*|聊一聊/, 0) && sleep(2000)
                    aw输入(输出话术(缓存.get("输入框快手直播评论内容")))
                    sleep(2200)//等待
                    awcontrol(/发送/, 0, 1, "desc") && sleep(2200)//等待
                    awcontrol(/发送/, 0, "desc") && sleep(2200)//等待
                    awcontrol(/发送/, 0, 1) && sleep(2200)//等待
                    awcontrol(/发送/, 0) && sleep(2200)//等待
                }
                if (awcontrol(/说点什么.*|聊一聊|更多直播|卖货频道/, 1) == false && awcontrol("com.smile.gifmaker:id/live_side_bar_pendant_text_view", 1, "id") == false) {
                    back()
                    sleep(2200)//等待
                }
                if (awcontrol(/直播已结束/, 1)) {
                    break
                }

            }
            if (缓存.get("选择框_快手关注") && aw随机(1, 100) <= 关注比例) {
                awcontrol(/关注/, 0) && sleep(4200)//等待
            }
            awcontrol(/保持关闭/, 0) && sleep(4200)//等待
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(4200)//等待


        } else if (awcontrol(/来一发弹幕吧|发条有爱评论.*|发条有爱的评论.*|平等表达.*|一句暖心话.*/, 1)) {
            var 当前随机时间 = aw随机(时间小, 时间大)
            floatyLog("-当前视频随机:" + 当前随机时间 + "秒-")
            sleep(当前随机时间 * 1000)
            if (缓存.get("选择框_快手点赞") && aw随机(1, 100) <= 点赞比例) {
                全能点击(w * 0.4, h * 0.4)
                sleep(120)
                全能点击(w * 0.4, h * 0.4)
                sleep(120)
                全能点击(w * 0.4, h * 0.4)
                sleep(1200)//等待
            }
            if (缓存.get("选择框_快手关注") && aw随机(1, 100) <= 关注比例) {
                awcontrol("com.smile.gifmaker:id/slide_play_right_follow_button", 0, "id") && sleep(1200)//等待
            }
            if (缓存.get("选择框_快手评论") && aw随机(1, 100) <= 评论比例) {
                // awcontrol(/评论.*按钮/, 0, "desc") && sleep(1200)//等待
                awcontrol(/来一发弹幕吧|发条有爱评论.*|发条有爱的评论.*|平等表达.*|一句暖心话.*/, 0) && sleep(3200)//等待
                aw输入(输出话术(缓存.get("输入框快手评论内容")))
                sleep(2200)//等待
                awcontrol(/发送/, 0, "desc") && sleep(2200)//等待
            }
            if (缓存.get("选择框_快手收藏") && aw随机(1, 100) <= 收藏比例) {
                awcontrol("com.smile.gifmaker:id/collect_button", 0, "id") && sleep(1200)//等待
            }
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(4200)//等待
            if (先推荐 && aw定时判断("推荐运行", 浏览推荐时长 * 60)) {
                先推荐 = false
                app.startActivity({
                    data: "kwai://home/hot"
                })//快手首页
                sleep(2000)
            }
        } else if (awcontrol("com.smile.gifmaker:id/tabs", 1, "id")) {
            floatyLog("综合")
            if (缓存.get("选择框_快手筛选")) {
                var 快手排序组 = ["默认排序", "最新发布", "播放最多"]
                var 发布时间组 = ["不限", "近1日", "近7日", "近1月"]
                var 作品时长组 = ["不限", "1分钟内", "1-5分钟", "超5分钟"]
                var 搜索范围组 = ["不限", "已看过", "未看过", "已关注"]
                awcontrol("com.smile.gifmaker:id/tab_filter_image", 0, "id") && sleep(4200)//等待
                awcontrol("com.smile.gifmaker:id/filter_image", 0, "id") && sleep(4200)//等待
                awcontrol(快手排序组[缓存.get("下拉框快手排序")], 0) && sleep(2200)//等待
                awcontrol(发布时间组[缓存.get("下拉框快手发布时间")], 0) && sleep(2200)//等待
                if (缓存.get("下拉框快手作品时长") == 0) {
                    awcontrol(作品时长组[缓存.get("下拉框快手作品时长")], 0, 1) && sleep(2200)//等待
                } else {
                    awcontrol(作品时长组[缓存.get("下拉框快手作品时长")], 0) && sleep(2200)//等待
                }
                awcontrol(搜索范围组[缓存.get("下拉框快手搜索范围")], 0) && sleep(2200)//等待
                awcontrol(/确定/, 0) && sleep(5200)//等待
            }
            if (缓存.get("选择框_快手直播")) {
                floatyLog("直播")
                快手搜索找类型("直播")
                awcontrol("com.smile.gifmaker:id/iv_close", 0, "id") && sleep(4200)//等待
                awcontrol(/直播中|游戏直播|直播卖货|爆款好物热卖中|快手年货节/, 0) && sleep(4200)//等待
                awcontrol(/.*player.*cover/, 0, 3000, "id") && sleep(4200)//等待
            } else if (缓存.get("选择框_快手视频")) {
                floatyLog("视频")
                快手搜索找类型("视频")
                awcontrol(/.*player.*cover/, 0, 3000, "id") && sleep(4200)//等待
            } else {
                floatyLog("综合")
                全能滑动(w * 0.3, h * 0.8, w * 0.3, h * 0.2, 1000)
                sleep(3200)//等待
                全能点击(w * 0.3, h * 0.3)
                sleep(4200)//等待
            }
        } else if (awcontrol(/我|发现|首页|搜索/, 1)) {
            if (缓存.get("选择框_快手搜索关键词")) {
                app.startActivity({
                    data: "kwai://search?keyword=" + 输出话术(关键词内容)
                })//快手搜索     
            } else {
                if (系统内部关键词[系统关键词序号]) {
                    app.startActivity({
                        data: "kwai://search?keyword=" + 系统内部关键词[系统关键词序号]
                    })//快手搜索   
                    系统关键词序号 = 系统关键词序号 + 1
                } else if (缓存.get("选择框_快手关键单次")) {
                    floatyLog("单次执行")
                    return true
                } else {
                    系统关键词序号 = 0
                }

            }
            sleep(2200)//等待
        } else if (awcontrol(/点击进入直播间/, 1)) {
            全能滑动(w * 0.8 + aw随机(-50, 50), h * 0.6 + aw随机(-50, 50), w * 0.8 + aw随机(-50, 50), h * 0.05 + aw随机(-50, 50), aw随机(700, 1200))
            sleep(4200)//等待
        } else if (awcontrol("com.smile.gifmaker:id/iv_close", 0, "id")) {
            sleep(4200)//等待
        } else if (aw找文字节点(打开pp的名字, 0)) {
            aw打开app(打开pp的名字)
            sleep(4200)//等待//
        } else if (awcontrol(/允许/, 0)) {
            sleep(2000)
        } else if (aw找点("以后再说", 0, 0.2)) {
            sleep(2000)
        } else if (awcontrol(/直播已结束/, 1)) {
            app.startActivity({
                data: "kwai://home/hot"
            })//快手首页
            sleep(5000)

        } else {
            什么都识别不到 = true
            sleep(300)
        }
        if (什么都识别不到 && aw定时判断("识别", 20)) {
            back()
            sleep(3000)
            aw定时判断("识别")
        } else if (什么都识别不到 == false) {
            aw定时判断("识别")
        }
    }
}

function 快手搜索找类型(参数1) {
    try {
        let arr = id("com.smile.gifmaker:id/tabs").visibleToUser(true).find()
        log(arr.length)
        for (let item of arr) {
            var 空间
            for (let index = 1; index < 9; index++) {
                空间 = item.child(0).child(index)
                if (空间) {
                    全能点击(空间.bounds().centerX(), 空间.bounds().centerY())
                    sleep(5000)
                    awcontrol(/点击重试/, 0) && sleep(8000)
                    if (参数1 == "直播" && awcontrol(/直播中|游戏直播|直播卖货|爆款好物热卖中|快手年货节/, 1) && awcontrol(/已售.*/, 1) == false) {
                        floatyLog("找到直播栏")
                        return true
                    } else if (参数1 == "视频" && awcontrol("com.smile.gifmaker:id/image_mark", 1, "id") == false && awcontrol(/默认排序/, 1) == false && awcontrol(/已售.*/, 1) == false && awcontrol(/.*player.*cover/, 1, "id")) {
                        floatyLog("找到视频栏")
                        return true
                    }
                }

            }
        }
    } catch (error) {
        log(error)
    }
}
function 全选快手sku() {
    var 默认搞 = awcontrol(/请选择规格属性/, 2)
    var 上次高度 = 0
    if (默认搞) {
        for (let index = 0; index < 3; index++) {
            log(默认搞)
            var arr = packageNameMatches(/.*/).visibleToUser(true).find()
            log(arr.length)
            if (默认搞) {
                上次高度 = 默认搞[1] + h * 0.1
            } else {
                上次高度 = 0
            }
            for (let item of arr) {
                let t = item.text()
                let x = item.bounds().centerX()
                let y = item.bounds().centerY()
                if (item.focusable() && item.checked() == false && t && x < w * 0.7 && y > 上次高度) {
                    上次高度 = y
                    log(t)
                    全能点击(x, y)
                    // log(item)
                    sleep(200)
                } else if (/分期付款/.test(t) || /购买数量/.test(t) || /数量/.test(t)) {
                    log("结束")
                    return true
                } else if (item.focusable() && item.checked() == false && t && x < w * 0.7 && 上次高度 != y && y > 上次高度 && y < h * 0.84) {
                    上次高度 = y
                    log(t)
                    全能点击(x, y)
                    // log(item)
                    sleep(200)
                }
            }
            全能滑动(w * 0.8, h * 0.7, w * 0.8, h * 0.2, 800)
            sleep(1300)


        }
    }


}


function 抖音方案程序() {
    floatySetInfo(["--抖音搜索--"])//置顶显示
    var 打开pp的名字 = "抖音"
    aw打开app(打开pp的名字)
    sleep(8000)
    app.startActivity({
        data: "snssdk1128://feed?refer=web&gd_label={{gd_label}}"
    })//抖音首页
    sleep(2000)
    try {
        var 缓存 = storages.create("输入框1")
        var 关键词内容 = 缓存.get("输入框抖音关键词内容")
        var 点赞比例 = 缓存.get("输入框抖音点赞比例") * 1
        var 关注比例 = 缓存.get("输入框抖音关注比例") * 1
        var 购物比例 = 缓存.get("输入框抖音购物比例") * 1
        var 评论比例 = 缓存.get("输入框抖音评论比例") * 1
        var 收藏比例 = 缓存.get("输入框抖音收藏比例") * 1
        var 时间小 = 缓存.get("输入框抖音播放时长小") * 1
        var 时间大 = 缓存.get("输入框抖音播放时长大") * 1
        var 直播时间小 = 缓存.get("输入框抖音直播播放时长小") * 1
        var 直播时间大 = 缓存.get("输入框抖音直播播放时长大") * 1
        var 总时长 = 缓存.get("输入框抖音总运行时长") * 1
        var 浏览推荐时长 = 缓存.get("输入框抖音浏览推荐时长") * 1
        var 换标签时长 = 缓存.get("输入框抖音换标签") * 60
    } catch (error) {
        alert(打开pp的名字, "脚本时间参数务必填写完整");
        exit()
    }

    var 系统关键词序号 = 0
    var 系统内部关键词 = []
    if (缓存.get("选择框_抖音关键传奇游戏推荐")) {
        系统内部关键词.push("传奇游戏推荐")
    }
    if (缓存.get("选择框_抖音关键仙侠游戏推荐")) {
        系统内部关键词.push("仙侠游戏推荐")
    }
    if (缓存.get("选择框_抖音关键诛仙攻略")) {
        系统内部关键词.push("诛仙攻略")
    }
    if (缓存.get("选择框_抖音关键原始传奇攻略")) {
        系统内部关键词.push("原始传奇攻略")
    }
    if (缓存.get("选择框_抖音关键旅游攻略")) {
        系统内部关键词.push("旅游攻略")
    }
    if (缓存.get("选择框_抖音关键交友软件排行")) {
        系统内部关键词.push("交友软件排行")
    }
    if (缓存.get("选择框_抖音关键交友软件推荐")) {
        系统内部关键词.push("交友软件推荐")
    }
    if (缓存.get("选择框_抖音关键旅游景点推荐")) {
        系统内部关键词.push("旅游景点推荐")
    }
    if (缓存.get("选择框_抖音关键北京旅游景点推荐")) {
        系统内部关键词.push("北京旅游景点推荐")
    }
    if (缓存.get("选择框_抖音关键大理旅游景点推荐")) {
        系统内部关键词.push("大理旅游景点推荐")
    }
    var 先推荐 = true
    aw定时判断("标签")
    aw定时判断("总运行时长")
    aw定时判断("推荐运行")
    aw定时判断("识别")
    while (true) {  //调节循环
        if (先推荐 == false && aw定时判断("标签", 换标签时长)) {
            app.startActivity({
                data: "snssdk1128://feed?refer=web&gd_label={{gd_label}}"
            })//抖音首页
            sleep(2000)
            aw定时判断("标签")
        }
        if (aw定时判断("总运行时长", 总时长 * 60)) {
            return false
        }
        var 表情组 = ['[一起加油]', '[戴口罩]', '[勤洗手]', '[不信谣言]', '[情书]', '[iloveyou]', '[巧克力]', '[戒指]', '[微笑]', '[色]', '[发呆]', '[酷拽]', '[抠鼻]', '[流泪]', '[捂脸]', '[发怒]', '[呲牙]', '[睡]', '[害羞]', '[调皮]', '[晕]', '[衰]', '[闭嘴]', '[机智]', '[赞]', '[鼓掌]', '[感谢]', '[来看我]', '[灵机一动]', '[耶]', '[打脸]', '[大笑]', '[哈欠]', '[震惊]', '[送心]', '[困]', '[疑问]', '[泣不成声]', '[小鼓掌]', '[大金牙]', '[偷笑]', '[石化]', '[思考]', '[吐血]', '[可怜]', '[嘘]', '[撇嘴]', '[尴尬]', '[笑哭]', '[生病]', '[得意]', '[憨笑]', '[坏笑]', '[抓狂]', '[泪奔]', '[钱]', '[亲亲]', '[恐惧]', '[愉快]', '[快哭了]', '[翻白眼]', '[互粉]', '[我想静静]', '[委屈]', '[舔屏]', '[鄙视]', '[飞吻]', '[再见]', '[紫薇别走]', '[听歌]', '[拥抱]', '[绝望的凝视]', '[不失礼貌的微笑]', '[吐舌]', '[呆无辜]', '[看]', '[白眼]', '[熊吉]', '[猪头]', '[不看]', '[骷髅]', '[黑脸]', '[吃瓜群众]', '[绿帽子]', '[流汗]', '[摸头]', '[皱眉]', '[擦汗]', '[红脸]', '[尬笑]', '[做鬼脸]', '[强]', '[如花]', '[吐]', '[惊喜]', '[敲打]', '[奋斗]', '[吐彩虹]', '[大哭]', '[嘿哈]',]
        var 什么都识别不到 = false
        if (awcontrol(/暂时不要/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/暂不使用/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/开启青少年模式|长按评论可操作复制.*/, 1)) {
            back()
            sleep(2200)//等待
        } else if (awcontrol(/以后再说|我知道了/, 0)) {
            sleep(1200)//等待
        } else if (awcontrol(/关闭应用|确定/, 0)) {
            sleep(4200)//等待
        } else if (awcontrol(/直播已结束/, 1)) {
            app.startActivity({
                data: "snssdk1128://feed?refer=web&gd_label={{gd_label}}"
            })//抖音首页
            sleep(4200)//等待
        } else if (awcontrol(/说点什么.*/, 1)) {
            var 当前直播随机时间 = aw随机(直播时间小, 直播时间大)
            floatyLog("-当前视频随机:" + 当前直播随机时间 + "分钟-")
            for (let index = 0; index < 当前直播随机时间; index++) {
                if (缓存.get("选择框_抖音点赞") && aw随机(1, 100) <= 点赞比例) {
                    全能点击(w * 0.4, h * 0.4)
                    sleep(120)
                    全能点击(w * 0.4, h * 0.4)
                    sleep(120)
                    全能点击(w * 0.4, h * 0.4)
                    sleep(120)
                }
                sleep(60000)
                if (缓存.get("选择框_抖音购物") && aw随机(1, 100) <= 购物比例) {
                    awcontrol(/商品/, 0, "desc") && sleep(4200)//等待
                    awcontrol(/加入购物车/, 0, "desc") && sleep(4200)//等待
                    全选抖音sku()
                    awcontrol(/加入购物车/, 0) && sleep(4200)//等待
                }
                if (awcontrol(/说点什么.*/, 1, 2000) == false) {
                    back()
                    sleep(2000)
                }
                if (awcontrol(/直播已结束/, 1)) {
                    break
                }
            }
            if (缓存.get("选择框_抖音关注") && aw随机(1, 100) <= 关注比例) {
                awcontrol(/关注/, 0) && sleep(4200)//等待

            }
            awcontrol(/保持关闭/, 0) && sleep(4200)//等待
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(4200)//等待
        } else if (先推荐 || awcontrol(/善语结善.*|搜你想看的|发条有爱评论.*|平等表达.*|一句暖心话.*/, 1)) {
            var 当前随机时间 = aw随机(时间小, 时间大)
            floatyLog("-当前视频随机:" + 当前随机时间 + "秒-")
            sleep(当前随机时间 * 1000)
            if (缓存.get("选择框_抖音点赞") && aw随机(1, 100) <= 点赞比例) {
                awcontrol(/未点赞.*按钮/, 0, "desc") && sleep(1200)//等待
            }
            if (缓存.get("选择框_抖音关注") && aw随机(1, 100) <= 关注比例) {
                awcontrol(/关注/, 0, "desc") && sleep(1200)//等待
                if (awcontrol(/说点什么.*/, 1, 2000) == false) {
                    back()
                    sleep(2000)
                }
            }
            if (缓存.get("选择框_抖音评论") && aw随机(1, 100) <= 评论比例) {
                // awcontrol(/评论.*按钮/, 0, "desc") && sleep(1200)//等待
                awcontrol(/善语结善.*|平等表达.*|发条有爱评论.*|一句暖心话.*/, 0) && sleep(3200)//等待
                aw输入(输出话术(缓存.get("输入框抖音评论内容")))
                sleep(2200)//等待
                awcontrol(/发送/, 0) && sleep(2200)//等待
            }
            if (缓存.get("选择框_抖音收藏") && aw随机(1, 100) <= 收藏比例) {
                awcontrol(/未选中.*收藏.*按钮/, 0, "desc") && sleep(1200)//等待
            }
            全能滑动(w * 0.8, h * 0.75, w * 0.8, h * 0.1, aw随机(800, 1200))
            sleep(4200)//等待
            if (先推荐 && aw定时判断("推荐运行", 浏览推荐时长 * 60)) {
                先推荐 = false
                sleep(2000)
            }
        } else if (awcontrol(/综合|话题|直播/, 1) && awcontrol(/首页/, 1) == false) {
            floatyLog("综合-话题")
            if (缓存.get("选择框_抖音直播")) {
                floatyLog("直播")
                awcontrol(/直播/, 0) && sleep(4200)//等待
                awcontrol(/直播中|.*人正在观看/, 0, 1, "desc") && sleep(4200)//等待
                awcontrol(/直播中|.*人正在观看/, 0, "desc") && sleep(4200)//等待
                if (awcontrol(/说点什么.*/, 1) == false) {
                    全能点击(w * 0.5, h * 0.5)
                    sleep(4200)//等待
                }
            } else {
                floatyLog("视频")
                awcontrol(/视频/, 0) && sleep(4200)//等待
                awcontrol(/综合|视频/, "+0,+300", 2000) && sleep(4200)//等待
                awcontrol(/全部/, "+0,+300", 3000) && sleep(4200)//等待
            }

            // } else if (awcontrol("com.ss.android.ugc.aweme:id/fl_intput_hint_container", 1, "id")) {
            //     sleep(1200)//等待
            //     var 搜索词语 = 输出话术(关键词内容)
            //     aw输入(搜索词语)
            //     sleep(1200)//等待
            //     awcontrol(/搜索/, 0) && sleep(4200)//等待

        } else if (awcontrol(/搜索/, 1, "desc")) {
            if (缓存.get("选择框_抖音搜索关键词")) {
                app.startActivity({
                    data: "snssdk1128://search?keyword=" + 输出话术(关键词内容)
                });//抖音搜索    
            } else {
                if (系统内部关键词[系统关键词序号]) {
                    app.startActivity({
                        data: "snssdk1128://search?keyword=" + 系统内部关键词[系统关键词序号]
                    })//快手搜索   
                    系统关键词序号 = 系统关键词序号 + 1
                } else if (缓存.get("选择框_抖音关键单次")) {
                    floatyLog("单次执行")
                    return true
                } else {
                    系统关键词序号 = 0
                }

            }
            sleep(2200)//等待

        } else if (awcontrol(/点击进入直播间/, 1)) {
            全能滑动(w * 0.8 + aw随机(-50, 50), h * 0.6 + aw随机(-50, 50), w * 0.8 + aw随机(-50, 50), h * 0.05 + aw随机(-50, 50), aw随机(700, 1200))
            sleep(4200)//等待

        } else if (aw找文字节点(打开pp的名字, 0)) {
            aw打开app(打开pp的名字)
            sleep(4200)//等待//
        } else if (awcontrol(/允许/, 0)) {
            sleep(2000)
        } else if (aw找点("以后再说", 0, 0.2)) {
            sleep(2000)
        } else {
            什么都识别不到 = true
            sleep(300)
        }
        if (什么都识别不到 && aw定时判断("识别", 20)) {
            back()
            sleep(3000)
            aw定时判断("识别")
        } else if (什么都识别不到 == false) {
            aw定时判断("识别")
        }
    }
}

function 全选抖音sku() {
    var 默认搞 = awcontrol(/商品详情/, 2)
    var 上次高度 = 0
    if (默认搞) {
        for (let index = 0; index < 3; index++) {
            log(默认搞)
            var arr = packageNameMatches(/.*/).visibleToUser(true).find()
            log(arr.length)
            if (默认搞) {
                上次高度 = 默认搞[1] + h * 0.1
            } else {
                上次高度 = 0
            }
            for (let item of arr) {
                let t = item.text()
                let x = item.bounds().centerX()
                let y = item.bounds().centerY()
                if (item.focusable() && item.checked() == false && t && x < w * 0.7 && y > 上次高度) {
                    上次高度 = y
                    log(t)
                    全能点击(x, y)
                    // log(item)
                    sleep(200)
                } else if (/分期付款/.test(t) || /购买数量/.test(t) || /数量/.test(t)) {
                    log("结束")
                    return true
                } else if (item.focusable() && item.checked() == false && t && x < w * 0.7 && 上次高度 != y && y > 上次高度 && y < h * 0.84) {
                    上次高度 = y
                    log(t)
                    全能点击(x, y)
                    // log(item)
                    sleep(200)
                }
            }
            全能滑动(w * 0.8, h * 0.7, w * 0.8, h * 0.2, 800)
            sleep(1300)


        }
    }


}
function 输出话术(参数1) {
    if (aw查找字符串(参数1, "/") > 0) {
        var 出来 = 参数1.split("/");
        return 出来[aw随机(0, aw数组长度(出来))]
    } else {
        return 参数1
    }
}

function aw输入(参数1) {
    if (是否root == true) {
        Text(参数1);//输入
    } else {
        setText(参数1);//输入
    }
}

/*
var 作者账号 = '白丁专用'
var 软件名 = '快手极速版'
var 用户名 = '971434'
if (!验证用户(作者账号, 软件名, 用户名)) {
            alert('用户名有误或超过最大使用设备数!')
    exit() //如果验证不通过 退出脚本
}
*/
function 验证用户(参数1, 参数2, 参数3) {
    var 机器码 = device.getAndroidId();
    for (let i = 0; i < 3; i++) {
        try {

            let url = 'http://139.196.222.31:8068/sms/token.php?users=' + encodeURI(参数1) + '&user=' + encodeURI(参数3) + '&soft=' + encodeURI(参数2) + '&text=' + 机器码
            log(url)
            var r = http.get(url);
            if (r.statusCode == 200) {
                let response = r.body.string()
                log(response)
                if (response == 'error') return false;
                return response != '0'
            }
        } catch (error) {
            log(error)
        }
        sleep(3000)
    }
}

/*
var 作者账号 = '白丁专用'
var 软件名 = '快手极速版'
var 用户名 = '971434'
threads.start(多线程)
function 多线程() {
    if (!云控验证("35专用", "aab", "车手")) {
        alert('用户名有误或超过最大使用设备数!')
        exit() //如果验证不通过 退出脚本
    }
}
*/
function 云控验证(参数1, 参数2, 参数3) {
    var 机器码, 得次 = 0
    if (aw缓存配置("机器码")) {
        机器码 = aw缓存配置("机器码")
    } else {
        机器码 = device.getAndroidId();
    }
    var state = true
    while (state) {  //调节循环
        try {
            let url = 'http://3.99tjw.cn/sms/gettoken.php?users=' + encodeURI(参数1) + '&user=' + encodeURI(参数3) + '&soft=' + encodeURI(参数2) + '&text=' + 机器码
            var r = http.get(url);
            if (r.statusCode == 200) {
                let response = r.body.string()
                // log("一段" + response)
                if (response == "-1") { return false }
                else if (response == "error") { return false }
                else {
                    var 结果token2
                    结果token2 = aw查找字符串(response, "Success")
                    // log("结果token2" + 结果token2)
                    if (结果token2 > 0) {
                        state = false
                        break
                    } else {
                        var 结果token
                        结果token = aw查找字符串(response, "Newtoken")
                        // log(结果token)
                        if (结果token > 0) {
                            结果token = response.split("----")
                            机器码 = 结果token[1]
                            log("机器码" + 机器码)
                            aw缓存配置("机器码", 机器码)
                        }
                        state = false
                        break
                    }
                }

            }
        } catch (error) {
            log(error)
        }
        sleep(3000)
    }
    state = true
    while (state) {
        try {
            url = "http://3.99tjw.cn/sms/chacktoken.php?users=" + encodeURI(参数1) + "&user=" + encodeURI(参数3) + "&soft=" + encodeURI(参数2) + "&text=" + 机器码
            //你得名字
            var r = http.get(url);
            if (r.statusCode == 200) {
                let response = r.body.string()
                // log("二段" + response)
                if (response == "1") {
                    log("欢迎使用")
                    得次 = 0
                    sleep(60000)
                } else if (response == "2") {
                    机器码 = null
                    得次 = 0
                    sleep(60000)
                } else if (response == "error") {
                    log("使用权限已满")
                    return false
                } else if (response == "-1") {
                    log("使用权限已满")
                    return false
                } else {
                    得次 = 得次 + 1
                    log("不可用")
                    if (得次 >= 5) {
                        toast("无法连接服务器")
                        return false
                    } else {
                        toast("网络差")
                    }
                }
            }

        } catch (error) {
            log(error)
        }
        sleep(3000)
    }
}


function 获取话术(参数1) {
    if (aw缓存配置(参数1) <= 2) {
        var r = open("/sdcard/话术" + aw缓存配置(参数1) + ".txt", "r")//打开文件定义
        var result = r.readlines();//读成数组
        var 水机 = result[aw随机(0, aw数组长度(result))]
        floatyLog("话术:" + 水机)
        return 水机
    } else {
        return false
    }
}




function 关闭其他应用() {
    home();//home
    sleep(2500)
    log("--清应用--")
    recents();//任务管理
    sleep(3500)
    switch (true) {
        case aw找id("com.huawei.android.launcher:id/clear_all_recents_image_button", 0, 0.2):
            break;
        case aw找id("com.android.systemui:id/recent_igmbutton_clear_all", 0, 0.2):
            break;
        case awcontrol(/.*全部任务/, 0, "desc"):
            break;
        case aw找id("com.android.systemui:id/clear_button", 0, 0.2):
            break;
        case aw找id("com.android.systemui:id/clearAnimView", 0, 0.2):
            break;
        case aw找文字节点("关闭全部", 0):
            break;
        case aw找文字节点("清除", 0):
            break;
        case aw找文字节点("全部清理", 0):
            break;
        case awcontrol(/.*GB.*/, 0):
            break;
        case aw找文字节点("可用", 0, 0, false):
            break;
        case aw找文字节点("释放内存", 0, 0, false):
            break;
        case awcontrol(/移除趣玩.*/, 0, "desc"):
            break;
        default:
            log("其他")
            全能点击(w * 0.5, h * 0.9)
            全能点击(w * 0.5, h * 0.8)

    }
    sleep(3000)
    home();//home
    sleep(2500)
}

/**
 * 悬浮输出日志
 * @Autor: 白丁
 * @QQ: 479360791
 * @param {number} linesCount - 显示日志行数,默认6行
 * @param {number} x - 悬浮窗左上角位置x,默认0
 * @param {number} y - 悬浮窗左上角位置y,默认10
 * @param {boolean} islog - 是否打印到控制台,默认打印
 * @example 使用前调用 floatylogInit(linesCount,x,y,islog) 初始化配置
 *          用floatylog()输出日志
 */
function floatyLogInit(linesCount, x, y, islog) {
    importClass(android.view.View);
    let _linesCount = linesCount || 6;
    if (typeof _linesCount != 'number') _linesCount = 6;
    if (typeof x != 'number') x = 0;
    if (typeof y != 'number') y = 10;
    if (typeof islog != 'boolean') islog = true;
    let initX = x
    let initY = y
    let rawWindowStr = '\
        <card w="*" h="auto" marginLeft="3" cardBackgroundColor="#88242424" cardCornerRadius="8dp" cardElevation="1dp" gravity="center_vertical">\
            <vertical  paddingLeft="5" paddingRight="5" w="*">\
                <Chronometer id="chronometer" textSize="13dp" textColor="#FFEE00" w="*" style="Widget/AppCompat.Button.Borderless" textStyle="bold"/>\
                <text id="info" text="" textSize="13dp"  textColor="#FFEE00" textStyle="bold" layout_width="wrap_content" layout_height="wrap_content" />\
                <button id="log" textSize="13dp" textColor="#FFEE00" style="Widget/AppCompat.Button.Borderless"  textStyle="bold"\
                    layout_gravity="left" layout_weight="5" layout_width="wrap_content" layout_height="wrap_content" />\
            </vertical>\
        </card>'
    floatyLogW = floaty.rawWindow(rawWindowStr);
    ui.run(() => { floatyLogW.info.setVisibility(View.GONE) })

    let nowlogArr = [];
    floatyLog = function (noLog) {
        let s = '[' + dateFormat(new Date(), "HH:mm:ss") + '] '
        for (let param of arguments) {
            if (param === false) continue;
            s += param + ' ';
        }
        nowlogArr.push(s);

        if (nowlogArr.length > _linesCount) nowlogArr.shift();
        let printContent = nowlogArr.join('\n');
        ui.run(() => { floatyLogW.log.setText(printContent) })
        if (islog && noLog !== false) log(s);
    }

    floatyLogShow = function (x, y) {
        let _x = x || initX
        let _y = y || initY
        ui.run(() => { floatyLogW.setPosition(_x, _y) })
    }

    floatyLogHide = function () {
        ui.run(() => { floatyLogW.setPosition(3000, 3000) })
    }

    floatySetPos = function (x, y) {
        ui.run(() => { floatyLogW.setPosition(x, y) })
    }

    floatySetInfo = function (arr) {
        ui.run(() => {
            if (!arr || arr.length <= 0) {
                floatyLogW.info.setVisibility(View.GONE);
            } else {
                let nowInfoArr = [];
                for (let param of arr) nowInfoArr.push(param)
                let infoContent = nowInfoArr.join('\n');
                floatyLogW.info.setText(infoContent)
                floatyLogW.info.setVisibility(View.VISIBLE);
            }
        })
    }

    function dateFormat(date, fmt_str) {
        return java.text.SimpleDateFormat(fmt_str).format(new Date(date || new Date()));
    }

    ui.run(() => {
        floatyLog('点击右侧悬浮按钮启动')
        floatyLogW.chronometer.setFormat('[正在运行] %s')
        floatyLogW.chronometer.start()
        floatyLogW.setTouchable(false);
        floatyLogW.setPosition(x, y);
    })
}

function 滑块处理() {
    var startX = 121
    var startY = 977
    var dx = 60
    var refreshX = 100
    var refreshY = 100
    if (device.width == 720) {
        startX = 80
        startY = 630
        dx = 40
        refreshX = 100
        refreshY = 765
    }
    for (var i = 0; i < 10; i++) {
        if (text("加载中...").findOnce() == null) { break }
        sleep(1000)
    }
    sleep(2000)
    while (text("拖动滑块").findOnce()) {
        try {
            var img = images.clip(images.captureScreen(), 0, 0, device.width, device.height * 0.6)
            if (img) {
                var x = 缺口识别(img)
                if (x > 100) {
                    x = x + dx + random(10, 15)
                    if (device.sdkInt < 24) {
                        Swipe(startX, startY, x, startY, 1800)
                    } else {
                        过滑块_Android7(startX, startY, x, startY, random(1200, 1500))
                    }
                } else {
                    log('识别失败')
                }
                sleep(4000)
                全能点击(refreshX, refreshY)
            } else {

            }
        } catch (e) { log(e) }
        sleep(3000)
    }
}

function 缺口识别(img) {
    var temp, temp2, x, y, num, color, p, temp3, arr1;
    var tb = [0, 0, img.getWidth(), img.getHeight(), device.width / 8.64]
    num = Math.ceil(tb[4] / 3.3 - 4);
    for (var k = 29; k <= 40; k++) {
        temp2 = "";
        color = "#" + k + "" + k + "" + k + "";
        for (var i = 1; i <= num; i++) {
            temp2 = temp2 + "0|" + i + "|" + color + ",";
            temp2 = temp2 + i + "|0|" + color + ",";
            temp2 = temp2 + "1|" + i + "|" + color + ",";
            temp2 = temp2 + i + "|1|" + color + ",";
            temp2 = temp2 + "2|" + i + "|" + color + ",";
            temp2 = temp2 + i + "|2|" + color + ",";
        }
        x = 0;
        while (x > -2) {
            y = 0;
            while (y > -2) {
                temp = "";
                for (var i = 1; i <= num; i += 2) {
                    temp = temp + "0|" + (tb[4] + y - i - 1) + "|" + color + ",";
                    temp = temp + (tb[4] + x) + "|" + i + "|" + color + ",";
                    temp = temp + (tb[4] + x) + "|" + (tb[4] + y - i - 1) + "|" + color + ",";
                    temp = temp + (tb[4] + x - i - 1) + "|0|" + color + ",";
                    temp = temp + i + "|" + (tb[4] + y) + "|" + color + ",";
                    temp = temp + (tb[4] + x - i - 1) + "|" + (tb[4] + y) + "|" + color + ",";
                    temp = temp + "1|" + (tb[4] + y - i - 1) + "|" + color + ",";
                    temp = temp + (tb[4] + x - 1) + "|" + i + "|" + color + ",";
                    temp = temp + (tb[4] + x - 1) + "|" + (tb[4] + y - i - 1) + "|" + color + ",";
                    temp = temp + (tb[4] + x - i - 1) + "|1|" + color + ",";
                    temp = temp + i + "|" + (tb[4] + y - 1) + "|" + color + ",";
                    temp = temp + (tb[4] + x - i - 1) + "|" + (tb[4] + y - 1) + "|" + color + ",";
                }
                temp = temp + temp2 + "0|0|" + color;
                arr1 = temp.split(",");
                var arr2 = new Array();
                for (var i = 0; i < arr1.length - 1; i++) {
                    arr2[i] = new Array();
                    temp3 = arr1[i].split("|");
                    arr2[i] = [Number(temp3[0]), Number(temp3[1]), temp3[2]];
                }
                try {
                    p = images.findMultiColors(img, color, arr2, {
                        region: [tb[0], tb[1], tb[2] - tb[0], tb[3] - tb[1]],
                        threshold: (Math.floor(k / 10) * 16 + k % 10)
                    });
                    if (p) {
                        img.recycle();
                        return p.x
                    }
                } catch (error) {
                    log("识别失败，错误原因：" + error, true);
                    return -1;
                }
                y = --y;
            }
            x = --x;
        }
    }
    try {
        img.recycle();
    } catch (error) {
        log("识别失败，错误原因：" + error, true);
    }
    return -1;
}

function 过滑块_Android7(x1, y1, x2, y2, time) {
    var obj = {}
    for (let i = 0; i < 1; i++) {
        let index = '序号' + i
        obj[index] = []
        obj[index].push(0)
        obj[index].push(time)
        obj[index].push([x1, y1]);
        obj[index].push([x2 * 0.8, y1 + random(-20, 20)]);
        obj[index].push([x2 * 0.99, y2 + random(-20, 20)]);
        obj[index].push([x2, y2 + random(-20, 20)]);
        obj[index].push([x2, y2 + 60]);
    }
    return gestures(obj['序号0'])
}

function aw打开app(参数1) {
    launchApp(参数1)
    aw找文字节点(参数1, 0)
}
function aw点击输入(password, 参数2) {
    let strArr = password.replace(/(.)(?=[^$])/g, "$1,").split(",");
    for (let item of strArr) {
        log(item)
        var 我的
        我的 = text(item).visibleToUser(true).findOne(600);
        if (我的 != null) {
            全能点击(我的.bounds().centerX(), 我的.bounds().centerY());
            sleep(参数2);
        }

    }
}

function whetherRoot() {
    threads.start(function () {
        log('判断是否root')
        try {
            click(2000, 2000)
            是否root = false
            log('安卓7+')
        } catch (error) {
            是否root = true
            log(error)
            log('安卓7-')
        }
    })
}
function 全能滑动(参数1, 参数2, 参数3, 参数4, 参数5) {
    if (是否root == true) {
        Swipe(参数1, 参数2, 参数3, 参数4, 参数5)
    } else {
        swipe(参数1, 参数2, 参数3, 参数4, 参数5)
    }
}
function 全能点击(参数1, 参数2) {
    try {
        if (是否root == true) {
            Tap(参数1, 参数2)
        } else {
            click(参数1, 参数2)
        }
    } catch (error) {
        log("识别失败，错误原因：" + error);
        return false
    }
}

function aw找点(参数1, 参数2, 参数3) {
    var 我的
    if (参数3 < 1) {
        我的 = text(参数1).visibleToUser(true).findOne(600);
    } else {
        我的 = text(参数1).visibleToUser(true).findOne(参数3 * 1000);
    }
    if (我的 != null) {
        switch (true) {
            case 参数2 == 0:
                全能点击(我的.bounds().centerX(), 我的.bounds().centerY());
                return true
            case 参数2 == 1:
                log(我的.bounds().centerX(), 我的.bounds().centerY());
                return true
            case 参数2 == 2:
                return [我的.bounds().centerX(), 我的.bounds().centerY()]
            default:
                var aw数据后 = 参数2.split(",");
                全能点击(我的.bounds().centerX() + (aw数据后[0] * 1), 我的.bounds().centerY() + (aw数据后[1] * 1));
                return true
        }
    } else {
        return false

    }
}

function aw找desc(参数1, 参数2, 参数3) {
    var 我的
    if (参数3 < 1) {
        我的 = desc(参数1).visibleToUser(true).findOne(600);
    } else {
        我的 = desc(参数1).visibleToUser(true).findOne(参数3 * 1000);
    }
    if (我的 != null) {
        switch (true) {
            case 参数2 == 0:
                全能点击(我的.bounds().centerX(), 我的.bounds().centerY());
                return true
            case 参数2 == 1:
                log(我的.bounds().centerX(), 我的.bounds().centerY());
                return true
            case 参数2 == 2:
                return [我的.bounds().centerX(), 我的.bounds().centerY()]
            default:
                var aw数据后 = 参数2.split(",");
                全能点击(我的.bounds().centerX() + (aw数据后[0] * 1), 我的.bounds().centerY() + (aw数据后[1] * 1));
                return true
        }
    } else {
        return false

    }
}


function aw找id(参数1, 参数2, 参数3) {
    var 我的
    if (参数3 < 1) {
        我的 = id(参数1).visibleToUser(true).findOne(600);
    } else {
        我的 = id(参数1).visibleToUser(true).findOne(参数3 * 1000);
    }
    if (我的 != null) {
        switch (true) {
            case 参数2 == 0:
                全能点击(我的.bounds().centerX(), 我的.bounds().centerY());
                return true
            case 参数2 == 1:
                log(我的.bounds().centerX(), 我的.bounds().centerY());
                return true
            case 参数2 == 2:
                return [我的.bounds().centerX(), 我的.bounds().centerY()]
            default:
                var aw数据后 = 参数2.split(",");
                全能点击(我的.bounds().centerX() + (aw数据后[0] * 1), 我的.bounds().centerY() + (aw数据后[1] * 1));
                return true
        }

    } else {
        return false
    }
}

function awcontrol() {

    try {
        var 方式, 查找位数, 找秒方式 = false
        if (isNaN(arguments[2]) == false) {
            if (arguments[2] < 100) {
                找秒方式 = false
                查找位数 = arguments[2]
                if (arguments[3] != "id" && arguments[3] != "text" && arguments[3] != "desc") {
                    方式 = "text"
                } else {
                    方式 = arguments[3]
                }
            } else {
                找秒方式 = true
                查找位数 = arguments[2]
                if (arguments[3] != "id" && arguments[3] != "text" && arguments[3] != "desc") {
                    方式 = "text"
                } else {
                    方式 = arguments[3]
                }
            }
        } else {
            找秒方式 = false
            查找位数 = 0
            if (arguments[2] != "id" && arguments[2] != "text" && arguments[2] != "desc") {
                方式 = "text"
            } else {
                方式 = arguments[2]
            }
        }
        var 内容分析 = arguments[0]
        var 控件
        log("查找:" + arguments[0])
        if (找秒方式 == false) {
            if (方式 == "id") {
                控件 = idMatches(内容分析).visibleToUser(true).findOnce(查找位数);
            } else if (方式 == "desc") {
                控件 = descMatches(内容分析).visibleToUser(true).findOnce(查找位数);
            } else {
                控件 = textMatches(内容分析).visibleToUser(true).findOnce(查找位数);
            }
        } else {
            // log("查找位数:" + 查找位数)
            if (方式 == "id") {
                控件 = idMatches(内容分析).visibleToUser(true).findOne(查找位数);
            } else if (方式 == "desc") {
                控件 = descMatches(内容分析).visibleToUser(true).findOne(查找位数);
            } else {
                控件 = textMatches(内容分析).visibleToUser(true).findOne(查找位数);
            }
        }

        if (控件) {
            let t = 控件.text()
            let tid = 控件.id()
            let x = 控件.bounds().centerX()
            let y = 控件.bounds().centerY()
            switch (true) {
                case arguments[1] == 0:
                    全能点击(x, y);
                    return true
                case arguments[1] == 1:
                    log(x, y);
                    return true
                case arguments[1] == 2:
                    return [x, y]
                case arguments[1] == 3:
                    return t
                case arguments[1] == 4:
                    return tid
                case arguments[1] == 5:
                    return 控件
                case arguments[1] == 6:
                    let pNode = 控件.parent()
                    return pNode
                default:
                    var aw数据后 = arguments[1].split(",");
                    全能点击(x + (aw数据后[0] * 1), y + (aw数据后[1] * 1));
                    return true
            }
        } else {
            return false
        }
    } catch (error) {
        log("识别失败，错误原因：" + error);
        return false
    }
}
/*
var 位置 = 找文字节点("关注", 2,0)
log(位置[1])
log(找文字节点("抖音", 1, 0,false))//模糊查找
*/
function aw找文字节点() {
    try {
        let arr = packageNameMatches(/.*/).visibleToUser(true).find()
        let 数量 = 0
        let regexp = '/^' + arguments[0] + '$/';
        log("aw找文字节点:" + arguments[0])
        if (arguments.length - 1 >= 3) {
            if (arguments[3] == false) { regexp = '/.*' + arguments[0] + '.*/' }
        }
        if (!arr.empty()) {
            for (let item of arr) {
                let t = item.text() || item.desc()
                if (eval(regexp).test(t)) {
                    let t = item.text()
                    let x = item.bounds().centerX()
                    let y = item.bounds().centerY()
                    if (arguments.length - 1 == 2) {
                        if (数量 >= arguments[2]) {
                            switch (true) {
                                case arguments[1] == 0:
                                    全能点击(x, y);
                                    return true
                                case arguments[1] == 1:
                                    log(x, y);
                                    return true
                                case arguments[1] == 2:
                                    return [x, y]
                                default:
                                    var aw数据后 = 参数2.split(",");
                                    全能点击(x + (aw数据后[0] * 1), y + (aw数据后[1] * 1));
                                    return true
                            }
                        } else {
                            数量 = 数量 + 1
                        }
                    } else {
                        switch (true) {
                            case arguments[1] == 0:
                                全能点击(x, y);
                                return true
                            case arguments[1] == 1:
                                log(x, y);
                                return true
                            case arguments[1] == 2:
                                return [x, y]
                            default:
                                var aw数据后 = arguments[1].split(",");
                                全能点击(x + (aw数据后[0] * 1), y + (aw数据后[1] * 1));
                                return true
                        }
                    }

                }
            }
        }
        return false

    } catch (error) {
        log("识别失败，错误原因：");
        return false

    }
}

/*
log(文件写入("/sdcard/测试.txt",123));  //输入文本
*/
function aw文件写入() {
    if (arguments.length - 1 == 1) {
        if (files.createWithDirs(arguments[0])) {
            files.append(arguments[0], arguments[1]);
        } else {
            files.append(arguments[0], "\r\n" + arguments[1]);
        }
        return true
    } else {
        toastLog("参数错误")
        return false
    }
}
/*
log(缓存配置("t"))//读出
 缓存配置("t",1)//写入
*/
function aw缓存配置() {
    var storag = storages.create("配置参数")
    if (arguments.length - 1 == 1) {
        storag.put(arguments[0], arguments[1]);
        return true
    } else {
        return storag.get(arguments[0])
    }
}

//md5加密
function getMd5(string) {
    return java.math.BigInteger(1, java.security.MessageDigest.getInstance("MD5").digest(java.lang.String(string).getBytes())).toString(16);
};
/*
    log(定时判断("t")) //初始
    log(定时判断("t",120)) //定时判断
*/
function aw定时判断() {
    var t = +new Date() / 1000
    if (arguments.length - 1 == 1) {
        if (+new Date() / 1000 - aw缓存配置(arguments[0] + "定时") * 1 >= arguments[1] * 1) {
            if (arguments[0] == "app定时") { aw缓存配置("还剩时间", 0) }
            toastLog(arguments[0] + "已超时")
            floatyLog(arguments[0] + "已超时")
            return true
        } else {
            var 取整 = (+new Date() / 1000 - aw缓存配置(arguments[0] + "定时") * 1) / 60
            var 刚刚 = ~~取整
            if (aw缓存配置(arguments[0] + "刚刚定时") != 刚刚) {
                aw缓存配置(arguments[0] + "刚刚定时", 刚刚)
                取整 = arguments[1] / 60 - 刚刚
                if (arguments[0] == "app定时") { aw缓存配置("还剩时间", 取整) }
                floatyLog(arguments[0] + ":" + ~~取整 + "分钟")
                toastLog(arguments[0] + ":" + ~~取整 + "分钟")
            }
            return false
        }
    } else {
        aw缓存配置(arguments[0] + "刚刚定时", 0)
        aw缓存配置(arguments[0] + "定时", t)
        return true
    }
}

function aw随机(参数1, 参数2) { return random(参数1, 参数2) }
function aw数组长度(参数1) { return Object.keys(参数1).length - 1 }
//log(查找字符串("zxcv","xc"))
function aw查找字符串(参数1, 参数2) { return 参数1.indexOf(参数2) }
//log(替换字符串("asdfgas","as","ss"))//原字符串,查找字符串,替换字符串
function aw替换字符串() {
    var w = arguments[0]
    let regexp = '/' + arguments[1] + '/g';
    return w.replace(eval(regexp), arguments[2])
}
//log(删除第一行("/sdcard/测试.txt"))//路径
function aw删除第一行() {
    //删除第一行
    var path = arguments[0];//txt文本路径
    var reg = /^\s+|s+$/g; //匹配无效空白行
    var txt = files.read(path).replace(reg, "").split("\n");
    let ret_text = txt[0];
    log(ret_text.length);
    if (txt != "") {
        txt.splice(0, 1); //删除
        files.write(path, txt.join("\n"));
        if (ret_text.length > 0) {
            return true
        };
    } else {
        return false
    };
    file.close();
};
/**
 * 获取随机字符串
 * @param {number} count 随机字符个数
 * @param {number} mode 1:0-9   2:a-z   4:A-Z       (默认1+2+4)
 * @return {string} 返回字符串
 */
function RndStr(count, mode) {
    if (Number(count) <= 0) { return null }
    if (mode == undefined) {
        mode = 7
    }
    var str = ""
    var numarr = ['0', '1', '2', '3', '4', '5', '6', '7', '8', '9']
    var lowarr = ['a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z']
    var upparr = ['A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z']
    switch (mode) {
        case 1:
            for (let i = 0; i < count; i++) {
                let pos = random(0, numarr.length - 1)
                str += numarr[pos]
            }
            break;
        case 2:
            for (let i = 0; i < count; i++) {
                let pos = random(0, lowarr.length - 1)
                str += lowarr[pos]
            }
            break;
        case 4:
            for (let i = 0; i < count; i++) {
                let pos = random(0, upparr.length - 1)
                str += upparr[pos]
            }
            break;
        case 3:
            var arr = numarr.concat(lowarr);
            for (let i = 0; i < count; i++) {
                let pos = random(0, arr.length - 1)
                str += arr[pos]
            }
            break;
        case 5:
            var arr = numarr.concat(upparr);
            for (let i = 0; i < count; i++) {
                let pos = random(0, arr.length - 1)
                str += arr[pos]
            }
            break;
        case 6:
            var arr = lowarr.concat(upparr);
            for (let i = 0; i < count; i++) {
                let pos = random(0, arr.length - 1)
                str += arr[pos]
            }
            break;
        case 7:
            var arr = lowarr.concat(upparr);
            var arr2 = arr.concat(numarr);
            for (let i = 0; i < count; i++) {
                let pos = random(0, arr2.length - 1)
                str += arr2[pos]
            }
            break;
        default:
            str = null;
            break;
    }
    return str;
}

function floatyControlInit() {
    importClass(android.widget.Toast);
    importClass(android.animation.ObjectAnimator);
    importClass(android.animation.AnimatorSet);
    importClass(android.view.animation.BounceInterpolator);
    Script_isRunning = false; //脚本是否正在运行
    var btn_ott = true;//悬浮按钮初始化左右停靠方向 false:左 true:右
    data = {
        logo: {
            ico: "@drawable/ic_adb_black_48dp", bg: "#FF0000", tint: "#FFD700"
        },
        open: { ico: "@drawable/ic_play_arrow_black_48dp", bg: "#40a5f3", tint: "#ffffff" },
        stop: { ico: "@drawable/ic_stop_black_48dp", bg: "#ee534f", tint: "#ffffff" },
        openConsole: { ico: "@drawable/ic_visibility_black_48dp", bg: "#00FF7F", tint: "#ffffff" },
        closeConsole: { ico: "@drawable/ic_visibility_off_black_48dp", bg: "#000000", tint: "#ffffff" },
        close: { ico: "@drawable/ic_clear_black_48dp", bg: "#fbd834", tint: "#ffffff" }
    };
    var animation_state = false;
    var menu_state = false;
    var o2s = false;
    var oConsole2s = true;
    var dataView = new Array();
    var openview = {};
    var logoView = {};
    var menu_X = new Array();
    const w = device.width;
    const h = device.height;
    var menu_time = 0;
    var commState = false;
    var hideX = 0;
    var hideY = 0;
    var butLogoLayout = (function () {//构造自定义控件
        util.extend(butLogoLayout, ui.Widget);
        function butLogoLayout() {
            ui.Widget.call(this);
            this.defineAttr("src", (view, attr, value, defineSetter) => {
                view._img.attr("src", value);
            });
            this.defineAttr("tint", (view, attr, value, defineSetter) => {
                view._img.attr("tint", value);
            });
            this.defineAttr("bg", (view, attr, value, defineSetter) => {
                view._bg.attr("cardBackgroundColor", value);
            });
            this.defineAttr("onClick", (view, name, defaultGetter) => {
                return this._onClick;
            }, (view, name, value, defaultSetter) => {
                this._onClick = value;
                value == "logo" ? logoView = view : dataView[dataView.length] = view;
                if (value == "open") openview = view;
            });
        }
        var renderStr = '\
            <frame id="_on" w="40" h="40">\
                <card id="_bg" w="40" h="40" cardCornerRadius="20" cardBackgroundColor="#99ffffff"\
                    cardElevation="0" foreground="?selectableItemBackground" gravity="center" >\
                    <img id="_img" w="28" src="#ffffff" circle="true" />\
                </card>\
            </frame>';
        butLogoLayout.prototype.render = function () {
            return renderStr;
        };
        butLogoLayout.prototype.onViewCreated = function (view) {
            view.on("click", () => {
                if (this._onClick == "open" && !o2s) animation_menu();
                // if (this._onClick == "closeConsole" && !oConsole2s) animation_menu();
                if (this._onClick == "open") open2stop(view);
                if (this._onClick == "closeConsole") openCosole2Close(view);
                if (this._onClick == "open") {
                    o2s ? comm("open") : comm("stop");
                }
                if (this._onClick == "closeConsole") {
                    oConsole2s ? comm("openConsole") : comm("closeConsole");
                }
                if (this._onClick == "close") exit();
            });
        };
        ui.registerWidget("butLogo-layout", butLogoLayout);
        return butLogoLayout;
    })();
    const scale = context.getResources().getDisplayMetrics().density;
    var dp2px = function (dp) {//DP转PX
        return Math.floor(dp * scale + 0.5);
    }
    var px2dp = function (px) {//PX转DP
        return Math.floor(px / scale + 0.5);
    }
    if (data.btn_R % 2 == 1) data.btn_R++;
    const _x = dp2px(10);

    var w_menuStr = '\
        <frame id="menu" w="{{48*7}}" h="40" clipChildren="false" visibility="gone" >\
            <butLogo-layout src="{{data.close.ico}}" bg="{{data.close.bg}}" tint="{{data.close.tint}}" onClick="close" layout_gravity="center" />\
            <butLogo-layout src="{{data.closeConsole.ico}}" bg="{{data.closeConsole.bg}}" tint="{{data.closeConsole.tint}}" onClick="closeConsole" layout_gravity="center" />\
            <butLogo-layout src="{{data.open.ico}}" bg="{{data.open.bg}}" tint="{{data.open.tint}}" onClick="open" layout_gravity="center" />\
        </frame>';
    w_menu = floaty.rawWindow(w_menuStr);

    var w_logoStr = '<butLogo-layout id="_btn" src="{{data.logo.ico}}" bg="{{data.logo.bg}}" tint="{{data.logo.tint}}" onClick="logo" alpha="{{0.45}}" visibility="invisible" />';
    w_logo = floaty.rawWindow(w_logoStr);

    var w_logo_aStr = '<butLogo-layout id="_btn" src="{{data.logo.ico}}" bg="{{data.logo.bg}}" tint="{{data.logo.tint}}" onClick="logo" alpha="0" />';
    w_logo_a = floaty.rawWindow(w_logo_aStr);

    w_logo_a.setSize(-1, -1);
    w_logo_a.setTouchable(false);
    menu_X[0] = [];
    menu_X[0][0] = parseInt(dp2px(48 * 3));
    menu_X[0][1] = parseInt(dp2px(48 * 2));
    menu_X[0][2] = parseInt(dp2px(48 * 1));
    menu_X[1] = [];
    menu_X[1][0] = 0 - menu_X[0][2];
    menu_X[1][1] = 0 - menu_X[0][1];
    menu_X[1][2] = 0 - menu_X[0][0];
    data__ = false;
    id_time_0 = setInterval(() => {
        if (w_logo._btn.getWidth() && !data__) {
            data__ == true;
            getScreenDirection();
            setTimeout(() => {
                ui.run(() => { w_logo._btn.attr("visibility", "visible") });
            }, 50)
            clearInterval(id_time_0);
        }
    }, 100);

    function getScreenDirection() {
        let X = 0;
        btn_ott ? X = w - dp2px(40) + _x : X = 0 - _x;
        setTimeout(function () {
            ui.run(() => {
                w_logo.setPosition(X, h * 0.7) //设置悬浮位置
            })
        }, 50);
    }

    function animation_menu(event, E) {
        if (!menu_state && E == undefined) {
            let X = 0;
            let Y = w_logo.getY();
            btn_ott ? X = w - dp2px(48 * 3.5 + (40 / 2)) + _x : X = 0 - dp2px(48 * 3.5) + dp2px(40 / 2) - _x;
            w_menu.setPosition(X, Y);
            ui.run(() => {
                w_logo._btn.attr("alpha", "1")
            })
        }
        setTimeout(function () {
            let animationX = [];
            animation_state = true;
            ui.run(() => {
                E != undefined ? w_menu.menu.attr("alpha", "0") : w_menu.menu.attr("visibility", "visible")
            });
            btn_ott ? e = 1 : e = 0;
            if (menu_state) {
                for (let i = 0; i < dataView.length; i++) {
                    animationX[i] = ObjectAnimator.ofFloat(dataView[i]._on, "translationX", menu_X[e][i], 0);
                }
            } else {
                for (let i = 0; i < dataView.length; i++) {
                    animationX[i] = ObjectAnimator.ofFloat(dataView[i]._on, "translationX", 0, menu_X[e][i]);
                }
            }
            let animation = [];
            for (let i = 0; i < animationX.length; i++) {
                animation[animation.length] = animationX[i];
            }
            set = new AnimatorSet();
            set.playTogether(animation);
            set.setDuration(200);
            set.start();
            setTimeout(function () {
                ui.run(() => {
                    if (menu_state) w_logo._btn.attr("alpha", 0.45);
                    animation_state = false;
                    menu_state ? (menu_state = false, w_menu.menu.attr("visibility", "gone"), w_menu.menu.attr("alpha", "1")) : menu_state = true
                })
            }, 200);
        }, 50);
    }

    function animation_port(event) {//按钮停靠动画
        animation_state = true;
        let X = []; PX = 0; animator = {}, animatorY = {}, animatorA = {};
        btn_ott ? (PX = w - dp2px(40) + dp2px(parseInt((px2dp(w_logo._btn.getWidth())) / 2)) - dp2px(40 / 2) + _x, X = [windowX + (event.getRawX() - x), PX]) : (PX = 0 + dp2px(parseInt((px2dp(w_logo._btn.getWidth())) / 2)) - dp2px(40 / 2) - _x, X = [windowX + (event.getRawX() - x), PX]);
        w_logo_a._btn.attr("visibility", "visible");
        animator = ObjectAnimator.ofFloat(w_logo_a._btn, "translationX", X);
        animatorY = ObjectAnimator.ofFloat(w_logo_a._btn, "translationY", w_logo.getY(), w_logo.getY());
        animatorA = ObjectAnimator.ofFloat(w_logo._btn, "alpha", 0, 0);
        animatorA1 = ObjectAnimator.ofFloat(w_logo_a._btn, "alpha", 0.45, 0.45);
        mTimeInterpolator = new BounceInterpolator();
        animator.setInterpolator(mTimeInterpolator);
        set = new AnimatorSet();
        set.playTogether(
            animator, animatorY, animatorA, animatorA1
        )
        set.setDuration(300);
        set.start();
        setTimeout(function () {
            w_logo.setPosition(PX, windowY + (event.getRawY() - y))
        }, 300 / 2);
        setTimeout(function () {
            ui.run(() => {
                w_logo._btn.attr("alpha", 0.45)
                w_logo_a._btn.attr("alpha", "0")
                w_logo_a._btn.attr("visibility", "invisible")
                z = (Math.round(w_logo.getY() / h * 100) / 100)
                setTimeout(function () {
                    ui.run(() => {
                        w_logo._btn.attr("alpha", 0.45)
                    });
                }, 10);
                animation_state = false;
            })
        }, 300 + 10);
    }

    var x = 0, y = 0;
    var windowX, windowY;
    var yd = false;
    w_logo._btn.setOnTouchListener(function (view, event) {
        if (animation_state) { return true }
        switch (event.getAction()) {
            case event.ACTION_DOWN:
                x = event.getRawX();
                y = event.getRawY();
                windowX = w_logo.getX();
                windowY = w_logo.getY();
                downTime = new Date().getTime();
                return true
            case event.ACTION_MOVE:
                if (menu_state) { return true }
                if (!yd) {
                    if (Math.abs(event.getRawY() - y) > 30 || Math.abs(event.getRawX() - x) > 30) { view.attr("alpha", "1"); yd = true }
                } else {
                    w_logo.setPosition(windowX + (event.getRawX() - x), windowY + (event.getRawY() - y));
                }
                return true
            case event.ACTION_UP:
                if (animation_state) { return }
                if (Math.abs(event.getRawY() - y) < 30 && Math.abs(event.getRawX() - x) < 30) {
                    animation_menu(event)
                } else if (!menu_state) {
                    windowX + (event.getRawX() - x) < w / 2 ? btn_ott = false : btn_ott = true;
                    animation_port(event)
                }
                yd = false;
                return true
        }
        return true
    });

    function openCosole2Close(view, da) {//打开关闭日志切换
        if (da != undefined) {
            da ? oConsole2s = false : oConsole2s = true;
        }
        let _data;
        let animatior;
        if (oConsole2s) {
            _data = data["openConsole"]
            oConsole2s = false
            animatior = ObjectAnimator.ofInt(
                view._bg, "cardBackgroundColor", colors.parseColor(data.closeConsole.bg), colors.parseColor(data.openConsole.bg)
            );
        } else {
            _data = data["closeConsole"]
            oConsole2s = true
            animatior = ObjectAnimator.ofInt(
                view._bg, "cardBackgroundColor", colors.parseColor(data.openConsole.bg), colors.parseColor(data.closeConsole.bg)
            );
        }
        animatior.setDuration(300);
        animatior.setEvaluator(new android.animation.ArgbEvaluator());
        animatior.start();
        ui.run(() => {
            view._img.attr("src", _data.ico);
            view._img.attr("tint", _data.tint);
        });
    }

    function open2stop(view, da) {//开始停止按钮图标切换
        if (da != undefined) {
            da ? o2s = false : o2s = true;
        }
        let _data;
        let animatior;
        if (o2s) {
            _data = data["open"];
            o2s = false;
            animatior = ObjectAnimator.ofInt(
                view._bg, "cardBackgroundColor", colors.parseColor(data.stop.bg), colors.parseColor(data.open.bg)
            );
        } else {
            _data = data["stop"];
            o2s = true;
            animatior = ObjectAnimator.ofInt(
                view._bg, "cardBackgroundColor", colors.parseColor(data.open.bg), colors.parseColor(data.stop.bg)
            );
        }
        animatior.setDuration(300);
        animatior.setEvaluator(new android.animation.ArgbEvaluator());
        animatior.start();
        ui.run(() => {
            view._img.attr("src", _data.ico);
            view._img.attr("tint", _data.tint);
        });
    }
    floatyControlHide = function () {//隐藏悬浮控制
        log('隐藏悬浮控制');
        ui.run(() => {
            hideX = w_logo.getX(); //隐藏时X
            hideY = w_logo.getY();//隐藏时Y
            w_logo.setPosition(3000, 3000);
        })
    }
    floatyControlShow = function () {//显示悬浮控制
        log('显示悬浮控制');
        ui.run(() => {
            w_logo.setPosition(hideX, hideY)
        })
    }
    function comm(msg) {
        switch (msg) {
            case "open":
                Script_isRunning = true;
                mainthread = threads.start(function () {
                    toastLog('[脚本启动]');
                    开启脚本();
                })
                break;
            case "stop":
                Script_isRunning = false;
                toastLog('[脚本暂停]');
                device.vibrate(800);
                threads.shutDownAll();
                break;
            case "openConsole":
                toastLog('[显示日志]');
                try { floatyLogShow() } catch (error) { }
                break;
            case "closeConsole":
                toastLog('[隐藏日志]');
                try { floatyLogHide() } catch (error) { }
                break;
            case "close":
                toastLog('[脚本退出]');
                exit();
                break;
        }
    }
}