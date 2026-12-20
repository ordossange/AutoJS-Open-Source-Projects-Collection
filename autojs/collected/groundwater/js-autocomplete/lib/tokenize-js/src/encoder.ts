import { IdTracker } from "./IdTracker";
import { Maybe } from ".";

const es = require('esprima')

function abort(value, type = 'unknown'): never {
    throw new Error(`${type}: ${value}`)
}
export type Reverse = { [s: number]: string }
export type Forward = { [s: string]: number }
export class Encoder {
    public static async New(id: Maybe<IdTracker>, kw: Maybe<Forward>, ) {
        return new Encoder(await id, await kw)
    }
    private trytemplate(v) {
        if (v[0] === '`' && v.slice(v.length - 2) === '${') {
            return this.Keyword.TEMPLATE_LEFT
        }
        if (v[0] === '`' && v[v.length - 1] === '`') {
            return this.Keyword.TEMPLATE_STRING
        }
        if (v[0] === '}' && v[v.length - 1] === '`') {
            return this.Keyword.TEMPLATE_RIGHT
        }
        if (v[0] === '}' && v.slice(v.length - 2) === '${') {
            return this.Keyword.TEMPLATE_MIDDLE
        }
    }
    private Decoder: { [s: number]: string }
    private constructor(
        private ids: IdTracker,
        private Keyword: { [s: string]: number },
    ) {
        this.Decoder = {}
        for (let key of Object.keys(Keyword)) {
            this.Decoder[Keyword[key]] = key
        }
    }
    encodes(s: string): number[] {
        const t: number[] = es.tokenize(s).map(token => this.encode(token))
        return [this.Keyword.START, ...t]
    }
    decodes(n: number): string {
        return this.ids.name(this.Decoder[n])
    }
    private encode({ type, value }) {
        switch (type) {
            case 'Keyword': return this.Keyword[value] || abort(value, type)
            case 'Punctuator': return this.Keyword[value] || abort(value, type)
            case 'Null': return this.Keyword[value] || abort(value, type)
            case 'Boolean': return this.Keyword[value] || abort(value, type)
            case 'String': {
                const key = `"${value.substr(1, value.length - 2)}"`
                return this.Keyword[key] || this.Keyword['String']
            }
            case 'RegularExpression': return this.Keyword['RegExp']
            case 'Numeric': {
                return this.Keyword[String(value)] || this.Keyword['Number']
            }
            case 'Identifier': {
                if (!isNaN(Number(this.Keyword[value]))) {
                    return this.Keyword[value]
                }
                let out = this.ids.id(value)
                return out
            }
            case 'Template': return this.trytemplate(value) || abort(value, type)
            default:
                throw new Error(`Unknown type ${type} with value ${value}`)
        }
    }
}
