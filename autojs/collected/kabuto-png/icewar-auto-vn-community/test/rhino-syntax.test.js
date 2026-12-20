'use strict'
// AutoX runs src/core and runtime/autojs on Rhino 1.7.14, which Node's syntax
// check does not cover: no class, default/rest params, spread, computed keys,
// shorthand methods, async/await, optional chaining or `??`. Rhino's `const`
// is not reliably block-scoped either (a loop body may keep its first value,
// and a `const` in an if/try block clashes with the same name declared
// anywhere else in the function: 'redeclaration of const'), so loops declare
// with `let` and a function never reuses a name it declared with `const`.

const test = require('node:test')
const assert = require('node:assert/strict')
const fs = require('node:fs')
const path = require('node:path')

const ROOT = path.join(__dirname, '..')
const DIRS = ['autox/src/core', 'autox/runtime/autojs']

// Blank out comments and string/template literal bodies (keeps line numbers)
function codeOnly (source) {
  return source
    .replace(/\/\*[\s\S]*?\*\//g, m => m.replace(/[^\n]/g, ' '))
    .replace(/'(?:\\.|[^'\\\n])*'|"(?:\\.|[^"\\\n])*"|`(?:\\.|[^`\\])*`/g, m => m.replace(/[^\n]/g, ' '))
    .replace(/\/\/[^\n]*/g, m => m.replace(/./g, ' '))
}

const RULES = [
  [/\bclass\s+[A-Za-z_$]/, 'class'],
  [/\.\.\./, 'spread/rest'],
  [/\basync\b|\bawait\b/, 'async/await'],
  [/\?\.(?!\d)/, 'optional chaining'],
  [/\?\?/, 'nullish coalescing'],
  [/[{,]\s*\[[^\]]*\]\s*:/, 'computed property'],
  [/function\s*[\w$]*\s*\([^)]*[^=!<>]=[^=>][^)]*\)/, 'default parameter'],
  [/\(([\w$\s,]*[\w$]\s*=[^=>][^()]*)\)\s*=>/, 'default parameter (arrow)'],
  [/^\s*(?!if\b|for\b|while\b|switch\b|catch\b|function\b|return\b)[\w$]+\s*\([^)]*\)\s*\{/m, 'shorthand method']
]

// `const` inside a for/while/do body (or as the loop variable). A loop whose
// header line does not end in `{` is a braceless one-liner: no declarations.
function constInLoop (code) {
  const stack = []
  let pendingLoop = false
  const token = /\b(for|while|do|const)\b|[{}]/g
  let m
  while ((m = token.exec(code)) !== null) {
    if (m[0] === '{') {
      stack.push(pendingLoop)
      pendingLoop = false
    } else if (m[0] === '}') {
      stack.pop()
    } else if (m[0] === 'const') {
      if (pendingLoop || stack.indexOf(true) !== -1) {
        return code.slice(m.index, code.indexOf('\n', m.index)).trim()
      }
    } else {
      const lineEnd = code.indexOf('\n', m.index)
      const header = code.slice(m.index, lineEnd === -1 ? code.length : lineEnd)
      if (/^(for|while)\s*\(\s*const\b/.test(header)) return header.trim()
      pendingLoop = /\{\s*$/.test(header)
    }
  }
  return null
}

// `const` names declared twice within one function body (nested blocks
// included, nested functions excluded)
function constRedeclared (code) {
  const scopes = [new Map()]
  const kinds = []
  let pendingFunction = false
  const token = /\bfunction\b|=>|\b(const|let|var)\s+([\w$]+)|[{}]/g
  let m
  while ((m = token.exec(code)) !== null) {
    if (m[0] === 'function' || m[0] === '=>') {
      pendingFunction = true
    } else if (m[0] === '{') {
      kinds.push(pendingFunction)
      if (pendingFunction) scopes.push(new Map())
      pendingFunction = false
    } else if (m[0] === '}') {
      if (kinds.pop()) scopes.pop()
    } else {
      const names = scopes[scopes.length - 1]
      const before = names.get(m[2])
      if (before && (before === 'const' || m[1] === 'const')) return `${m[1]} ${m[2]}`
      names.set(m[2], before === 'const' ? before : m[1])
    }
  }
  return null
}

test('runtime and core sources avoid syntax Rhino 1.7.14 lacks', () => {
  const problems = []
  DIRS.forEach(dir => {
    fs.readdirSync(path.join(ROOT, dir)).filter(f => f.endsWith('.js')).forEach(file => {
      const code = codeOnly(fs.readFileSync(path.join(ROOT, dir, file), 'utf8'))
      RULES.forEach(rule => {
        const match = rule[0].exec(code)
        if (match) problems.push(`${dir}/${file}: ${rule[1]}: ${match[0].trim().slice(0, 60)}`)
      })
      const loopConst = constInLoop(code)
      if (loopConst) problems.push(`${dir}/${file}: const in loop: ${loopConst}`)
      const redeclared = constRedeclared(code)
      if (redeclared) problems.push(`${dir}/${file}: const redeclared in one function: ${redeclared}`)
    })
  })
  assert.deepEqual(problems, [])
})
