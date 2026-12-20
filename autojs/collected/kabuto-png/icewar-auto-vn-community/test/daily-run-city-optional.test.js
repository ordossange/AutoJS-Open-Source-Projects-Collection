'use strict'

const test = require('node:test')
const assert = require('node:assert/strict')
const { runDaily } = require('../autox/src/core/daily-run.js')
const { createFakePhone } = require('./fake-phone.js')

test('city-optional banquet task can start on the world map and return to the city', () => {
  const phone = createFakePhone({
    screen: { templates: { 'banquet-event-icon.png': [100, 1800, 190, 1860] } },
    onTap: (x, y, p) => {
      if (x === 145 && y === 1830) {
        p.screen = { templates: { 'xuat-thanh-label.png': [900, 2310, 1000, 2360] } }
      }
    }
  })
  const task = {
    id: 'banquet-auto-join',
    risk: 'free',
    steps: [{
      id: 'open',
      target_template: { template: 'banquet-event-icon.png', region: [0, 100, 1080, 2250] }
    }]
  }

  const result = runDaily(phone, () => task, {
    taskIds: ['banquet-auto-join'],
    cityOptionalTaskIds: ['banquet-auto-join']
  })

  assert.equal(result.success, true)
  assert.deepEqual(phone.taps, [[145, 1830]])
})
