export const tokens = {
    _whitespace: /^\s+/,
    Pipe: /^\|/,
    Identifier: /^[a-zA-Z_$][a-zA-Z_$0-9]*/,
}
export namespace tokens {
    export interface Identifier {
        type: 'Identifier'
        value: string
    }
    export interface Pipe {
        type: 'Pipe',
        value: '|'
    }
    export type Token = Identifier | Pipe
}
export type Token = tokens.Token
export namespace programs {
    export class Command {
        type: 'Command' = 'Command'
        public constructor(
            public name: string,
            public args: string[] = []
        ){}
    }
    export class Pipe {
        type: 'Pipe' = 'Pipe'
        public constructor(
            public output: Command,
            public input: Command
        ){}
    }
    export class Start {
        type: 'Start' = 'Start'
    }
    export class ___ {
        type: '___' = '___'
        public constructor(
        ){}
    }
    export type Program = Command | Pipe | Start
}
export type Program = programs.Program

export class Compiler {
    public static New() {
        return new Compiler()
    }
    *tokenize(next: string): IterableIterator<Token> {
        w: while(next.length>0) {
            for(let [type, r] of Object.entries(tokens)) {
                let m = next.match(r)
                if (m) {
                    let value = m[0]
                    if (type[0] === '_') {
                        next = next.substr(value.length)
                        continue w
                    }
                    yield <Token> {type, value}
                    next = next.substr(value.length)
                    continue w
                }
            }
            throw new Error(`Cannot parse: ${next}`)
        }
    }
    parse(tokens: Iterable<Token>): Program {
        let stack: any = {
            list: [],
            get last() {
                return this.list[this.list.length -1] || {}
            },
            get empty() {
                return this.list.length === 0
            },
            push(x) {
                this.list.push(x)
            },
            pop() {
                return this.list.pop()
            }
        }

        for(let t of tokens) {
            let {value, type} = t
            switch(type) {
                case 'Identifier': {
                    if (stack.last.type === 'Command') {
                        stack.last.args.push(value)
                    } else {
                        stack.push(new programs.Command(value))
                    }
                    break
                }
                case 'Pipe': {
                    if (stack.last.type === 'Command') {
                        stack.push()
                        stack.last
                    }
                }
                default: {
                    throw new Error(`Unknown Token ${type} with value ${value}`)
                }
            }
            console.log(stack.list)
        }

        return stack.pop()
    }
}

let {test} = require('tap')

test('tokenize', async({ok, equals, deepEqual}) => {
    function Test(s, tk) {
        let c = Compiler.New()
        let t = Array.from(c.tokenize(s))
        deepEqual(t, tk)
    }
    Test('foo | bar', [{type:'Identifier', value: 'foo'}, {type: 'Pipe', value: '|'}, {type: 'Identifier', value: 'bar'}])
    Test('foo bar', [{type:'Identifier', value: 'foo'}, {type: 'Identifier', value: 'bar'}])
})

test('parse', async({ok, equals, deepEqual}) => {
    function Test(s, tk) {
        let c = Compiler.New()
        let t = c.parse(s)
        deepEqual(t, tk)
    }
    Test([{type:'Identifier', value: 'foo'}], new programs.Command('foo'))
})

test('compile', async({ok, equals, deepEqual}) => {
    function Test(s, tk) {
        let c = Compiler.New()
        let t = c.parse(c.tokenize(s))
        deepEqual(t, tk)
    }
    Test('foo', new programs.Command('foo'))
    Test('foo bar', new programs.Command('foo', ['bar']))
    Test('foo | bar', new programs.Pipe(new programs.Command('foo'), new programs.Command('bar')))
})
