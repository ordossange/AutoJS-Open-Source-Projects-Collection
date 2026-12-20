let isOk = text('免费试活动详情').findOne(3000);
if(isOk){
        
        let bmBtn = text("我要报名").findOne(4000);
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
                wybmBtn.click();
            }
        }
}else{
    console.log('点击免费抽按钮失败');
}