'use strict'
// Paths and config loading for the pushed project. Layout on the phone mirrors
// the repo (tools/deploy.py):
//   /sdcard/脚本/icewar/project.json
//   /sdcard/脚本/icewar/runtime/autojs/*.js     (this file)
//   /sdcard/脚本/icewar/src/core/*.js
//   /sdcard/脚本/icewar/config/{cycle,tutorial,observe-targets}.json, tasks/*.json
//   /sdcard/脚本/icewar/resources/templates/vi/*.png
// so `require('../../src/core/x.js')` works in the repo and on the phone.

const manifest = require('../../src/core/task-manifest.js')

// Project root: the first directory at or above the script's cwd holding
// config/cycle.json (the cwd is runtime/autojs when started by path, the
// project dir when started as a project)
function findRoot () {
  let dir = files.cwd()
  for (let i = 0; i < 4 && dir; i++) {
    if (files.exists(files.join(dir, 'config/cycle.json'))) return String(dir)
    dir = new java.io.File(dir).getParent()
  }
  throw new Error('project root with config/cycle.json not found above ' + files.cwd())
}

function readJson (path) {
  return JSON.parse(files.read(path))
}

function basename (path) {
  return String(path).split('/').pop()
}


function openProject (root) {
  const templatesDir = files.join(root, 'resources/templates/vi')
  const hasTemplate = name => files.exists(files.join(templatesDir, name))
  const cycleConfig = readJson(files.join(root, 'config/cycle.json'))
  const marchesTotal = cycleConfig.marches_total === undefined ? 5 : cycleConfig.marches_total
  const rallyReservedMarches = cycleConfig.rally_reserved_marches === undefined ? 0 : cycleConfig.rally_reserved_marches

  function loadTask (id) {
    const task = manifest.withMarchCapacity(
      readJson(files.join(root, 'config/tasks/' + id + '.json')),
      marchesTotal,
      rallyReservedMarches
    )
    const problems = manifest.validateTask(task, hasTemplate)
    if (problems.length) throw new Error(id + ': ' + problems.join('; '))
    return task
  }

  // config/observe-targets.json -> popup-recovery city fallback targets
  function cityTargets () {
    return readJson(files.join(root, 'config/observe-targets.json')).targets.map(t => ({
      template: basename(t.template),
      region: t.region,
      threshold: t.threshold,
      required: t.required !== false
    }))
  }

  return {
    root: root,
    templatesDir: templatesDir,
    cycle: () => cycleConfig,
    tutorial: () => readJson(files.join(root, 'config/tutorial.json')),
    loadTask: loadTask,
    cityTargets: cityTargets,
    logsDir: files.join(root, 'logs')
  }
}

module.exports = { findRoot: findRoot, openProject: openProject }
