'use strict'
// Wires the core cycle (src/core) to AutoX: template store, phone device,
// persisted cycle state. Runs on a worker thread started by main.js after
// requestScreenCapture was granted.

const projectFiles = require('./project-files.js')
const visionLib = require('./vision.js')
const deviceLib = require('./device.js')
const manifest = require('../../src/core/task-manifest.js')
const recovery = require('../../src/core/popup-recovery.js')
const daily = require('../../src/core/daily-run.js')
const cycle = require('../../src/core/cycle-scheduler.js')
const rally = require('../../src/core/rally-watcher.js')
const tutorial = require('../../src/core/tutorial-runner.js')
const shieldGuard = require('../../src/core/shield-guard.js')

const dienKy = require('../../src/core/dien-ky.js')
const STATE_KEY = 'cycle-state'

// settings: {tasks: [{id, minutes}], retry_min, rally_watch, tutorial, hours}
// hooks: {storage (storages.create), write(line), stopRequested(), pass(fn),
//   scaling (config/cycle.json screen_scaling; device.js maps 1080x2400 to a
//   scaled 20:9 screen when true)}
// Returns the stop reason.
function runBot (settings, hooks) {
  const project = projectFiles.openProject(projectFiles.findRoot())
  const store = visionLib.createTemplateStore(project.templatesDir)
  const phone = deviceLib.createPhone({
    store: store,
    write: hooks.write,
    stopRequested: hooks.stopRequested,
    pass: hooks.pass,
    scaling: hooks.scaling === true,
    shotsDir: files.join(project.logsDir, 'shots')
  })
  const cityTargets = project.cityTargets()

  // Load every template once up front; a broken manifest only fails its task
  store.preload(recovery.templates.concat(cityTargets.map(t => t.template)))
  store.preload(dienKy.templates)
  settings.tasks.forEach(t => {
    try {
      store.preload(manifest.taskTemplates(project.loadTask(t.id)))
    } catch (err) {
      phone.log({ action: 'config-invalid', task: t.id, why: String(err && err.message ? err.message : err) })
    }
  })
  const idle = cycle.idleMode(settings)
  let tutorialCfg = null
  if (idle === 'rally') store.preload(rally.templates)
  if (idle === 'tutorial') {
    tutorialCfg = project.tutorial()
    store.preload(tutorial.tutorialTemplates(tutorialCfg))
    store.handVariants(tutorialCfg.hand)
  }
  // Shield guard for BlueStacks - runs alongside other watchers
  let shield = null
  if (settings.shield_guard) {
    try {
      store.preload(shieldGuard.templates)
      shield = shieldGuard.createShieldGuard(phone, { write: hooks.write })
    } catch (e) {
      phone.log({ action: 'shield-guard-init-failed', why: String(e) })
    }
  }
  // One watcher per run. Gathers outrank ally rallies: a rally never recalls a gather
  const watcher = rally.createRallyWatcher(phone, { cityTargets: cityTargets, formationSlots: settings.rally_formations, recallForRally: false })

  return cycle.runCycle(phone, settings, {
    loadState: () => hooks.storage.get(STATE_KEY, {}),
    saveState: state => hooks.storage.put(STATE_KEY, state),
    runDaily: ids => {
      const result = daily.runDaily(phone, project.loadTask, {
        taskIds: ids,
        cityOptionalTaskIds: ['banquet-auto-join'],
        cityTargets: cityTargets,
        customRunners: { 'dien-ky': dienKy.runDienKy }
      })
      return result
    },
    watchRallies: slotEnd => {
      // Run shield guard check before rally watch
      if (shield) shield.guard()
      return watcher.run(slotEnd)
    },
    playTutorial: slotEnd => tutorial.runTutorial(phone, tutorialCfg, { slotEnd: slotEnd })
   })
}

module.exports = { runBot: runBot, STATE_KEY: STATE_KEY }
