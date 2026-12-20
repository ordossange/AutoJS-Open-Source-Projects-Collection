const fs = require('node:fs')
const os = require('node:os')
const path = require('node:path')
const crypto = require('node:crypto')

const home = path.join(os.homedir(), '.trae-auto')

function socketPath(project) {
  const key = crypto.createHash('sha256').update(fs.realpathSync(project)).digest('hex')
  return path.join(home, key.slice(0, 24) + '.sock')
}

module.exports = { home, socketPath }
