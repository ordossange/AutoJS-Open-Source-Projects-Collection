import {Editor} from './editor'

let {test} = require('tap')

test(async ({equals}) => {
    let e = new Editor()

    e.feed('hello world?')
    e.move_cursor_x(-1)
    e.insert('!')
    e.move_cursor_x(1)
    e.backspace()

    e.move_cursor_x(-1)
    e.insertNewline()
    e.feed('hmm...')
    e.move_cursor_x(-6)
    e.backspace()

    e.move_cursor_y(-1)
    e.move_cursor_x(e.line.end)
    e.feed('.')

    equals(e.toString(), 'hello world.')
})
