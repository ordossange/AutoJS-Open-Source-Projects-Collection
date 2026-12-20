//step 2
function step2(){
    var tmp = text("专享活动").findOne(6000).parent().findByText("全部")
    if(tmp == null){
        console.log("没有")
    }else{
        // console.log(text("专享活动").findOne(6000).parent().chi)
        text("专享活动").findOne(6000).parent().parent().children().forEach(function(child){
            log(child.className());
        });
        log(text("专享活动").findOne(6000).parent().parent().findByText("全部").size());
    }
    
    let allBtn = text("专享活动").findOne(6000).parent().parent().findByText("全部").get(0).parent();
    let allBtnBounds = allBtn.bounds();
    console.log(allBtnBounds.centerX(), allBtnBounds.centerY());
    press(allBtnBounds.left, allBtnBounds.top, 100);
}

// step 3
function step3(){
    console.log('开始搜索可点击的免费抽按钮');
    let btn = text("免费抽").findOne(3000);
    if(btn){
        let bounds = btn.bounds();
        click(bounds.centerX(), bounds.centerY());
        let isOk = text('免费试活动详情').findOne(3000);
        if(isOk){
                
            let bmBtn = text("我要报名").findOne(4000);
            if(bmBtn){
                console.log('点击免费抽按钮成功');
                bmBtnBounds = bmBtn.bounds();
                console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
                click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
            }else{
                let wybmBtn = text("已报名,看看其他活动").findOne();
                
                if(wybmBtn){
                    wybmBtnBounds = wybmBtn.bounds();
                    console.log('已报名，返回免费试首页');
                    click(wybmBtnBounds.centerX(),wybmBtnBounds.centerY());
                    step2();
                }
            }
        }else{
                console.log('点击免费抽按钮失败');
        }
    }else{
            console.log('没有找到免费抽按钮');
    }
}

function step4(){
    // step 4
    let isOk = text('免费试活动详情').findOne(3000);
    if(isOk){
            
            let bmBtn = text("我要报名").findOne(1000);
            if(bmBtn){
                console.log('点击免费抽按钮成功');
                // var result = bmBtn.click();
                // console.log(result);
                bmBtnBounds = bmBtn.bounds();
                console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
                click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
                sleep(1000);
                let know_tips = className("android.widget.TextView").text("知道啦，继续报名").findOnce();
                if(know_tips){
                    know_tips_Bounds = know_tips.bounds();
                    console.log(know_tips_Bounds.centerX(), know_tips_Bounds.centerY());
                    press(know_tips_Bounds.centerX(), know_tips_Bounds.centerY(), 1);
                }else{
                    log("know_tips is null")
                }
            }else{
                let wybmBtn = text("已报名,看看其他活动").findOne();
                if(wybmBtn){
                    console.log('已报名，返回免费试首页');
                    let wybmBtn_bounds = wybmBtn.bounds()
                    click(wybmBtn_bounds.centerX(), wybmBtn_bounds.centerY());
                    step2();
                }
            }
    }else{
        console.log('点击免费抽按钮失败');
    }
}

function step5(){
    // step 5
    let houbuchoujiang = className("android.widget.TextView").text("请选择门店").findOnce();
    
    if(houbuchoujiang){
        log("找到选择门店文字");
        let hbcj_fly = houbuchoujiang.parent();
        log(hbcj_fly.className(), hbcj_fly.clickable());
        let hbcj_fly_bounds = hbcj_fly.bounds();
        log(hbcj_fly_bounds.centerX(), hbcj_fly_bounds.centerY());
        // press(hbcj_fly_bounds.centerX(),hbcj_fly_bounds.centerY(),1);
        click(hbcj_fly_bounds.centerX(),hbcj_fly_bounds.centerY());
        // hbcj_fly.click(hbcj_fly_bounds.centerX(), hbcj_fly_bounds.centerY());
        // var click = hbcj_fly.click();
        // log(click);
        sleep(300);
        let scrollview = className("android.widget.ScrollView").find()[2];
        if(scrollview){
            let first_item = scrollview.children()[0].children()[0].children()[0];
            first_item_bounds = first_item.bounds();
            log(first_item_bounds.centerX(), first_item_bounds.centerY());
            click(first_item_bounds.centerX(),first_item_bounds.centerY());
        }
    }else{
        log("没有选择门店操作");
    }
    
    
    className("android.view.View").clickable(true).findOne().click();
    
    let allBtn = className("android.widget.TextView").text("确认报名").findOne().parent();
    let allBtnBounds = allBtn.bounds();
    console.log(allBtnBounds.centerX(), allBtnBounds.centerY());
    press(allBtnBounds.left, allBtnBounds.top, 1);
}

function step6(){
    // step 6
    sleep(500);
    lookmoreBtn = className("android.widget.TextView").text("查看更多活动").findOne(300);
    lbtn_bounds = lookmoreBtn.bounds();
    press(lbtn_bounds.centerX(), lbtn_bounds.centerY(), 100);
    sleep(500);
    step3();
    step4();
    step5();
}

while(1){
    step2();
    sleep(100);
    step3();
    step4();
    step5();
    step6();
}