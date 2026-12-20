let Finder = require(files.path("nodeFinder.js"));
let Utils = require(files.path("Utils.js"));

// ---------- Click ----------

function findAndClick(selector, name, timeout, minSleep, maxSleep) {
  let node = Finder.findNode(selector, name, timeout);

  if (!node) {
    return false;
  }

  Utils.randomSleep(minSleep, maxSleep);

  node.click();

  log(name + " clicked");

  return true;
}

function clickText(name, timeout, minSleep, maxSleep) {
  return findAndClick(() => text(name), name, timeout, minSleep, maxSleep);
}

function clickTextContains(name, timeout, minSleep, maxSleep) {
  return findAndClick(() => textContains(name), name, timeout, minSleep, maxSleep);
}

function clickDesc(name, timeout, minSleep, maxSleep) {
  return findAndClick(() => desc(name), name, timeout, minSleep, maxSleep);
}

function clickDescContains(name, timeout, minSleep, maxSleep) {
  return findAndClick(() => descContains(name), name, timeout, minSleep, maxSleep);
}

function clickByClass(name, timeout, minSleep, maxSleep) {
  return findAndClick(() => className(name), name, timeout, minSleep, maxSleep);
}

module.exports = {
  findAndClick,
  clickText,
  clickTextContains,
  clickDesc,
  clickDescContains,
  clickByClass,
};
