import React from 'react'
import ReactDom from 'react-dom'
import assert from 'assert'
import { Tokenizer, Token } from './src/tokenizer'

let root = document.getElementById('root')
let e = document.getElementById('editor')!

var suggest: string | null = null

import { Editor } from './src/editor'
import { Line } from './src/line';
let editor = Editor.New()

let modifiers = {}
let MODIFIERS = {
    META: 91,
    META_RIGHT: 93,
    SHIFT: 16,
    ALT: 18,
    CONTRO: 17,
}
let R_MODIFIERS = {}
for (let [key, val] of Object.entries(MODIFIERS)) {
    R_MODIFIERS[val] = key
}

let KEYS = {
    TAB: 9,
    BACKSPACE: 8,
    ENTER: 13,
    ESCAPE: 27,
    ARROW_LEFT: 37,
    ARROW_RIGHT: 39,
    ARROW_UP: 38,
    ARROW_DOWN: 40,
}
let R_KEYS = {}
for (let [key, val] of Object.entries(KEYS)) {
    R_KEYS[val] = key
}
e.addEventListener('paste', event => {
    event.preventDefault();
    let text = event.clipboardData!.getData('text')
    text = text.replace(/ /g, '\u00A0')
    text = text.replace(/\t/g, '\u0009')
    feed(text)
    render()
})
class Range {
    static GetFromWindow(): Range {
        let sel = window.getSelection()!
        return Range.FromSelection(sel)
    }
    static FromSelection(sel: Selection): Range {
        let p0 = Position.FromNodeOffset(sel.anchorNode!, sel.anchorOffset)
        let p1 = Position.FromNodeOffset(sel.focusNode!, sel.focusOffset)
        if (Position.gt(p0, p1)) {
            return new Range(p1, p0)
        } else {
            return new Range(p0, p1)
        }
    }
    private constructor(
        public start: Position,
        public end: Position,
    ) { }
    get length(): number {
        if (Position.eq(this.start, this.end)) {
            return 0
        } else {
            return 1
        }
    }
}
class Position {
    node: any
    offset: any
    static FromNodeOffset(node, offset) {
        let p = new Position()
        p.node = node
        p.offset = offset
        return p
    }
    get x() {
        let node = this.node
        while (!(node.dataset && node.dataset.offset)) {
            node = node.parentNode
            assert(node)
        }
        let { offset } = node.dataset
        return +(offset) + this.offset
    }
    get y() {
        let node = this.node
        while (!(node.dataset && node.dataset.row)) {
            node = node.parentNode
            assert(node)
        }
        let { row } = node.dataset
        return +row
    }
    static eq(left, right) {
        return (left.y === right.y && left.x === right.x)
    }
    static gt(left, right) {
        return left.y > right.y || (left.y === right.y && left.x > right.x)
    }
}

let input_max_lines = 10
function input(key) {

    // if text is highlighted, replace it
    let r = Range.GetFromWindow()
    if (r.length > 0) {
        editor.remove_position_range(r.start, r.end)
    }

    // special processing
    switch (key) {
        case '\n': {
            if (editor.lines.length > input_max_lines) {
                warn()

                // return false to indicate no more input
                return false
            }
            let r = Range.GetFromWindow()
            if (r.length > 0) {
                editor.remove_position_range(r.start, r.end)
            }
            editor.insertNewline()
            break
        }
        case ' ': {
            // insert a &nbsp; instead
            editor.insert('\u00A0')
            break
        }
        default: {
            // insert the inputted key
            editor.insert(key)
        }
    }

    // return true if we should accept more input
    return true
}
function feed(str) {
    for (let c of str) {
        if (!input(c)) break
    }
    render()
}

e.addEventListener('keydown', function (event) {
    let { keyCode, key } = event
    if (Object.values(MODIFIERS).indexOf(keyCode) >= 0) {
        // modifiers[R_MODIFIERS[keyCode]] = true
        return
    }
    if (event.shiftKey && Object.values(KEYS).indexOf(keyCode) >= 0) {
        return
    }
    if (event.metaKey) {
        // this allows CMD+R to reload the page
        // CMD+A to select-all
        // CMD+C to copy
        return
    }

    event.preventDefault()
    switch (R_KEYS[keyCode]) {
        case 'TAB': {
            if (suggest) {
                feed(suggest)
            }
            break
        }
        case 'BACKSPACE': {
            var sel = window.getSelection()!

            if (sel.anchorNode == e) {
                // this happens when you backspace on an otherwise empty text
                return render()
            }

            let from = Position.FromNodeOffset(sel.anchorNode, sel.anchorOffset)
            let until = Position.FromNodeOffset(sel.focusNode, sel.focusOffset)

            if (Position.gt(from, until)) {
                editor.remove_position_range(until, from)
            } else {
                editor.remove_position_range(from, until)
            }

            break
        }
        case 'ARROW_UP': {
            if (editor.y === 0) {
                editor.jump_cursor_x(0)
            } else if (event.metaKey) {
                editor.jump_cursor_y(0)
                editor.jump_cursor_x(0)
            } else {
                editor.move_cursor_y(-1)
            }
            break
        }
        case 'ARROW_DOWN': {
            if (editor.y === editor.lines.last) {
                editor.jump_cursor_x(editor.line.next)
            } else if (event.metaKey) {
                editor.jump_cursor_y(editor.lines.last)
                editor.jump_cursor_x(editor.line.next)
            } else {
                editor.move_cursor_y(1)
            }
            break
        }
        case 'ARROW_LEFT': {
            if (event.metaKey) {
                editor.jump_cursor_x(0)
            } else {
                editor.move_cursor_x(-1)
            }
            break
        }
        case 'ARROW_RIGHT': {
            if (event.metaKey) {
                editor.jump_cursor_x(editor.line.end)
            } else {
                editor.move_cursor_x(1)
            }
            break
        }
        case 'ENTER': {
            key = '\n'
        }
        default: {
            input(key)
        }
    }

    return render()
})

function warn() {
    ReactDom.render(
        React.createElement('div', null, 'cannot add more than 10 lines'),
        document.querySelector('#warn'),
    )
    setTimeout(() => {
        ReactDom.render(
            React.createElement('div', null),
            document.querySelector('#warn'),
        )
    }, 2000)
}

let t = new Tokenizer()

function RLine({ line, data_id, tokens }: { line: Line<string>, data_id: any, tokens: Token[][] }) {
    let o: any = []
    let offset = 0
    let token_list = tokens[data_id] || []
    if (token_list.length === 0) {
        return React.createElement('div', { "data-row": data_id, id: `row-${data_id}`, "data-offset": offset, "data-size": 0 },
            React.createElement('span', { "data-offset": offset, "data-size": 0 }, "\u200B"))
    }
    for (let token of token_list) {
        let { row, col, type, value } = token
        let size = value.length
        let kkey = `${col}.${row}`
        o.push(React.createElement('span', { key: kkey, "data-row": row, "data-col": col, className: `type-${type}`, "data-offset": offset, "data-size": size }, value))
        offset += value.length
    }
    return React.createElement('div', { "data-row": data_id, id: `row-${data_id}` }, o)
}

function Suggest({ coords, children }) {
    return React.createElement('div', {
        className: 'suggest',
        style: {
            position: 'fixed',
            left: coords.x,
            top: coords.y,
        }
    }, children)
}

function EditorElement() {
    let o: any = []
    let data_id = 0
    let z = editor.toString()
    let tokens: Token[][] = Array.from(Tokenizer.batch_newlines(t.tokenize(z)))
    for (let line of editor) {
        let { key } = line
        let l = React.createElement(RLine, { key, data_id, line, tokens }, '')
        o.push(l)
        data_id++
    }
    return o
}

e.addEventListener('keyup', function (event) {
    const { keyCode, key } = event
    event.preventDefault()
    if (Object.values(MODIFIERS).indexOf(keyCode) > 0) {
        modifiers[R_MODIFIERS[keyCode]] = false
        return
    }
})

function Gutter({ rows, editor_root }) {
    let out: any = []
    for (let i = 0; i < rows; i++) {
        let height = editor_root.querySelector(`#row-${i}`)!.offsetHeight
        out.push(React.createElement('div', { key: i, style: { height } }, i))
    }
    return out
}

let gutter = document.querySelector('#gutter')

function render() {
    ReactDom.render(
        React.createElement(EditorElement, {}, ''),
        e)

    ReactDom.render(
        React.createElement(Gutter, { rows: editor.lines.length, editor_root: e }),
        gutter)

    let words = editor.head()

    fetch('/api/v1/predict', {
        method: 'POST',
        cache: 'no-cache',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify({ words }),
    })
        .then(res => res.json())
        .then(json => {
            if (json) {
                let coords = getSelectionCoords()

                suggest = json.map(t => t.token).join('')

                ReactDom.render(
                    React.createElement(Suggest, { coords, children: [suggest] }, suggest),
                    root)
            } else {
                suggest = null
                ReactDom.render(
                    React.createElement('div', {}),
                    root)
            }
        })
        .catch(e => console.error(e))

    // fetch('/api/v1/endofline', {
    //     method: 'POST',
    //     cache: 'no-cache',
    //     headers: {
    //         'Content-Type': 'application/json',
    //     },
    //     body: JSON.stringify({ words }),
    // })
    //     .then(res => res.json())
    //     .then(json => {
    //         if (json) {
    //             json = json
    //                 .replace(/\s+/, '\u00A0')
    //                 .replace(/\n+/, '')
    //             let coords = getSelectionCoords()
    //             suggest = json
    //             ReactDom.render(
    //                 React.createElement(Suggest, { coords, children: [json] }, json),
    //                 root)
    //         } else {
    //             suggest = null
    //             ReactDom.render(
    //                 React.createElement('div', {}),
    //                 root)
    //         }
    //     })
    //     .catch(e => console.error(e))

    var range = document.createRange()
    var sel = window.getSelection()!

    let row: any = e.childNodes[editor.y]
    let n = 0
    let c: any = null
    for (let child of row.childNodes) {
        let offset = +child.dataset.offset
        let size = +child.dataset.size
        if (editor.x >= offset && editor.x <= offset + size) {
            n = editor.x - offset
            c = child
            break
        }
    }

    range.setStart(c.firstChild, n)
    range.collapse(true)
    sel.removeAllRanges()
    sel.addRange(range)
}

function getSelectionCoords() {
    let sel = window.getSelection()!
    let node: any = sel.anchorNode
    while (!node.getBoundingClientRect) {
        node = node.parentNode
    }
    let { x, y, width, height } = node.getBoundingClientRect()
    return { x: x + width + 10, y }
}

render()
