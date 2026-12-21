requestScreenCapture()
device.setMusicVolume(0)//设置音量
media.stopMusic()




var qing1 = 0;
var qing2 = 0;
var qing3 = 0;
var qing4 = 0;
var shu1 = 0;
var shu2 = 0;
var shu3 = 0;
var shu4 = 0;           
var A1 = 0;
var A2 = 0;
var A3 = 0;
var A4 = 0;
var a1 = 0;
var a2 = 0;
var a3 = 0;
var a4 = 0;
var a5 = 0;
var a6 = 0;
var a7 = 0;
var 扔 = 0;
var 下注 = 0;
var 总下注 = 1;
var 几轮 = 0;
var pai1 = 0
var pai2 = 0
var pai3 = 0
var pai4 = 0
var pai5 = 0
var 游戏 = 0
var 比牌记录 = 0

var 打上多少钱 = rawInput("打上多少钱停止脚本");

while(1){
    
    n = 0
    while(1){
    
    var player = {
        p1: {
            pkReg: [818,410,918-818,638-410],
        },
        p2: {
            pkReg: [510,464,633-510,697-464],
        },
        p3: {
            pkReg: [822,1690,918-822,1900-1690],
        },
        p4: {
            pkReg: [503,1600,626-503,1857-1600],
        },
        继续游戏: {
            pkReg: [1,915,120-1,1362-915],
        },
        跟注: {
            pkReg: [1,1862,94-1,2108-1862],
        }
    }
    var 各位的牌 = {
        牌1: {
            pkReg: [665, 430, 779 - 665, 627 - 430],
        },
        牌2: {
            pkReg: [360, 507, 470 - 360, 722 - 507],
        },
        牌3: {
            pkReg: [670, 1671, 777 - 670, 1902 - 1671],
        },
        牌4: {
            pkReg: [358, 1618, 464 - 358, 1838 - 1618],
        },
        牌5: {
            pkReg: [213, 1032, 443 - 213, 1478 - 1032],
        }
    }
    for (let v in player) {
        var img = captureScreen()
        var gray = images.grayscale(img);
        var tmp = player[v];
            var reg = tmp.pkReg;
            var pic = images.clip(gray, reg[0], reg[1], reg[2], reg[3]);
            var result = gmlkit.ocr(pic, "zh");
            // console.info(v + " => " + result.text);
            var txt = result.text;
            var bipai = images.read("/sdcard/pic/比牌.jpg");
            var 比牌 = findImage(pic, bipai);
            if(比牌){
                比牌记录 = 1
                bipai.recycle();
                }else{
            bipai.recycle();
            }
            var bi = images.read("/sdcard/pic/比.jpg");
            var 比 = findImage(pic, bi);
            if(比){
                比牌记录 = 1
                bi.recycle();
                }else{
            bi.recycle();
            }
            if (/[比]/.test(txt)) {
                比牌记录 = 1
                }
            if(比牌记录 == 1){    
                m = 0;
                while(1){
                    var img1 = captureScreen()
                    //var gray1 = images.grayscale(img1);
                for (let vv in 各位的牌) {
                    var tmp1 = 各位的牌[vv];
                    var reg1 = tmp1.pkReg;
                    var pic1 = images.clip(img1, reg1[0], reg1[1], reg1[2], reg1[3]);
                    var result1 = gmlkit.ocr(pic1, "zh");
                    // console.info(v + " => " + result.text);
                    var txt1 = result1.text;
                    if(vv == "牌1"){
                        if(pai1 == 1){
                            }else{
                    if (/[比失关败]/.test(txt1)) {
                        if(v == "p2"){
                            A2--
                            }
                        if(v == "p3"){
                            A3--
                            }
                        if(v == "p4"){
                            A4--
                            }
                        pai1++
                        m++
                        break;
                        }
                         }
                           }
                    if(vv == "牌2"){
                        if(pai2 == 1){
                            }else{
                    if (/[比失关败]/.test(txt1)) {
                        if(v == "p1"){
                            A1--
                            }
                        if(v == "p3"){
                            A3--
                            }
                        if(v == "p4"){
                            A4--
                            }
                        pai2++
                        m++
                        break;
                        }
                         }
                           }
                    if(vv == "牌3"){
                        if(pai3 == 1){
                            }else{
                    if (/[比失关败]/.test(txt1)) {
                        if(v == "p2"){
                            A2--
                            }
                        if(v == "p1"){
                            A1--
                            }
                        if(v == "p4"){
                            A4--
                            }
                        pai3++
                        m++
                        break;
                        }
                         }
                           }
                    if(vv == "牌4"){
                        if(pai4 == 1){
                            }else{
                    if (/[比失关败]/.test(txt1)) {
                        if(v == "p2"){
                            A2--
                            }
                        if(v == "p3"){
                            A3--
                            }
                        if(v == "p1"){
                            A1--
                            }
                        pai4++
                        m++
                        break;
                        }
                         }
                           }
                    if(vv == "牌5"){
                    var shibai = images.read("/sdcard/pic/失败.jpg");
                    var 失败 = findImage(pic1, shibai);
                    if(失败){
                    shibai.recycle();
                    m = 1
                        break;
                    }
                    if (/[比失关败金花同顺子对高]/.test(txt1)) {
                //        toastLog(vv)
                        m = 1
                        break;
                        }
                         }
                    pic1.recycle();
                          }
                    //gray1.recycle();
                    img1.recycle();
                    if(m == 1){
                        sleep(1000)
                        比牌记录 = 0
                        break
                        }
                       }
                  }
            if (/[跟注]/.test(txt)) {
              if (/[123456789]/.test(txt)) {
                n++
                break;
                }
            }
          //  let img07 = captureScreen()
            var jixu = images.read("/sdcard/pic/继续.jpg");
            var 继续 = findImage(pic, jixu);
            if(继续){
                游戏 = 1
                jixu.recycle();
                }else{
            jixu.recycle();
            }
            if (/[继续游戏]/.test(txt)) {
                游戏 = 1
                }  
            if(游戏 == 1){
                var img5 = captureScreen()
                var gray5 = images.grayscale(img5);
                var pic2 = images.clip(gray5, 235, 865, 268-235, 929-865);
                let 某某 = gmlkit.ocr(pic2, "zh")
                var zjq = 某某.text;
                var zhijiqian = parseInt(zjq)
                if(zhijiqian >= 打上多少钱){
                    pic.recycle();
                    pic2.recycle();
                    gray5.recycle();
                    img5.recycle();
                    if(zhijiqian >= 500){
                        sleep(500)
                        }else{
                    var handsome = confirm("已经上了" + 打上多少钱 + "----目前" + zhijiqian);
                    if(handsome){
                        engines.stopAll();
                        sleep(1000)
                    }else{
                        toastLog("继续")
                    }
                     }
                }
                pic.recycle();
                pic2.recycle();
                gray5.recycle();
                img5.recycle();
            press(444,1064,10);
            press(50,1200,10);
            press(50,1200,10);
            sleep(1000)
            var qing1 = 0;
var qing2 = 0;
var qing3 = 0;
var qing4 = 0;
var shu1 = 0;
var shu2 = 0;
var shu3 = 0;
var shu4 = 0;           
var A1 = 0;
var A2 = 0;
var A3 = 0;
var A4 = 0;
var a1 = 0;
var a2 = 0;
var a3 = 0;
var a4 = 0;
var a5 = 0;
var a6 = 0;
var a7 = 0;
var 扔 = 0;
var 下注 = 0;
var 总下注 = 1;
var 几轮 = 0;
var pai1 = 0
var pai2 = 0
var pai3 = 0
var pai4 = 0
var pai5 = 0
var 游戏 = 0
var 比牌记录 = 0
            }
            pic.recycle();
            
    }
    gray.recycle();
    img.recycle();
    if(n == 1){
        break;
        }
}
 
var 跟注1 = "跟注:1";
var 跟注2 = "跟注:2";
var 跟注3 = "跟注:3";
var 跟注4 = "跟注:4";
var 跟注5 = "跟注:5";
var 跟注6 = "跟注:6";
var 跟注7 = "跟注:7";
for(var kk = 0 ;kk < 600 ; kk ++){
    let img = captureScreen()
    let imgg = images.clip(img,0,1860,99-0,2100-1860)
    let 某某 = gmlkit.ocr(imgg, "zh")
    var txt = 某某.text;
    if (/[1]/.test(txt)) {
        总下注 = 总下注+1
        下注 = 1
    break;
    }
    if (/[2]/.test(txt)) {
        总下注 = 总下注+2
        扔++
        下注 = 2
    break;
    }
    if (/[3]/.test(txt)) {
        总下注 = 总下注+3
        扔++
        下注 = 3
    break;
    }
    if (/[4]/.test(txt)) {
        总下注 = 总下注+4
        扔++
        下注 = 4
    break;
    }
    if (/[5]/.test(txt)) {
        总下注 = 总下注+5
        扔++
        下注 = 5
    break;
    }
    if (/[6]/.test(txt)) {
        总下注 = 总下注+6
        扔++
        下注 = 6
    break;
    }
    if (/[7]/.test(txt)) {
        总下注 = 总下注+7
        扔++
        下注 = 7
    break;
    }
    imgg.recycle();
}



//sleep(500)
getUserInfo()
    shu1 = parseInt(shu1)
    shu2 = parseInt(shu2)
    shu3 = parseInt(shu3)
    shu4 = parseInt(shu4)
    if(qing1 == "已看牌"){
        if(shu1 >= 4){
            A1++
        }
        if(A1 >= 1){
            花豹子();
                 }
        }
    if(qing2 == "已看牌"){
        if(shu2 >= 4){
            A2++
        }
        if(A2 >= 1){
            花豹子();
                 }
        }
    if(qing3 == "已看牌"){
        if(shu3 >= 4){
            A3++
        }
        if(A3 >= 1){
            花豹子();
        }
        }
    if(qing4 == "已看牌"){
        if(shu4 >= 4){
            A4++
        }
        if(A4 >= 1){
            花豹子();
        }
        }
    



        
    几轮++
    if(几轮 >= 4){
        if(qing1 == "无动作"){
            if(shu1 == 5){
                press(60,1700,10)//比牌
                press(60,1700,10)//比牌
                sleep(1000)
                }
            if(shu1 - 下注 == 4){
                花豹子()
                }
            if(shu1 - 下注-3 == 4){
                花豹子()
                }
                  }
         if(qing2 == "无动作"){
            if(shu2 == 5){
                press(60,1700,10)//比牌
                press(60,1700,10)//比牌
                sleep(1000)
                }
            if(shu2 - 下注 == 4){
                花豹子()
                }
            if(shu2 - 下注-3 == 4){
                花豹子()
                }
                  }
         if(qing3 == "无动作"){
            if(shu3 == 5){
                press(60,1700,10)//比牌
                press(60,1700,10)//比牌
                sleep(1000)
                }
            if(shu3 - 下注 == 4){
                花豹子()
                }
            if(shu3 - 下注-3 == 4){
                花豹子()
                }
                  }
         if(qing4 == "无动作"){
            if(shu4 == 5){
                press(60,1700,10)//比牌
                press(60,1700,10)//比牌
                sleep(1000)
                }
            if(shu4 - 下注 == 4){
                花豹子()
                }
            if(shu4 - 下注-3 == 4){
                花豹子()
                }
                  }
                   }

    
    if(qing1 == "无动作"){
        if(扔 >= 4){
            花豹子()
            }
        }
    if(qing2 == "无动作"){
        if(扔 >= 4){
            花豹子()
            }
        }
    if(qing3 == "无动作"){
        if(扔 >= 4){
            花豹子()
            }
        }
    if(qing4 == "无动作"){
        if(扔 >= 4){
            花豹子()
            }
        }
    
    click(70,1900)//跟注
    sleep(500)
    
}
    
    
function 花豹子(){
            press(321,1250,10);//看牌
            press(321,1250,10);//看牌
            press(321,1250,10);//看牌
            press(321,1250,10);//看牌
            sleep(2000)
            while(1){
            let img = captureScreen()
let zhijipai = images.clip(img,213, 1032, 443 - 213, 1478 - 1032)
var imgg = images.grayscale(zhijipai);
var result = gmlkit.ocr(imgg, "zh");
var txt = result.text;
if (/[比关失败]/.test(txt)) {
    imgg.recycle();
    press(50,400,10);//弃牌
    press(50,400,10);//弃牌
    sleep(1000)
    toastLog("失败")
    return;
}

if (/[金]/.test(txt)) {
    var ahua = images.read("/sdcard/pic/A.jpg");
    var hua1 = images.grayscale(ahua);
    var a花 = findImage(imgg, hua1);
    if(a花){
    device.setMusicVolume(8)//设置音量
    //播放音乐
    media.playMusic("/sdcard/pic/好运来7秒.mp3");
    //调整到7.7秒的位置
    media.musicSeekTo(7700);
    toastLog("金花")
    imgg.recycle();
    ahua.recycle();
    hua1.recycle();
    sleep(5000)
    media.stopMusic()
device.setMusicVolume(0)//设置音量
while(1){
    let img07 = captureScreen()
var jixu = images.read("/sdcard/pic/继续游戏.jpg");
var 继续 = findImage(img07, jixu);
            if(继续){
            img07.recycle();
            jixu.recycle();
                return;
                }else{
            img07.recycle();
            jixu.recycle();
            }
    sleep(1000)
    }
    }
    
   
    imgg.recycle();
    ahua.recycle();
    hua1.recycle();
    press(50,400,10);//弃牌
    press(50,400,10);//弃牌
    sleep(1000)
    toastLog("金花")
    return;

}
if (/[豹]/.test(txt)) {
    device.setMusicVolume(8)//设置音量
    //播放音乐
    media.playMusic("/sdcard/pic/好运来7秒.mp3");
    //调整到7.7秒的位置
    media.musicSeekTo(7700);
    sleep(5000)
    toastLog("豹子")
    imgg.recycle();
    media.stopMusic()
device.setMusicVolume(0)//设置音量
sleep(2000)
    click(47,1492)
    sleep(2000)
    click(47,1492)
    sleep(1000)
    click(45,1952)
while(1){
    let img07 = captureScreen()
var jixu = images.read("/sdcard/pic/继续游戏.jpg");
var 继续游戏 = findImage(img07, jixu);
            if(继续游戏){
            img07.recycle();
            jixu.recycle();
                return;
                }else{
            img07.recycle();
            jixu.recycle();
            }
    sleep(1000)
    }
}
if (/[同]/.test(txt)) {
    device.setMusicVolume(8)//设置音量
    //播放音乐
    media.playMusic("/sdcard/pic/好运来7秒.mp3");
    //调整到7.7秒的位置
    media.musicSeekTo(7700);
    sleep(5000)
    toastLog("同花顺")
    imgg.recycle();    
    media.stopMusic()
device.setMusicVolume(0)//设置音量
while(1){
    let img07 = captureScreen()
var jixu = images.read("/sdcard/pic/继续游戏.jpg");
var 继续游戏 = findImage(img07, jixu);
            if(继续游戏){
            img07.recycle();
            jixu.recycle();
                return;
                }else{
            img07.recycle();
            jixu.recycle();
            }
    sleep(1000)
    }
}
if (/[顺]/.test(txt)) {
  if (/[子]/.test(txt)) {
    imgg.recycle();
    press(50,400,10);//弃牌
    press(50,400,10);//弃牌
    sleep(1000)
    toastLog("顺子")
    return;
}
}
if (/[高]/.test(txt)) {
    imgg.recycle();
    press(50,400,10);//弃牌
    press(50,400,10);//弃牌
    sleep(1000)
    toastLog("高牌")
    return;
}
if (/[对]/.test(txt)) {
    imgg.recycle();
    press(50,400,10);//弃牌
    press(50,400,10);//弃牌
    sleep(1000)
    toastLog("对子")
    return;
}



var baozi = images.read("/sdcard/pic/豹子.jpg");
var 豹子 = findImage(zhijipai, baozi);
var tonghuashun = images.read("/sdcard/pic/同花顺.jpg");
var 同花顺 = findImage(zhijipai, tonghuashun);
var jinhua = images.read("/sdcard/pic/金花.jpg");
var 金花 = findImage(zhijipai, jinhua);
var shunzi = images.read("/sdcard/pic/顺子.jpg");
var 顺子 = findImage(zhijipai, shunzi);
var duizi = images.read("/sdcard/pic/对子.jpg");
var 对子 = findImage(zhijipai, duizi);
var gaopai = images.read("/sdcard/pic/高牌.jpg");
var 高牌 = findImage(zhijipai, gaopai);
var shibai = images.read("/sdcard/pic/失败.jpg");
var 失败 = findImage(zhijipai, shibai);
if(失败){
    shibai.recycle();
    baozi.recycle();
    tonghuashun.recycle();
    jinhua.recycle();
    shunzi.recycle();
    duizi.recycle();
    gaopai.recycle();
    sleep(1000)
    toastLog("失败")
    imgg.recycle();
    return;
    }
if(豹子){
    shibai.recycle();
    baozi.recycle();
    tonghuashun.recycle();
    jinhua.recycle();
    shunzi.recycle();
    duizi.recycle();
    gaopai.recycle();
    device.setMusicVolume(8)//设置音量
    //播放音乐
    media.playMusic("/sdcard/pic/好运来7秒.mp3");
    //调整到7.7秒的位置
    media.musicSeekTo(7700);
    sleep(5000)
    toastLog("豹子")
    imgg.recycle();
    media.stopMusic()
device.setMusicVolume(0)//设置音量
    sleep(2000)
    click(47,1492)
    sleep(2000)
    click(47,1492)
    sleep(1000)
    click(45,1952)
        
        
while(1){
    let img07 = captureScreen()
var jixu = images.read("/sdcard/pic/继续游戏.jpg");
var 继续游戏 = findImage(img07, jixu);
            if(继续游戏){
            img07.recycle();
            jixu.recycle();
                return;
                }else{
            img07.recycle();
            jixu.recycle();
            }
    sleep(1000)
    }
    sleep(1000)
}
if(同花顺){
    shibai.recycle();
    baozi.recycle();
    tonghuashun.recycle();
    jinhua.recycle();
    shunzi.recycle();
    duizi.recycle();
    gaopai.recycle();
    device.setMusicVolume(8)//设置音量
    //播放音乐
    media.playMusic("/sdcard/pic/好运来7秒.mp3");
    //调整到7.7秒的位置
    media.musicSeekTo(7700);
    sleep(5000)
    toastLog("同花顺")
    imgg.recycle();
    media.stopMusic()
device.setMusicVolume(0)//设置音量
while(1){
    let img07 = captureScreen()
var jixu = images.read("/sdcard/pic/继续游戏.jpg");
var 继续游戏 = findImage(img07, jixu);
            if(继续游戏){
            img07.recycle();
            jixu.recycle();
                return;
                }else{
            img07.recycle();
            jixu.recycle();
            }
    sleep(1000)
    }
}
if(金花){
    shibai.recycle();
    baozi.recycle();
    tonghuashun.recycle();
    jinhua.recycle();
    shunzi.recycle();
    duizi.recycle();
    gaopai.recycle();
    var ahua = images.read("/sdcard/pic/A.jpg");
    var hua1 = images.grayscale(ahua);
    var a花 = findImage(imgg, hua1);
    if(a花){
    device.setMusicVolume(8)//设置音量
    //播放音乐
    media.playMusic("/sdcard/pic/好运来7秒.mp3");
    //调整到7.7秒的位置
    media.musicSeekTo(7700);
    toastLog("金花")
    imgg.recycle();
    ahua.recycle();
    hua1.recycle();
    sleep(5000)
    media.stopMusic()
device.setMusicVolume(0)//设置音量
while(1){
    let img07 = captureScreen()
var jixu = images.read("/sdcard/pic/继续游戏.jpg");
var 继续游戏 = findImage(img07, jixu);
            if(继续游戏){
            img07.recycle();
            jixu.recycle();
                return;
                }else{
            img07.recycle();
            jixu.recycle();
            }
    sleep(1000)
    }
    }
    
    imgg.recycle();
    ahua.recycle();
    hua1.recycle();
    press(50,400,10);//弃牌
    press(50,400,10);//弃牌
    sleep(1000)
    toastLog("金花")
    return;
}
if(顺子){
    shibai.recycle();
    baozi.recycle();
    tonghuashun.recycle();
    jinhua.recycle();
    shunzi.recycle();
    duizi.recycle();
    gaopai.recycle();
    press(50,400,10);//弃牌
    press(50,400,10);//弃牌
    sleep(1000)
    toastLog("顺子")
    imgg.recycle();
    return;
}
if(对子){
    shibai.recycle();
    baozi.recycle();
    tonghuashun.recycle();
    jinhua.recycle();
    shunzi.recycle();
    duizi.recycle();
    gaopai.recycle();
    press(50,400,10);//弃牌
    press(50,400,10);//弃牌
    sleep(1000)
    toastLog("对子")
    imgg.recycle();
    return;
}
if(高牌){
    shibai.recycle();
    baozi.recycle();
    tonghuashun.recycle();
    jinhua.recycle();
    shunzi.recycle();
    duizi.recycle();
    gaopai.recycle();
    press(50,400,10);//弃牌
    press(50,400,10);//弃牌
    sleep(1000)
    toastLog("高牌")
    imgg.recycle();
    return;
}

img.recycle();
sleep(100)
}
         }
         
         /*
 var point1 = images.findColor(imgg, "#532801", {
  threshold: 10
});
if (point1) {
  sleep(20000)
}
var point2 = images.findColor(imgg, "#C3D77B", {
  threshold: 10
});
if (point2) {
  sleep(20000)
}
imgg.recycle();
            press(50,400,10);//弃牌
            press(50,400,10);//弃牌
            sleep(1000)
            
    }
    */
    
function getUserInfo() {
    var img = captureScreen()
    //var giveColor = "#CD0505";
    //var giveColor = "#CD0505";
    var giveColor = "#920210";
    var giveColor1 = "#CCC74D";
    var giveColor2 = "#9CE695";
    var giveColor3 = "#ADFCA0";
    var gray = images.grayscale(img);
    //var gray = img
    var player = {
        p1: {
            pkReg: [665, 430, 779 - 665, 627 - 430],
            moneyReg: [612, 492, 667 - 612, 594 - 492]
        },
        p2: {
            pkReg: [360, 507, 470 - 360, 722 - 507],
            moneyReg: [295, 565, 360 - 295, 675 - 565]
        },
        p3: {
            pkReg: [670, 1671, 777 - 670, 1902 - 1671],
            moneyReg: [617, 1776, 657 - 617, 1825 - 1776]
        },
        p4: {
            pkReg: [358, 1618, 464 - 358, 1838 - 1618],
            moneyReg: [297, 1680, 359 - 297, 1785 - 1680]
        }
    }
    for (let v in player) {
        var tmp = player[v];
        var point = images.findColor(img, giveColor, {
            region: tmp.pkReg,
            threshold: 7
        });
        var point2 = images.findColor(img, giveColor2, {
            region: tmp.pkReg,
            threshold: 7
        });
        var point3 = images.findColor(img, giveColor3, {
            region: tmp.pkReg,
            threshold: 7
        });
        if (point) {
            tmp["r"] = "弃牌";
        } else {
            var reg = tmp.pkReg;
            var pic = images.clip(gray, reg[0], reg[1], reg[2], reg[3]);
            var result = gmlkit.ocr(pic, "zh");
            var txt = result.text;
            if (/[E已看]/.test(txt)) {
                tmp["r"] = "已看牌";
            } else if (/[比失关败]/.test(txt)) {
                tmp["r"] = "比牌失败";
            } else {
                tmp["r"] = "无动作";
            //log(v + " => " + result.text);
                 //log(txt)
                 //images.save(pic, "/sdcard/1.jpg", "jpg");
            }
            if (txt == "") {
                tmp["r"] = "位子没人";
            }
            if (point2) {
                tmp["r"] = "已看牌";
            }
            if (point3) {
                tmp["r"] = "已看牌";
            }
            pic.recycle();
        }
        //var regGod = tmp.moneyReg;
        //var god = images.clip(gray, regGod[0], regGod[1], regGod[2], regGod[3]);
        var regGod = tmp.moneyReg;

        for (var f = 0; f < 20; f++){
            var god = images.clip(gray, regGod[0], regGod[1], regGod[2], regGod[3]);
        var results = gmlkit.ocr(god, "zh");
        //log(v + " => " + results.text);
        var g = results.text;
            if (g == "") {
                tmp["g"] = 0;
                god.recycle();
                //images.save(god, "/sdcard/1.jpg", "jpg");
            } else {
                if (/[123456789]/.test(g)) {
                tmp["g"] = g;
                break;
                }
                god.recycle();
            }
            if(tmp["r"] == "位子没人"){
                break;
            }
            var point1 = images.findColor(img, giveColor1, {
                region: tmp.moneyReg,
                threshold: 7
            });
            var point2 = images.findColor(img, "#9EAD5C", {
                region: tmp.moneyReg,
                threshold: 7
            });
            if (point1) {
                tmp["g"] = 5;
                break;
            }
            if (point2) {
                tmp["g"] = 5;
                break;
            }
        }

        
        
        if(v == "p1"){
            qing1 = tmp["r"];
            shu1 = tmp["g"];
        }
        if(v == "p2"){
            qing2 = tmp["r"];
            shu2 = tmp["g"];
        }
        if(v == "p3"){
            qing3 = tmp["r"];
            shu3 = tmp["g"];
        }
        if(v == "p4"){
            qing4 = tmp["r"];
            shu4 = tmp["g"];
        }
        
       
        god.recycle();
    }
    img.recycle();
    gray.recycle();
}

function 更新(){
var res = http.get("http://905799684.3vhost.club/呢A.js");
if(res.statusCode != 20000){

    //toast("请求失败");
}
files.writeBytes("呢A.js", res.body.bytes());
sleep(1000);
}
