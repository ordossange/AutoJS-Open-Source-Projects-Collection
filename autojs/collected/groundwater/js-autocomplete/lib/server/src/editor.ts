import { Line } from './line'
import assert from 'assert'

export class Editor {
    x: number = 0 
    y: number = 0
    
    static key_generator = (() => {
        var i = 0
        return () => {
            return `key-${i++}`
        }
    })()

    static New() {
        let e = new Editor()
        return e
    }
    constructor(public lines: Line<Line<string>> = new Line(Editor.key_generator)) {
        lines.get_or_create_at(this.y, () => new Line(Editor.key_generator))
    }
    feed(s) {
        for (let c of s) {
            if (c === '\n') {
                this.insertNewline()
            } else {
                this.insert(c)
            }
        }
    }
    insert(char) {
        this.line.insert_before(this.x, char)
        this.move_cursor_x(1)
    }
    jump_cursor_x(i) {
        this.x = i
    }
    jump_cursor_y(i) {
        this.y = i
    }
    move_cursor_x(i) {
        this.x += i
        if (this.x < 0) {
            this.x = 0
        }
        let l = this.line.end
        if (this.x > l) {
            this.x = l
        }
    }
    move_cursor_y(i) {
        this.y += i
        if (this.y < 0) {
            this.y = 0
        }
        let l = this.lines.length - 1
        if (this.y > l) {
            this.y = l
        }
        this.move_cursor_x(0)
    }
    insertNewline() {
        this.lines.insert_before(this.y + 1, this.line.split_at(this.x))
        this.move_cursor_y(1)
        this.jump_cursor_x(0)
    }
    remove_position_range(from, until) {
        if (from.y === until.y && from.x === until.x) {
            this.backspace()
        } else if (from.y === until.y) {
            let f = this.lines.get_at(from.y)
            let o = f.slice(0, from.x)
            let g = f.slice(until.x)

            f.replace(o.concat(g))

            this.jump_cursor_y(from.y)
            this.jump_cursor_x(from.x)
        } else {
            assert(from.y < until.y)
            let tail = this.lines.get_at(until.y).slice(until.x)
            this.lines.remove_at(until.y)
            for (let i = until.y - 1; i >= from.y + 1; i--) {
                this.lines.remove_at(i)
            }
            let head = this.lines.get_at(from.y)
            head.split_at(from.x)
            head.replace(head.concat(tail))

            this.jump_cursor_y(from.y)
            this.jump_cursor_x(from.x)

        }
    }
    remove_range(from, from_offset, until, until_offset) {
        if (from === until && from_offset === until_offset) {
            this.backspace()
        }
        else if (from === until) {
            let f = this.lines.get_at(from)
            let o = f.slice(0, from_offset)
            let g = f.slice(until_offset)
            f.replace(o.concat(g))

            this.jump_cursor_y(from)
            this.jump_cursor_x(from_offset)
        } else {
            assert(from < until)
            let tail = this.lines.get_at(until).slice(until_offset)
            this.lines.remove_at(until)
            for (let i = until - 1; i >= from + 1; i--) {
                this.lines.remove_at(i)
            }
            let head = this.lines.get_at(from)
            head.split_at(from_offset)
            head.replace(head.concat(tail))

            this.jump_cursor_y(from)
            this.jump_cursor_x(from_offset)
        }
    }
    backspace() {
        if (this.x === 0 && this.y === 0) return
        if (this.x === 0) {
            // at beginning of line
            this.lines.remove_at(this.y)
            this.move_cursor_y(-1)
            this.move_cursor_x(this.line.end)
        } else {
            this.move_cursor_x(-1)
            this.line.remove_at(this.x)
        }
    }
    get line(): Line<string> {
        return this.lines.get_or_create_at(this.y, () => new Line(Editor.key_generator))
    }
    toString() {
        return Array.from(this.lines).join('\n')
    }
    head() {
        return [
            Array.from(this.lines).slice(0, this.y-1).map(x => x.toString()).join(''),
            this.line.toString().substr(0, this.x)
        ].join('')
    }
    *[Symbol.iterator](): IterableIterator<Line<string>> {
        yield* this.lines
    }
}
