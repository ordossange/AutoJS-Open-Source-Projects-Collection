// ---------- Node Finder ----------

function findNode(selector, name, timeout) {
  timeout = timeout || 10000;

  let node = selector().findOne(timeout);

  if (!node) {
    toast(name + " not found");
    log(name + " not found");
    return null;
  }

  return node;
}

// ---------- Verify ----------

function verifyText(name, timeout) {
  return findNode(() => text(name), name, timeout) !== null;
}

function verifyTextContains(name, timeout) {
  return findNode(() => textContains(name), name, timeout) !== null;
}

function verifyDesc(name, timeout) {
  return findNode(() => desc(name), name, timeout) !== null;
}

function verifyDescContains(name, timeout) {
  return findNode(() => descContains(name), name, timeout) !== null;
}

function verifyId(name, timeout) {
  return findNode(() => id(name), name, timeout) !== null;
}

function verifyIdContains(name, timeout) {
  return findNode(() => idContains(name), name, timeout) !== null;
}

function verifyClass(name, timeout) {
  return findNode(() => className(name), name, timeout) !== null;
}

module.exports = {
  findNode,
  verifyText,
  verifyTextContains,
  verifyDesc,
  verifyDescContains,
  verifyId,
  verifyIdContains,
  verifyClass,
};
