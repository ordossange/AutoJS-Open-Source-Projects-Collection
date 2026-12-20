'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const fs = require('node:fs')
const path = require('node:path')
const { runTask } = require('../autox/src/core/task-engine.js')
const { createFakePhone } = require('./fake-phone.js')

const manifest = JSON.parse(fs.readFileSync(
  path.join(__dirname, '../autox/config/tasks/banquet-auto-join.json'),
  'utf8'
))

test('banquet watcher chooses the first available card, proves attendance, and returns to the city', () => {
  const phone = createFakePhone({
    screen: { templates: { 'banquet-event-icon.png': [100, 1800, 190, 1860] } },
    onTap: (x, y, p) => {
      if (x === 145 && y === 1830) {
        p.screen = { templates: {
          'banquet-list-title.png': [340, 480, 740, 550],
          'banquet-list-join.png': [775, 680, 995, 740]
        } }
      } else if (x === 885 && y === 710) {
        p.screen = { templates: {
          'banquet-attend.png': [320, 840, 540, 905]
        } }
      } else if (x === 430 && y === 872) {
        p.screen = { templates: {
          'banquet-attended-status.png': [350, 1280, 730, 1340],
          'thanh-tran-label.png': [900, 2310, 1000, 2360]
        } }
      } else if (x === 950 && y === 2335) {
        p.screen = { templates: { 'xuat-thanh-label.png': [900, 2310, 1000, 2360] } }
      }
    }
  })

  const result = runTask(phone, manifest, { action: true })

  assert.equal(result.success, true)
  assert.equal(result.taps, 4)
  assert.deepEqual(phone.taps, [[145, 1830], [885, 710], [430, 872], [950, 2335]])
})

test('banquet watcher exits safely when the enrollment icon is absent', () => {
  const phone = createFakePhone({ screen: { templates: {} } })

  const result = runTask(phone, manifest, { action: true })

  assert.equal(result.success, true)
  assert.deepEqual(result.closedGates, ['banquet-window-closed'])
  assert.deepEqual(phone.taps, [])
})
