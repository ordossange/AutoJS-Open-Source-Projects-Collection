'use strict'
// Port of tools/task_config_validator.py (minus the template-fits-region size
// check, which the PC validator run by tools/deploy_autox.py covers): a
// manifest with any problem never loads on the phone.

const c = require('./js-compat.js')
const ANCHORS = require('./screen-geometry.js').ANCHORS

// `free`: no resource spent. `approved`: spends something the user approved
// (stamina, marches, basic resources for troop training and research). Anything else can never load.
const RISKS = ['free', 'approved']
const TASK_KEYS = ['id', 'name', 'description', 'risk', 'max_taps', 'max_duration_ms', 'steps']
const STEP_KEYS = [
  'id', 'group', 'target_coords', 'target_template', 'guard', 'require',
  'expect', 'repeat', 'settle_ms', 'wait_ms', 'note', 'swipe_to', 'gate', 'anchor', 'goal'
]

function isObject (value) {
  return value !== null && typeof value === 'object' && !Array.isArray(value)
}

function isUnit (value) {
  return typeof value === 'number' && value > 0 && value <= 1
}

function pointOk (point) {
  return Array.isArray(point) && point.length === 2 && c.isInt(point[0]) && c.isInt(point[1]) &&
    point[0] >= 0 && point[0] < c.SCREEN_W && point[1] >= 0 && point[1] < c.SCREEN_H
}

function regionProblems (where, region) {
  if (!(Array.isArray(region) && region.length === 4 && region.every(c.isInt))) {
    return [where + ': region must be [x0, y0, x1, y1] integers']
  }
  if (!(region[0] >= 0 && region[0] < region[2] && region[2] <= c.SCREEN_W &&
        region[1] >= 0 && region[1] < region[3] && region[3] <= c.SCREEN_H)) {
    return [`${where}: region ${JSON.stringify(region)} is empty or outside ${c.SCREEN_W}x${c.SCREEN_H}`]
  }
  return []
}

function unknownKeys (where, object, allowed) {
  return Object.keys(object).filter(k => !c.contains(allowed, k)).sort()
    .map(k => `${where}: unknown key '${k}'`)
}

// Optional vertical placement on a scaled screen (docs/screen-compatibility.md)
function anchorProblems (where, object) {
  return c.has(object, 'anchor') && !c.contains(ANCHORS, object.anchor)
    ? [where + ": anchor must be 'top', 'centre' or 'bottom'"]
    : []
}

function conditionProblems (where, cond, hasTemplate) {
  if (!isObject(cond)) return [where + ': condition must be an object']
  let problems
  if (c.has(cond, 'template')) {
    problems = hasTemplate(cond.template)
      ? regionProblems(where, cond.region)
      : [`${where}: template '${cond.template}' not found`]
    if (c.has(cond, 'threshold') && !isUnit(cond.threshold)) {
      problems.push(where + ': threshold must be in (0, 1]')
    }
    return problems.concat(anchorProblems(where, cond), unknownKeys(where, cond, ['template', 'region', 'absent', 'threshold', 'anchor']))
  }
  if (c.has(cond, 'dominant')) {
    problems = regionProblems(where, cond.region)
    if (!c.contains(['r', 'g', 'b'], cond.dominant)) {
      problems.push(where + ": dominant must be 'r', 'g' or 'b'")
    }
    return problems.concat(anchorProblems(where, cond), unknownKeys(where, cond, ['dominant', 'region', 'margin', 'anchor']))
  }
  if (c.has(cond, 'colorful')) {
    problems = regionProblems(where, cond.region)
    if (cond.colorful !== true) problems.push(where + ': colorful must be true')
    return problems.concat(anchorProblems(where, cond), unknownKeys(where, cond, ['colorful', 'region', 'margin', 'anchor']))
  }
  return [where + ": condition needs 'template', 'dominant' or 'colorful'"]
}

function conditionsProblems (where, conds, hasTemplate) {
  if (!(Array.isArray(conds) && conds.length)) {
    return [where + ': must be a non-empty list of conditions']
  }
  let problems = []
  conds.forEach((cond, i) => {
    problems = problems.concat(conditionProblems(`${where}[${i}]`, cond, hasTemplate))
  })
  return problems
}

function stepProblems (where, step, hasTemplate) {
  if (!isObject(step)) return [where + ': step must be an object']
  let problems = unknownKeys(where, step, STEP_KEYS).concat(anchorProblems(where, step))
  ;['guard', 'require', 'expect'].forEach(key => {
    if (c.has(step, key)) {
      problems = problems.concat(conditionsProblems(where + '.' + key, step[key], hasTemplate))
    }
  })
  // gate: a name closed for the rest of the round when this step's guard
  // skips it; later tasks with a step of the same gate are not started
  if (c.has(step, 'gate') && !(typeof step.gate === 'string' && /^[a-z0-9-]+$/.test(step.gate))) {
    problems.push(where + ': gate must be a lowercase name')
  } else if (c.has(step, 'gate') && !c.has(step, 'guard')) {
    problems.push(where + ': gate needs a guard')
  }
  const coords = c.has(step, 'target_coords')
  const located = c.has(step, 'target_template')
  if (coords && located) problems.push(where + ': use either target_coords or target_template')
  if (coords && !pointOk(step.target_coords)) {
    problems.push(where + ': target_coords must be an on-screen [x, y]')
  }
  if (located) {
    problems = problems.concat(conditionProblems(where + '.target_template', step.target_template, hasTemplate))
  }
  if (c.has(step, 'goal') && step.goal !== true) {
    problems.push(where + ': goal must be true')
  } else if (step.goal === true && !(coords || located)) {
    problems.push(where + ': goal needs a target')
  }
  if (c.has(step, 'expect') && !(coords || located)) {
    problems.push(where + ': expect needs a target to check after')
  }
  if (c.has(step, 'swipe_to')) {
    if (!(coords || located)) problems.push(where + ': swipe_to needs a start target')
    if (!pointOk(step.swipe_to)) problems.push(where + ': swipe_to must be an on-screen [x, y]')
  }
  const rechecked = c.has(step, 'guard') || located
  const repeat = c.get(step, 'repeat', 1)
  if (!(c.isInt(repeat) && repeat >= 1 && repeat <= 50)) {
    problems.push(where + ': repeat must be an integer in [1, 50]')
  } else if (repeat > 1 && !rechecked) {
    problems.push(where + ': repeat needs a guard or target_template')
  }
  const settle = c.get(step, 'settle_ms', 1000)
  if (!(c.isInt(settle) && settle >= 0 && settle <= 30000)) {
    problems.push(where + ': settle_ms must be an integer in [0, 30000]')
  }
  const wait = c.get(step, 'wait_ms', 0)
  if (!(c.isInt(wait) && wait >= 0 && wait <= 300000)) {
    problems.push(where + ': wait_ms must be an integer in [0, 300000]')
  } else if (wait && !rechecked) {
    problems.push(where + ': wait_ms needs a guard or target_template')
  }
  return problems
}

// Every problem in a task manifest; empty when it is safe to run.
// hasTemplate(name) -> bool tells whether the template file exists.
function validateTask (task, hasTemplate) {
  if (!isObject(task)) return ['task must be a JSON object']
  const problems = unknownKeys('task', task, TASK_KEYS)
  if (typeof task.id !== 'string') problems.push('id must be a string')
  if (!c.contains(RISKS, task.risk)) {
    problems.push(`risk must be one of free, approved (got ${JSON.stringify(task.risk)})`)
  }
  const maxTaps = c.get(task, 'max_taps', 100)
  if (!(c.isInt(maxTaps) && maxTaps > 0)) problems.push('max_taps must be a positive integer')
  const maxDuration = c.get(task, 'max_duration_ms', 300000)
  if (!(c.isInt(maxDuration) && maxDuration >= 300000 && maxDuration <= 1800000)) {
    problems.push('max_duration_ms must be an integer in [300000, 1800000]')
  }
  const steps = task.steps
  if (!(Array.isArray(steps) && steps.length)) return problems.concat(['steps must be a non-empty list'])
  const ids = steps.filter(isObject).map(s => s.id)
  const unique = ids.filter((id, i) => ids.indexOf(id) === i)
  if (unique.length !== ids.length || ids.some(id => id === undefined || id === null)) {
    problems.push('every step needs a unique id')
  }
  let all = problems
  steps.forEach((step, i) => {
    const name = isObject(step) && c.has(step, 'id') ? step.id : i
    all = all.concat(stepProblems(`steps[${i}] ${name}`, step, hasTemplate))
  })
  return all
}

// Task manifests use the five-march full counter as their portable marker.
// Specialize it for the account capacity and, when a rally march is reserved,
// block both the reservation threshold and the fully-busy race state.
function withMarchCapacity (task, total, reserved) {
  if (total !== 5 && total !== 6) throw new Error('marches_total must be 5 or 6')
  const kept = reserved === undefined ? 0 : reserved
  if (!(c.isInt(kept) && kept >= 0 && kept < total)) {
    throw new Error('rally_reserved_marches must be an integer below marches_total')
  }
  const threshold = total - kept
  const thresholdTemplate = 'hanh-quan-' + threshold + '-of-' + total + '.png'
  const fullTemplate = 'hanh-quan-' + total + '-of-' + total + '.png'
  const counterRegion = [300, 430, 356, 530]

  function specializedCondition (cond) {
    if (!(cond && cond.template === 'hanh-quan-5-of-5.png')) return [cond]
    const first = c.merge({}, cond, { template: thresholdTemplate, region: counterRegion })
    if (threshold === total || cond.absent !== true) return [first]
    return [first, c.merge({}, cond, { template: fullTemplate, region: counterRegion })]
  }

  task.steps.forEach(step => {
    ;['require', 'guard', 'expect'].forEach(key => {
      if (!c.has(step, key)) return
      let conditions = []
      step[key].forEach(cond => { conditions = conditions.concat(specializedCondition(cond)) })
      step[key] = conditions
    })
    if (step.target_template && step.target_template.template === 'hanh-quan-5-of-5.png') {
      step.target_template = specializedCondition(step.target_template)[0]
    }
  })
  return task
}

// Template names a manifest matches, for preloading
function taskTemplates (task) {
  const names = []
  function add (cond) {
    if (cond && cond.template && !c.contains(names, cond.template)) names.push(cond.template)
  }
  task.steps.forEach(step => {
    ;['require', 'guard', 'expect'].forEach(key => c.get(step, key, []).forEach(add))
    add(step.target_template)
  })
  return names
}

module.exports = {
  RISKS: RISKS,
  validateTask: validateTask,
  withMarchCapacity: withMarchCapacity,
  taskTemplates: taskTemplates
}
