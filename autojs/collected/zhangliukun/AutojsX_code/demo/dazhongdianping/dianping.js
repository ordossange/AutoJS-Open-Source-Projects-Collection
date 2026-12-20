var find_time = 300;
var long_find_time = 1000;
var sleep_time = 800;
var run_epoch = 1000000;

function part_click_all(){
    var target = text("全部").findOne(find_time)

    console.log(target)

    let allBtn = target.parent();
    let allBtnBounds = allBtn.bounds();
    console.log(allBtnBounds.centerX(), allBtnBounds.centerY());
    click(allBtnBounds.centerX(), allBtnBounds.centerY());
    sleep(sleep_time);
}

function part_click_mianfeichou(){
    console.log('开始搜索可点击的免费抽按钮');
    let btn = text("免费抽").findOne(find_time);
    if(btn){
        let bounds = btn.bounds();
        click(bounds.centerX(), bounds.centerY());
        sleep(sleep_time);
        return 0;
    }else{
        console.log('VIP专享活动报名全部完成');
        var backImg = text("VIP专享活动").findOne(10).parent().findOne(className("android.widget.ImageView"));
        if(backImg){
            let bounds = backImg.bounds();
            click(bounds.centerX(), bounds.centerY());
            sleep(sleep_time);
            console.log('点击返回按钮');
        }else{
            click(screen_width/2, screen_height/2);
            console.log('随便点击item返回');
        }
        return 1;
    }
}

function part_click_mianfeishihuodongxiangqing(){
    let bmBtn = text("我要报名").findOne(find_time);
    if(bmBtn){
        console.log('点击免费抽按钮成功');
        bmBtnBounds = bmBtn.bounds();
        console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
        click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
        sleep(sleep_time);
    }else{
        let contiueReg = text("已报名,看看其他活动").findOne(find_time);
        if (contiueReg){
            contiueRegBounds = contiueReg.bounds();
            console.log(contiueRegBounds.centerX(), contiueRegBounds.centerY());
            click(contiueRegBounds.centerX(), contiueRegBounds.centerY());
            sleep(sleep_time);
        }
    }
}

function part_click_querenbaomingxinxi(){

    console.log('查找是否参加候补按钮');
    let checkBtn = className("android.widget.TextView").text("未参加").findOne(find_time);
    if(checkBtn){
        checkBtnBounds = checkBtn.bounds();
        console.log(checkBtnBounds.right);
        sleep(sleep_time);
        click(checkBtnBounds.right + 100, checkBtnBounds.centerY());
        console.log('点击参加候补');
        sleep(sleep_time);
    }else{
        console.log('没有找到');
    }
    
    console.log('查找选择门店按钮');
    let checkBtn2 = className("android.widget.TextView").text("请选择门店").findOne(find_time);
    if(checkBtn2){
        checkBtnBounds = checkBtn2.bounds();
        console.log(checkBtnBounds.centerX(),checkBtnBounds.centerY());
        click(checkBtnBounds.centerX(),checkBtnBounds.centerY());
        sleep(sleep_time);
        return;
    }else{
        console.log('没有查找门店');
    }

    let check_img = className("android.widget.ImageView").clickable(true).depth(15).findOne(find_time);

    if(check_img){
        check_img_bounds = check_img.bounds();
        console.log(check_img_bounds.centerX(),check_img_bounds.centerY());
        //截图
        var img = captureScreen();
        console.log(img.getWidth(), img.getHeight());
        //获取在点(100, 100)的颜色值
        var color = images.pixel(img, check_img_bounds.centerX(), check_img_bounds.centerY());
        var need_check_agree = colors.toString(color) == "#ffffffff";
        
        if(need_check_agree){
            console.log("点击同意");
            click(check_img_bounds.centerX(),check_img_bounds.centerY());
            sleep(sleep_time);
        }
    }

    let bmBtn = text("确认报名").findOne(find_time);
    if(bmBtn){ 
        console.log('点击免费抽按钮成功');
        bmBtnBounds = bmBtn.bounds();
        console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
        click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
        sleep(sleep_time);
    }else{
        let wybmBtn = text("已报名,看看其他活动").findOne(find_time);
        if(wybmBtn){
            bmBtnBounds = wybmBtn.bounds();
            console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
            var stat = click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
            console.log('点击已报名,看看其他活动',stat);
        }
    }
}

function part_click_choose_sub_shop(){
    var target = textContains("距您").findOne(long_find_time).parent();
    bmBtnBounds = target.bounds();
    console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
    click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
    sleep(sleep_time);
}

function part_click_baomingjieguo(){
    let bmBtn = text("查看更多活动").findOne(find_time);
    if(bmBtn){
        console.log('点击查看更多活动');
        bmBtnBounds = bmBtn.bounds();
        console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
        click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
        sleep(sleep_time);
    }else{
        let okBtn = text("完成").findOne(find_time);
        if(okBtn){
            console.log('点击完成');
            bmBtnBounds = okBtn.bounds();
            console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
            click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
            sleep(sleep_time);
        }
    }
}

function part_click_quanbushangqu(){
    let bmBtn = text("全部商区").findOne(find_time);
    if(bmBtn){
        bmBtnBounds = bmBtn.bounds();
        console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY()+350);
        click(bmBtnBounds.centerX(), bmBtnBounds.centerY()+350);
        sleep(sleep_time);
    }
}

//请求横屏截图
requestScreenCapture(false);

var img_init = captureScreen();
var screen_height = img_init.getHeight();
var screen_width = img_init.getWidth();

run_count = 0;

sub_state = 0; // 1代表VIP免费抽抽完了，接下来抽普通的

for (let index = 0; index < run_epoch; index++) {
    var s1_p2 = text("VIP专享活动").findOne(10);
    var s1_p3 = text("免费试活动详情").findOne(10);
    var s1_p4 = text("确认报名信息").findOne(10);
    var s1_p5 = text("报名结果").findOne(10);
    var s1_p6 = text("选择分店").findOne(10);
    var s1_p7 = text("全部商区").findOne(10);

    if(s1_p7 && s1_p2 && sub_state ==0){
        console.log('全部活动 && VIP专享活动');
        part_click_all();
    }

    if(sub_state == 1 && s1_p7){
        console.log('全部商区');
        let btn = text("免费抽").findOne(find_time);
        if(!btn){
            console.log('没有免费抽了,结束循环');
            break;
        }
        part_click_quanbushangqu();
    }

    if (!s1_p7 && s1_p2){
        console.log('VIP专享活动');
        var stat = part_click_mianfeichou();
        sub_state = stat;

    }

    if(s1_p3 && !s1_p4){
        console.log('免费试活动详情');
        part_click_mianfeishihuodongxiangqing();
    }

    if(s1_p4 && !s1_p6){
        console.log('确认报名信息');
        part_click_querenbaomingxinxi();
    }

    if(s1_p5){
        console.log('报名结果');
        part_click_baomingjieguo();
    }

    if(s1_p6){
        console.log('选择分店');
        part_click_choose_sub_shop();
    }

    run_count += 1;
}