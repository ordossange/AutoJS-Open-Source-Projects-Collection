function check_exists(item, item_name){
    if (item != null){
        log("找到了！",item_name);
        return true;
    }else{
        log("没有找到图标");
        return false;
    }
}

var scroll = className("android.support.v7.widget.RecyclerView").depth(7).indexInParent(0).findOne();
found = check_exists(scroll, "scroll");
if (found){

    for (var i =0 ;i < 1; i++){
        scroll_state = scroll.scrollForward();
        // scroll_state = scroll.scrollDown();
        log("scroll state",scroll_state);
        sleep(200)
    }

    
}

// var click_loc_list = new Array()
// click_loc_list[0] = new Array(300,700)
// click_loc_list[1] = new Array(800,700)
// click_loc_list[2] = new Array(300,1400)
// click_loc_list[3] = new Array(800,1400)
// click_loc_list[4] = new Array(300,2100)
// click_loc_list[5] = new Array(800,2100)

// log(click_loc_list.length);