find_time = 2000;
find_time_short = 50;
sleep_time = 500;
var run_epoch = 1000000;

var click_loc_list = new Array()
click_loc_list[0] = new Array(300,700)
click_loc_list[1] = new Array(800,700)
click_loc_list[2] = new Array(300,1400)
click_loc_list[3] = new Array(800,1400)
click_loc_list[4] = new Array(300,2100)
click_loc_list[5] = new Array(800,2100)

function check_exists(item, item_name){
    if (item != null){
        log("找到了！",item_name);
        return true;
    }else{
        log("没有找到图标",item_name);
        return false;
    }
}

const variableToString = varObj => Object.keys(varObj)[0]

var listview_click_index = 0;

var scroll_state = true;

var scroll = null;

function p1_click(){
    if (!scroll){
        scroll = className("android.support.v7.widget.RecyclerView").depth(7).findOne();
    }
    found = check_exists(scroll, variableToString({scroll}));
    if (found){
        click_state = click(click_loc_list[listview_click_index][0], click_loc_list[listview_click_index][1]);
        log(click_state);
        if(click_state){
            listview_click_index += 1;
            if(listview_click_index >= click_loc_list.length){
                listview_click_index %= click_loc_list.length;
                scroll_state = scroll.scrollForward();
                log("scroll state",scroll_state);
            }
                
        }
        sleep(sleep_time);
    }else{
        log("not found listview!!");
    }

    return scroll_state;
}

function p2_click(){
    var btn_fsdy1000 = text("粉丝≥1000人可参与").findOne(find_time_short);
    var btn_fsdy1000_exists = check_exists(btn_fsdy1000, variableToString({btn_fsdy1000}));

    var btn_canyuchoujiang = text("参与抽奖").depth(1).findOne(find_time_short);
    var btn_canyuchoujiang_exists = check_exists(btn_canyuchoujiang, variableToString({btn_canyuchoujiang}));

    var btn_xiebiji = text("写笔记提升中奖概率").depth(1).findOne(find_time_short);
    var btn_xiebiji_exists = check_exists(btn_xiebiji, variableToString({btn_xiebiji}));

    if(btn_fsdy1000_exists || btn_xiebiji_exists){
        var img_back = className("android.widget.ImageView").depth(1).indexInParent(1).findOne(find_time_short);
        if(check_exists(img_back, variableToString({img_back}))){
            let img_back_Bounds = img_back.bounds();
            click_state = click(img_back_Bounds.centerX(), img_back_Bounds.centerY());
            log(click_state);
            sleep(sleep_time);
        }
    }

    if(!btn_fsdy1000_exists && !btn_xiebiji_exists){
        
        if(btn_canyuchoujiang_exists){
            let btn_canyuchoujiang_bounds = btn_canyuchoujiang.bounds();
            click_state = click(btn_canyuchoujiang_bounds.centerX(), btn_canyuchoujiang_bounds.centerY());
            log(click_state);
            sleep(sleep_time);
        }
    }
}

function p3_click(){
    var btn_zhijiecanyu = text("直接参与").depth(3).findOne(find_time);
    if(check_exists(btn_zhijiecanyu, variableToString({btn_zhijiecanyu}))){
        let btn_zhijiecanyu_bounds = btn_zhijiecanyu.bounds();
        click_state = click(btn_zhijiecanyu_bounds.centerX(), btn_zhijiecanyu_bounds.centerY());
        log(click_state);
        sleep(sleep_time);
    }
}

function p4_click(){
    var btn_wancheng = text("完成").depth(3).findOne(find_time);
    if(check_exists(btn_wancheng, variableToString({btn_wancheng}))){
        let btn_wancheng_bounds = btn_wancheng.bounds();
        click_state = click(btn_wancheng_bounds.centerX(), btn_wancheng_bounds.centerY());
        log(click_state);
        sleep(sleep_time);
    }
}


//请求横屏截图
// requestScreenCapture(false);

// var img_init = captureScreen();
// var screen_height = img_init.getHeight();
// var screen_width = img_init.getWidth();

// var btn = text("免费试").findOne(500);



for (let index = 0; index < run_epoch; index++) {

    var p1 = text("0元探店").findOne(10);
    var p2 = text("套餐详情").findOne(10);
    var p3 = text("确认报名信息").findOne(10);
    var p4 = text("报名结果").findOne(10);

    if(p1){
        log("0元探店 页面");
        scroll_state = p1_click();
        if(!scroll_state){
            break;
        }
    }else if(p2 && !p4){
        log("套餐详情 页面");
        p2_click();
    }else if(p3){
        log("确认报名信息 页面");
        p3_click();
    }else if(p4){
        log("报名结果 页面");
        p4_click();
    }

}


    