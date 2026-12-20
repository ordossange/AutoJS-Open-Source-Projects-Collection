requestScreenCapture();
var uppic = ""
for (let i = 0; i < 101; i++) {
    click(900, 2290);
    sleep(800);
    var screen = captureScreen();
    screen = images.clip(screen, 360, 920, 60, 40);
    var curr = images.toBase64(screen)
    if (i != 0) {
        if (uppic == curr) {
            console.log( i + ",")
        }
    } 
    uppic = curr
    images.save(screen, "/sdcard/Pictures/A/ocr地点" + i + ".jpg");
    sleep(150);
    click(283, 920);
    sleep(15);
    click(283, 920);
    sleep(150);
}

