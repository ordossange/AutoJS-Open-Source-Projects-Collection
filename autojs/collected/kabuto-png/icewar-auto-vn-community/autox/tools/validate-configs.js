'use strict'

const fs = require('node:fs')
const path = require('node:path')
const manifest = require('../src/core/task-manifest.js')
const tutorial = require('../src/core/tutorial-runner.js')
const decider = require('../src/core/tutorial-decider.js')

const ROOT = path.resolve(__dirname, '../..')
const CONFIG = path.join(ROOT, 'autox/config')
const TEMPLATES = path.join(ROOT, 'autox/resources/templates/vi')
const problems = []

function loadJson (file) {
  try {
    return JSON.parse(fs.readFileSync(file, 'utf8'))
  } catch (error) {
    problems.push(`${path.relative(ROOT, file)}: ${error.message}`)
    return null
  }
}

function hasTemplate (name) {
  return typeof name === 'string' && fs.existsSync(path.join(TEMPLATES, name))
}

const cycle = loadJson(path.join(CONFIG, 'cycle.json'))
if (cycle && cycle.interval_min && typeof cycle.interval_min === 'object') {
  const marches = cycle.marches_total === undefined ? 5 : cycle.marches_total
  const reserved = cycle.rally_reserved_marches === undefined ? 0 : cycle.rally_reserved_marches
  Object.keys(cycle.interval_min).forEach(id => {
    const file = path.join(CONFIG, 'tasks', `${id}.json`)
    const task = loadJson(file)
    if (!task) return
    manifest.validateTask(manifest.withMarchCapacity(task, marches, reserved), hasTemplate)
      .forEach(problem => problems.push(`config/tasks/${id}.json: ${problem}`))
  })
} else if (cycle) {
  problems.push('config/cycle.json: interval_min must be an object')
}

const tutorialConfig = loadJson(path.join(CONFIG, 'tutorial.json'))
if (tutorialConfig) {
  try {
    tutorial.tutorialTemplates(tutorialConfig).forEach(name => {
      if (!hasTemplate(name)) problems.push(`config/tutorial.json: template ${JSON.stringify(name)} not found`)
    })
    decider.runRules(tutorialConfig)
    if (!(tutorialConfig.max_taps > 0)) problems.push('config/tutorial.json: max_taps must be positive')
    if (!(tutorialConfig.idle_timeout_s > 0)) problems.push('config/tutorial.json: idle_timeout_s must be positive')
  } catch (error) {
    problems.push(`config/tutorial.json: ${error.message}`)
  }
}

if (problems.length) {
  problems.forEach(problem => console.error(problem))
  process.exitCode = 1
}
