'use strict'
// Offline parity check on the phone (no taps, no capture): for every
// {frame, task} in <project>/replay-input.json (built by
// tools/autox_replay_compare.py), load the frame with images.read, run
// decideStep for every step of the task, and write
// <project>/replay-output.json rows {frame, task, step, kind, point,
// swipe_to (drag end when the tap is a swipe), why}.

const projectFiles = require('./project-files.js')
const visionLib = require('./vision.js')
const engine = require('../../src/core/task-engine.js')

function main () {
  const project = projectFiles.openProject(projectFiles.findRoot())
  const store = visionLib.createTemplateStore(project.templatesDir)
  const input = JSON.parse(files.read(files.join(project.root, 'replay-input.json')))
  const tasks = {}
  const rows = []
  const started = Date.now()
  input.forEach(entry => {
    if (!tasks[entry.task]) tasks[entry.task] = project.loadTask(entry.task)
    const img = images.read(files.join(project.root, entry.frame))
    if (!img) {
      rows.push({ frame: entry.frame, task: entry.task, error: 'frame not readable' })
      return
    }
    const vision = visionLib.createVision(img, store, true)
    try {
      tasks[entry.task].steps.forEach(step => {
        let t0 = Date.now()
        try {
          let d = engine.decideStep(vision, step)
          rows.push({ frame: entry.frame, task: entry.task, step: step.id, kind: d.kind, point: d.point, swipe_to: d.kind === 'tap' && step.swipe_to ? step.swipe_to : null, why: d.why, ms: Date.now() - t0 })
        } catch (err) {
          rows.push({ frame: entry.frame, task: entry.task, step: step.id, error: String(err) })
        }
      })
    } finally {
      vision.release()
    }
  })
  files.write(files.join(project.root, 'replay-output.json'), JSON.stringify(rows, null, 1))
  const message = `replay: ${rows.length} decisions on ${input.length} frames in ${Date.now() - started} ms`
  log(message)
  toast(message)
}

main()
