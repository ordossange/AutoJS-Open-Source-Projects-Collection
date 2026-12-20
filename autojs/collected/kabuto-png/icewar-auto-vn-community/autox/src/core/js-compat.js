'use strict'
// Helpers for ES features Rhino 1.7.14 (AutoX) may lack; core code uses these
// instead of Object.assign, Number.isInteger, Math.trunc and Array#includes.

const VN_PACKAGE = 'com.starlight.sg.oversea.vn'
const SCREEN_W = 1080
const SCREEN_H = 2400

function isInt (value) {
  return typeof value === 'number' && isFinite(value) && Math.floor(value) === value
}

// Python int(): toward zero
function trunc (value) {
  return value < 0 ? Math.ceil(value) : Math.floor(value)
}

function merge (target) {
  for (var i = 1; i < arguments.length; i++) {
    var source = arguments[i]
    if (source) Object.keys(source).forEach(function (key) { target[key] = source[key] })
  }
  return target
}

function has (object, key) {
  return Object.prototype.hasOwnProperty.call(object, key)
}

function contains (list, value) {
  return list.indexOf(value) !== -1
}

// Default for an optional manifest/config key (Python dict.get)
function get (object, key, fallback) {
  return has(object, key) ? object[key] : fallback
}

module.exports = {
  VN_PACKAGE: VN_PACKAGE,
  SCREEN_W: SCREEN_W,
  SCREEN_H: SCREEN_H,
  isInt: isInt,
  trunc: trunc,
  merge: merge,
  has: has,
  contains: contains,
  get: get
}
