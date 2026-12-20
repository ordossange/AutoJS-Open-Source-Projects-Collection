
 



mas=[330,1395]
function 极光屏障() {
    click(907, 2262)
    sleep(1000)
    click(276, 1736)
    sleep(200)
    click(964, 897)
    click(293, 1498)
    click(293, 1498)
    sleep(500)
    click(799, 193)
    click(907, 2262)
    sleep(50)
}
function 水球() {
    click(907, 2262)
    sleep(200)
    click(292, 939)
    click(mas[0], mas[1])
}
jg=[2,21,31,37,39,42,59,60,79,80,83,86,92,95,97]

console.log(jg.length)
console.log(jg.includes(21))
for (let i = 0; i < 101; i++) {
    if (jg.includes(i)) {
        极光屏障()
    }else{
        水球()
        // 极光屏障()
    }
    // break;
}