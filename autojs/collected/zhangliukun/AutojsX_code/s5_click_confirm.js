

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
    sleep(1000);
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
press(allBtnBounds.left, allBtnBounds.top, 100);