// AutoX.js (Auto.js) — auto play "Football Game" (InterLink), versi full di HP.
// Nggak butuh PC: install app AutoX.js / Auto.js, kasih izin aksesibilitas +
// izin screenshot pas diminta, buka script ini, tekan play.
// Stop: tekan tombol stop di notifikasi AutoX.js.

auto.waitFor();

var W = device.width;
var H = device.height;

// Semua angka dalam pixel layar. Kalau tembakan meleset, sesuaikan di sini:
// ambil screenshot di AutoX.js, lihat koordinatnya, ubah nilai di bawah.
var CFG = {
    ballX: W * 0.50,      // posisi bola (titik mulai swipe)
    ballY: H * 0.80,
    goalL: W * 0.22,      // kotak mulut gawang
    goalR: W * 0.78,
    goalT: H * 0.28,
    goalB: H * 0.42,
    swipeMs: 180,         // durasi swipe
    cycleMs: 3200,        // jeda tiap tembakan
    cycleJitterMs: 350,   // acak jeda, biar timing-nya nggak monoton
    jitterPx: 14          // acak titik bidik
};

// titik bidik (fraksi dalam kotak gawang), pojok atas dobel
var AX = [0.12, 0.12, 0.88, 0.88, 0.50, 0.30, 0.70, 0.15, 0.85];
var AY = [0.15, 0.15, 0.15, 0.15, 0.10, 0.15, 0.15, 0.85, 0.85];

var order = [];

function nextPair() {
    if (order.length === 0) {
        order = [];
        for (var i = 0; i < AX.length; i++) order.push(i);
        // shuffle
        for (var j = order.length - 1; j > 0; j--) {
            var k = Math.floor(Math.random() * (j + 1));
            var tmp = order[j]; order[j] = order[k]; order[k] = tmp;
        }
    }
    return order.pop();
}

function rnd(range) {
    return (Math.random() * 2 - 1) * range;
}

toast("Auto play jalan. Tekan stop di notifikasi buat berhenti.");
console.show();
console.log("Layar " + W + "x" + H);
console.log("Bola (" + Math.round(CFG.ballX) + "," + Math.round(CFG.ballY) + ")");

var n = 0;
while (true) {
    var idx = nextPair();
    var tx = CFG.goalL + (CFG.goalR - CFG.goalL) * AX[idx] + rnd(CFG.jitterPx);
    var ty = CFG.goalT + (CFG.goalB - CFG.goalT) * AY[idx] + rnd(CFG.jitterPx * 0.6);

    n++;
    swipe(CFG.ballX, CFG.ballY, tx, ty, CFG.swipeMs);
    console.log("#" + n + " swipe -> (" + Math.round(tx) + "," + Math.round(ty) + ")");

    var wait = CFG.cycleMs + rnd(CFG.cycleJitterMs);
    if (wait < 500) wait = 500;
    sleep(wait);
}
