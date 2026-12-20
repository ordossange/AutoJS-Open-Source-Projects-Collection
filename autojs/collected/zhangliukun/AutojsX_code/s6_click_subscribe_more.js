// className("android.support.v7.widget.RecyclerView").findOne().scrollForward();

// className("android.support.v7.widget.RecyclerView").findOne().children().forEach(child=>{
//     var target = child.findOne(className("android.widget.FrameLayout"));
//     log(target.childCount());
// });

// var target = className("android.support.v7.widget.RecyclerView").findOne().children()[0].children()[0].children()[0].children()[0];
// log(target.childCount());

lookmoreBtn = className("android.widget.TextView").text("查看更多活动").findOne();
lbtn_bounds = lookmoreBtn.bounds();
click(lbtn_bounds.centerX(), lbtn_bounds.centerY());