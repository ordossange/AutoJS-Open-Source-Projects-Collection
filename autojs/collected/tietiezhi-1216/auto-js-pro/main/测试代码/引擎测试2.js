let count = 0

while (true) {
    log(count++)
    sleep(1000)
    if (count >= 10) {
        break
    }
}
log('程序结束了')
