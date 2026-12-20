// 找到主界面的view
id('main_listview').waitFor();
let list = id('main_listview').findOne();

var child_count = list.childCount();

log(child_count);

list.children().forEach(function(child){
    log(child.className());
});
log("next");
list.children()[1].children()[0].children()[0].children().forEach(function(child){
    log(child.className());
});

var wid = list.children()[1].children()[0].children()[0].children()[3].findOne(className('android.widget.ImageButton'));

console.log(wid.bounds().centerX(), wid.bounds().centerY());
click(wid.bounds().centerX(), wid.bounds().centerY())

// let isOk = text('免费试活动详情').findOne(3000);
// if(isOk){
        
//         let bmBtn = text("我要报名").findOne(4000);
//         if(bmBtn){
//             console.log('点击免费抽按钮成功');
//             var result = bmBtn.click();
//             console.log(result);
//             bmBtnBounds = bmBtn.bounds();
//             console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
//             press(bmBtnBounds.left, bmBtnBounds.top, 100);
//         }else{
//             let wybmBtn = text("已报名,看看其他活动").findOne();
//             if(wybmBtn){
//                 console.log('已报名，返回免费试首页');
//                 wybmBtn.click();
//             }
//         }
// }else{
//     console.log('点击免费抽按钮失败');
// }