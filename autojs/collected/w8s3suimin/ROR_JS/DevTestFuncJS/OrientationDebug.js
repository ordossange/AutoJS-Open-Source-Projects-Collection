console.show();
setInterval(() => {
    var w = device.width;
    var h = device.height;
    var orientation = context.getResources().getConfiguration().orientation; 
    // 1: Portrait, 2: Landscape
    log("Width: " + w + ", Height: " + h + ", Orientation: " + orientation);
    
    // Also try getting from display metrics
    var metrics = context.getResources().getDisplayMetrics();
    log("Metrics W: " + metrics.widthPixels + ", Metrics H: " + metrics.heightPixels);
}, 2000);
