const { ppocr } = require("../modules/tools")

const main = () => {
    while (true) {
        let res = ppocr.ocr($images.captureScreen())
        let [x, y] = res[0].center
        rootClick(x, y)
        sleep(3000)
    }
}
module.exports = main