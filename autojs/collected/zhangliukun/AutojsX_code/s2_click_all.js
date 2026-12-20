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