var Hid = require("./hid");

const hid = new Hid();

hid.envInit();

hid.deviceConnect()

hid.keyboardPress("a", 300);

