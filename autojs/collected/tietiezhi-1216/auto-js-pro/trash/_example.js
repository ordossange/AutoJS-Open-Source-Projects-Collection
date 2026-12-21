var Hid = require("../main/modules");

const hid = new Hid();

hid.envInit();

hid.deviceConnect(1000).mouseClick();
