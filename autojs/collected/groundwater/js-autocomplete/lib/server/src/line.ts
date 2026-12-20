
export class Line<T> {
    constructor(public key_generator: () => string, public buff: T[] = []) {
        this.key_cache = key_generator()
    }
    
    key_dirty: boolean = false
    key_cache: string
    
    private mark_dirty() {
        this.key_dirty = true
    }

    get key(): string {
        if (this.key_dirty) {
            this.key_dirty = false
            return this.key_cache = this.key_generator()
        } else {
            return this.key_cache
        }
    }
    insert_before(x: number, c: T) {
        this.mark_dirty()
        this.buff = [
            ...this.buff.slice(0, x),
            c,
            ...this.buff.slice(x)
        ]
    }
    append(c: T): void {
        this.mark_dirty()
        this.buff.push(c)
    }
    split_at(x: number): Line<T> {
        this.mark_dirty()
        let o = this.buff.slice(x)
        this.buff = this.buff.slice(0, x)
        return new Line(this.key_generator, o)
    }
    slice(a: number, b?: number): Line<T> {
        let o = this.buff.slice(a, b)
        return new Line(this.key_generator, o)
    }
    remove_at(x: number): void {
        this.mark_dirty()
        this.buff = [
            ...this.buff.slice(0, x),
            ...this.buff.slice(x + 1)
        ]
    }
    get_at(x): T {
        if (x > this.buff.length - 1) debugger
        return this.buff[x]
    }
    get_or_create_at(x, c): T {
        while (this.length <= x) {
            this.mark_dirty()
            this.buff.push(c())
        }
        return this.buff[x]
    }
    concat(line): Line<T> {
        this.mark_dirty()
        let buff = [
            ...this.buff,
            ...line.buff,
        ]
        return new Line(this.key_generator, buff)
    }
    replace(line): Line<T> {
        this.mark_dirty()
        this.buff = line.buff
        return this
    }
    get length(): number {
        return this.buff.length
    }
    get next(): number {
        return this.buff.length
    }
    get last(): number {
        return this.buff.length - 1
    }
    get end(): number {
        return this.next
    }

    get first(): number {
        return 0
    }
    toString(): string {
        return this.buff.join("")
    }
    *[Symbol.iterator](): IterableIterator<T> {
        for (let b of this.buff) {
            yield b
        }
    }
}

// if (!module.parent) {
//     test()
// }

// function test() {
//     let l = new Line()
//     for(let c of "hello world") {
//         l.insert_before(l.next, c)
//     }
//     l.remove_at(l.last)
//     l.remove_at(l.first)
//     l.insert_before(l.next, 'x')

//     let o = l.split_at(5)

//     console.log(o.get_or_create_at(0, () => 'X'))
//     console.log(o.get_or_create_at(10, () => 'X'))
//     console.log(String(l))
//     console.log(String(o))
// }

// exports.Line = Line
