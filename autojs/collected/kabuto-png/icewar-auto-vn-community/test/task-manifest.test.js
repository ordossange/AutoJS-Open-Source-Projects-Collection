'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const fs = require('node:fs')
const path = require('node:path')
const { validateTask, withMarchCapacity } = require('../autox/src/core/task-manifest.js')

const ROOT = path.join(__dirname, '..')
const TEMPLATES = path.join(ROOT, 'autox/resources/templates/vi')
const hasTemplate = name => fs.existsSync(path.join(TEMPLATES, name))

test('every repo task manifest passes the on-phone validator', () => {
  const dir = path.join(ROOT, 'autox/config/tasks')
  const problems = []
  fs.readdirSync(dir).filter(f => f.endsWith('.json')).forEach(file => {
    const task = JSON.parse(fs.readFileSync(path.join(dir, file), 'utf8'))
    problems.push.apply(problems, validateTask(task, hasTemplate).map(p => file + ': ' + p))
  })
  assert.deepEqual(problems, [])
})

test('Dân Tâm dismisses tap-to-continue rewards before verifying the city', () => {
  const task = JSON.parse(fs.readFileSync(path.join(ROOT, 'autox/config/tasks/dan-tam.json'), 'utf8'))
  const rewardIndex = task.steps.findIndex(step => step.id === 'dismiss-reward-continue')
  const verifyIndex = task.steps.findIndex(step => step.id === 'verify-back')
  assert.notEqual(rewardIndex, -1)
  assert.ok(rewardIndex < verifyIndex)
  assert.deepEqual(task.steps[rewardIndex].guard, [{
    template: 'reward-tap-continue.png',
    region: [300, 2240, 780, 2380]
  }])
})

test('march-capacity specialization reserves one march and blocks the full race state', () => {
  const task = () => ({
    id: 'gather',
    name: 'Gather',
    risk: 'approved',
    steps: [{
      id: 'free-march',
      guard: [{ template: 'hanh-quan-5-of-5.png', region: [300, 575, 356, 665], absent: true }]
    }]
  })
  assert.equal(withMarchCapacity(task(), 5).steps[0].guard[0].template, 'hanh-quan-5-of-5.png')
  assert.deepEqual(withMarchCapacity(task(), 5, 1).steps[0].guard.map(c => c.template), [
    'hanh-quan-4-of-5.png', 'hanh-quan-5-of-5.png'
  ])
  const six = withMarchCapacity(task(), 6, 1)
  assert.deepEqual(six.steps[0].guard.map(c => c.template), [
    'hanh-quan-5-of-6.png', 'hanh-quan-6-of-6.png'
  ])
  assert.deepEqual(six.steps[0].guard.map(c => c.region), [
    [300, 430, 356, 530], [300, 430, 356, 530]
  ])
  assert.deepEqual(validateTask(six, hasTemplate), [])
  assert.throws(() => withMarchCapacity(task(), 7), /marches_total must be 5 or 6/)
  assert.throws(() => withMarchCapacity(task(), 6, 6), /rally_reserved_marches/)
})

test('swipe_to needs a start target and an on-screen end point', () => {
  const task = steps => ({ id: 'x', name: 'x', risk: 'free', steps: steps })
  assert.deepEqual(validateTask(task([{ id: 'a', target_coords: [500, 1500], swipe_to: [500, 600] }]), hasTemplate), [])
  const problems = validateTask(task([{ id: 'a', swipe_to: [500, 9000] }]), hasTemplate)
  assert.equal(problems.some(p => p.indexOf('swipe_to needs a start target') !== -1), true)
  assert.equal(problems.some(p => p.indexOf('swipe_to must be an on-screen [x, y]') !== -1), true)
})

test('goal steps require a tappable target', () => {
  const task = steps => ({ id: 'x', name: 'x', risk: 'free', steps: steps })
  assert.deepEqual(validateTask(task([{ id: 'march', goal: true, target_coords: [500, 2300] }]), hasTemplate), [])
  assert.equal(validateTask(task([{ id: 'march', goal: true }]), hasTemplate)
    .some(p => p.includes('goal needs a target')), true)
  assert.equal(validateTask(task([{ id: 'march', goal: false, target_coords: [500, 2300] }]), hasTemplate)
    .some(p => p.includes('goal must be true')), true)
})

test('long event tasks opt into bounded duration and wait limits', () => {
  const task = {
    id: 'long-event',
    name: 'Long event',
    risk: 'approved',
    max_duration_ms: 1800000,
    steps: [{
      id: 'result',
      target_template: {
        template: 'dong-trac-record-confirm.png',
        region: [250, 1350, 830, 1650]
      },
      wait_ms: 300000
    }]
  }
  assert.deepEqual(validateTask(task, hasTemplate), [])
  task.max_duration_ms = 1800001
  assert.equal(validateTask(task, hasTemplate).some(p => p.includes('max_duration_ms')), true)
  task.max_duration_ms = 1800000
  task.steps[0].wait_ms = 300001
  assert.equal(validateTask(task, hasTemplate).some(p => p.includes('wait_ms')), true)
})
