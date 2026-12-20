console.log('开始搜索可点击的免费抽按钮');
let btn = text("免费抽").findOne(3000);
if(btn){
    let bounds = btn.bounds();
    click(bounds.centerX(), bounds.centerY());
    let isOk = text('免费试活动详情').findOne(1000);
    if(isOk){

        let contiueReg = text('知道啦，继续报名').findOne(1000);
        if (contiueReg){
            contiueRegBounds = contiueReg.bounds();
            console.log(contiueRegBounds.centerX(), contiueRegBounds.centerY());
            click(contiueRegBounds.centerX(), contiueRegBounds.centerY());

            console.log('查找按钮');
            let checkBtn = className("android.widget.TextView").text("未参加").findOne(1000);
            if(checkBtn){
                checkBtnBounds = checkBtn.bounds();
                click(checkBtnBounds.bounds[2]+20, checkBtn.centerY)
            }else{
                onsole.log('没有找到');
            }

            let bmBtn = text("确认报名").findOne(4000);
            if(bmBtn){
                console.log('点击免费抽按钮成功');
                bmBtnBounds = bmBtn.bounds();
                console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
                click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
            }else{
                let wybmBtn = text("已报名,看看其他活动").findOne();
                if(wybmBtn){
                    console.log('已报名，返回免费试首页');
                    wybmBtn.click();
                }
            }

        }else{
            let bmBtn = text("我要报名").findOne(1000);
            if(bmBtn){
                console.log('点击免费抽按钮成功');
                bmBtnBounds = bmBtn.bounds();
                console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
                click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
                console.log('查找按钮');
                let checkBtn = className("android.widget.TextView").text("未参加").findOne(3000);
                if(checkBtn){
                    checkBtnBounds = checkBtn.bounds();
                    console.log(checkBtnBounds.right);
                    click(checkBtnBounds.right+20, checkBtnBounds.centerY())
                }else{
                    onsole.log('没有找到');
                }

                // let qrbmBtn = text("确认报名").findOne(4000);
                // if(qrbmBtn){
                //     console.log('点击确认报名');
                //     bmBtnBounds = qrbmBtn.bounds();
                //     console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
                //     click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
                // }

                // let more_activityBtn = text("查看更多活动").findOne(1000);
                // if(more_activityBtn){
                //     console.log('点击查看更多活动"');
                //     bmBtnBounds = more_activityBtn.bounds();
                //     console.log(bmBtnBounds.centerX(), bmBtnBounds.centerY());
                //     click(bmBtnBounds.centerX(), bmBtnBounds.centerY());
                // }
                

            }else{
                let wybmBtn = text("已报名,看看其他活动").findOne();
                if(wybmBtn){
                    console.log('已报名，返回免费试首页');
                    wybmBtn.click();
                }
            }
        }
             
        
     }else{
             console.log('点击免费抽按钮失败');
     }
 }else{
         console.log('没有找到免费抽按钮');
 }