"ui";
'use strict'
// Local project entry. A second launch must not create another worker that
// controls the same game account concurrently.

function findRoot () {
  let dir = String(files.cwd())
  for (let i = 0; i < 4 && dir; i++) {
    if (files.exists(files.join(dir, 'runtime/autojs/boot.js'))) return dir
    var parent = new java.io.File(dir).getParent()
    dir = parent ? String(parent) : null
  }
  return files.join(files.getSdcardPath(), '脚本', 'icewar')
}

function anotherBootRunning () {
  const me = engines.myEngine().getId()
  return engines.all().some(engine =>
    engine.getId() !== me &&
    String(engine.getSource()).replace(/\\/g, '/').endsWith('/runtime/autojs/boot.js'))
}

if (anotherBootRunning()) {
  toast('Icewar auto đang chạy rồi.')
  exit()
} else {
  const root = findRoot()
  require(files.join(root, 'runtime/autojs/main.js'))
}
