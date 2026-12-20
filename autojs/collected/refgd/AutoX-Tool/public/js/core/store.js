export const store = {
  ws: {
    socket: null,
    connecting: false,
    successed: false,
    lastCmd: null,
  },

  log: {
    can: true,
    need: false,
    timer: 0,
    lastDevice: null,
  },

  screenshot: {
    imgObj: null,
    lastData: null,
    insertHook: null, // function(data) for click injection
  },

  nodes: {
    objects: {},
    key: 0,
    selectedRow: null,
    selectedBox: null,
  },

  ocr: {
    params: [],
  },

  known: {
    "537c96816ac7e1de": "天空Pixel 6",
    "a61ebf796c88461f": "Jack",
    "afd58270819323c": "William",
    "ec061c8997e0c643": "雷电云2",
  },
};
