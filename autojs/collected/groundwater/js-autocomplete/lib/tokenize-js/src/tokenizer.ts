import assert from "assert"
import identifier from './tokenizer/identifier'
export type Token = {type: string, value: string, row: number, col: number, trimmed?:boolean}
export class Tokenizer {
    public static New() {
        return new Tokenizer()
    }
    list: {[s: string]: RegExp}
    throws: boolean = false
    constructor() {
        this.list = {
            shebang: /^\#\!.*/,
            comment: /^\/\/.*/,
            comment_multiline: /^\/\*.*?\*\//s,
            template_start: /^`(?:[^`\\]|\\.)*?\${/s,
            dquote: /^"(?:[^"\\]|\\.)*?"/,
            squote: /^'(?:[^'\\]|\\.)*?'/,
            tquote: /^`(?:[^`\\]|\\.)*?`/,
            number_hex: /^0x[0-9a-f]+/,
            number: /^[-]?[0-9]+[.]?[0-9]*([eE][-+]?[0-9]+)?/,
            neeq: /^\!\=\=/,
            neq: /^\!\=/,
            geq: /^\>\=/,
            leq: /^\<\=/,
            pluseq: /^\+\=/,
            minuseq: /\^\-\=/,
            arrow: /^\=\>/,
            tilde: /^\~/,
            question: /^\?/,
            precent: /^\%/,
            colon: /^\:/,
            and: /^\&\&/,
            not: /^\!/,
            ge: /^\>\=/,
            gee: /^\>\=\=/,
            or: /^\|\|/,
            bit_or: /^\|/,
            bit_and: /^\&/,
            minusminus: /^\-\-/,
            plusplus: /^\+\+/,
            le: /^\<\=/,
            lee: /^\<\=\=/,
            eeeq: /^\=\=\=/,
            eeq: /^\=\=/,
            eq: /^\=/,
            oparen: /^\(/,
            cparen: /^\)/,
            obraece: /^\[/,
            cbrace: /^\]/,
            ocurly: /^\{/,
            ccurly: /^\}/,
            gt: /^\>/,
            lt: /^\</,
            hat: /^\^/,
            backslash: /^\\/,
            minus: /^\-/,
            plus: /^\+/,
            star: /^\*/,
            slash: /^\//,
            semicolon: /^\;/,
            dot: /^\./,
            commad: /^\,/,
            newline: /^\n/,
            space: /^[\t\s\u00A0]+/,
            abstract: /^abstract(?![a-zA-Z0-9$_])/,
            arguments: /^arguments(?![a-zA-Z0-9$_])/,
            async: /^async(?![a-zA-Z0-9$_])/,
            await: /^await(?![a-zA-Z0-9$_])/,
            boolean: /^boolean(?![a-zA-Z0-9$_])/,
            break: /^break(?![a-zA-Z0-9$_])/,
            byte: /^byte(?![a-zA-Z0-9$_])/,
            case: /^case(?![a-zA-Z0-9$_])/,
            catch: /^catch(?![a-zA-Z0-9$_])/,
            char: /^char(?![a-zA-Z0-9$_])/,
            class: /^class(?![a-zA-Z0-9$_])/,
            const: /^const(?![a-zA-Z0-9$_])/,
            continue: /^continue(?![a-zA-Z0-9$_])/,
            debugger: /^debugger(?![a-zA-Z0-9$_])/,
            default: /^default(?![a-zA-Z0-9$_])/,
            delete: /^delete(?![a-zA-Z0-9$_])/,
            do: /^do(?![a-zA-Z0-9$_])/,
            double: /^double(?![a-zA-Z0-9$_])/,
            else: /^else(?![a-zA-Z0-9$_])/,
            enum: /^enum(?![a-zA-Z0-9$_])/,
            eval: /^eval(?![a-zA-Z0-9$_])/,
            export: /^export(?![a-zA-Z0-9$_])/,
            extends: /^extends(?![a-zA-Z0-9$_])/,
            false: /^false(?![a-zA-Z0-9$_])/,
            final: /^final(?![a-zA-Z0-9$_])/,
            finally: /^finally(?![a-zA-Z0-9$_])/,
            float: /^float(?![a-zA-Z0-9$_])/,
            for: /^for(?![a-zA-Z0-9$_])/,
            function: /^function(?![a-zA-Z0-9$_])/,
            goto: /^goto(?![a-zA-Z0-9$_])/,
            if: /^if(?![a-zA-Z0-9$_])/,
            implements: /^implements(?![a-zA-Z0-9$_])/,
            import: /^import(?![a-zA-Z0-9$_])/,
            in: /^in(?![a-zA-Z0-9$_])/,
            instanceof: /^instanceof(?![a-zA-Z0-9$_])/,
            int: /^int(?![a-zA-Z0-9$_])/,
            interface: /^interface(?![a-zA-Z0-9$_])/,
            let: /^let(?![a-zA-Z0-9$_])/,
            long: /^long(?![a-zA-Z0-9$_])/,
            native: /^native(?![a-zA-Z0-9$_])/,
            new: /^new(?![a-zA-Z0-9$_])/,
            null: /^null(?![a-zA-Z0-9$_])/,
            package: /^package(?![a-zA-Z0-9$_])/,
            private: /^private(?![a-zA-Z0-9$_])/,
            protected: /^protected(?![a-zA-Z0-9$_])/,
            public: /^public(?![a-zA-Z0-9$_])/,
            return: /^return(?![a-zA-Z0-9$_])/,
            short: /^short(?![a-zA-Z0-9$_])/,
            static: /^static(?![a-zA-Z0-9$_])/,
            super: /^super(?![a-zA-Z0-9$_])/,
            switch: /^switch(?![a-zA-Z0-9$_])/,
            synchronized: /^synchronized(?![a-zA-Z0-9$_])/,
            this: /^this(?![a-zA-Z0-9$_])/,
            throw: /^throw(?![a-zA-Z0-9$_])/,
            throws: /^throws(?![a-zA-Z0-9$_])/,
            transient: /^transient(?![a-zA-Z0-9$_])/,
            true: /^true(?![a-zA-Z0-9$_])/,
            try: /^try(?![a-zA-Z0-9$_])/,
            typeof: /^typeof(?![a-zA-Z0-9$_])/,
            var: /^var(?![a-zA-Z0-9$_])/,
            void: /^void(?![a-zA-Z0-9$_])/,
            volatile: /^volatile(?![a-zA-Z0-9$_])/,
            while: /^while(?![a-zA-Z0-9$_])/,
            with: /^with(?![a-zA-Z0-9$_])/,
            yield: /^yield(?![a-zA-Z0-9$_])/,
            identifier,
        }
    }
    tokenize_iter(iter): IterableIterator<Token> {
        return this.tokenize(Array.from(iter).join(''))
    }
    *tokenize(next: string): IterableIterator<Token> {
        let last_type: string = 'START'
        let last_types_for_regex = [
            'colon',
            'comma',
            'obrace',
            'oparen',
            'obraece',
            'eq',
            'START'
        ]
        let list = {
            template_middle: /^\}(?:[^`\\]|\\.)*?\$\{/s,
            template_end: /^\}(?:[^`\\]|\\.)*?\`/s,
        }
        // let regex = /\/(?:[^\/\\]|\\.)*?\/[a-z]*/
        // https://stackoverflow.com/a/17843773
        let regex = /\/((?![*+?])(?:[^\r\n\[/\\]|\\.|\[(?:[^\r\n\]\\]|\\.)*\])+)\/(\w*)/
        let row = 0
        let col = 0
        let curly_parity = [0]
        let within_template = 0

        function* split(input, type, row, col): IterableIterator<Token> {
            let lines = input.split('\n')
            for(let i=0; i<lines.length; i++) {
                let value = lines[i]
                yield {
                    value,
                    type,
                    row,
                    col,
                }
                col += value.length
                if (i < lines.length-1) {
                    yield {
                        type: 'newline',
                        value: '\n',
                        row,
                        col
                    }
                    row++
                    col = 0
                }
            }
            return {row, col}
        }

        o: while (next.length > 0) {
            f: for (let [key, n] of Object.entries(this.list)) {
                let m = next.match(n)
                if (m && m.index === 0) {
                    let value = m[0]
                    let type = key
                    s: switch(type) {
                        case 'newline': {
                            row++
                            col = 0
                            break
                        }
                        case 'ocurly': {
                            // ocurly with curly parity: ${curly_parity} -> ${curly_parity+1}
                            if (within_template>0) curly_parity[0]++
                            break
                        } 
                        case 'ccurly': {
                            // checking if curl is for template or not
                            if (!within_template) {
                                break
                            }
                            
                            if (curly_parity[0] === 0) {
                                // checking if template middle or end
                                let is_middle = next.match(list.template_middle)
                                if (is_middle) {
                                    assert(curly_parity[0] === 0)
                                    value = is_middle[0]
                                    ;({row, col} = yield * split(value, 'template_middle', row, col))
                                    next = next.slice(value.length)
                                    continue o
                                }
                                let is_end = next.match(list.template_end)
                                if (is_end) {
                                    assert(curly_parity[0] === 0)
                                    value = is_end[0]

                                    curly_parity.shift()
                                    ;({row, col} = yield * split(value, 'template_end', row, col))
                                    next = next.slice(value.length)
                                    within_template--
                                    continue o
                                }
                                yield {type: 'unknown', value: next, row, col}
                                return
                            } else {
                                assert(curly_parity[0] > 0, `curly pairty fail at row(${row}) x col(${col})`)
                                curly_parity[0]--
                                // just a normal }
                                break
                            }
                        }
                        case 'tquote': {
                            ;({row, col} = yield * split(m[0], 'template', row, col))
                            next = next.slice(m[0].length)
                            continue o
                        }
                        case 'template_start': {
                            // we only care about parity after a template starts
                            within_template++
                            curly_parity.unshift(0)

                            ;({row, col} = yield * split(m[0], 'template', row, col))
                            next = next.slice(m[0].length)
                            continue o
                        }
                        case 'slash': {
                            // if last type couldn't be a divide
                            if (last_types_for_regex.indexOf(last_type) > -1) {
                                let is_regex = next.match(regex)
                                if (is_regex) {
                                    type = 'regex',
                                    value = is_regex[0]
                                    break
                                }
                                yield {type: 'unknown', value: next, row, col}
                                return
                            }
                        }
                        case 'comment_multiline': {
                            ;({row, col} = yield * split(m[0], 'comment', row, col))
                            next = next.slice(m[0].length)
                            continue o
                        }
                    }
                    if (type !== 'space' && type !== 'newline') {
                        last_type = (type)
                    }
                    yield { type, value, row, col }
                    col += value.length
                    next = next.slice(value.length)
                    continue o
                }
            }
            if (this.throws) {
                throw new Error(`Cannot parse "${next.substr(0, 20)}"`)
            }
            yield { type: 'unknown', value: next, row, col }
            return
        }
    }
    static *batch_newlines(iter): IterableIterator<Token[]> {
        let out: Token[] = []
        for(let i of iter) {
            if (i.type === 'newline') {
                yield out
                out = []
            } else {
                out.push(i)
            }
        }
        yield out
    }
}
