#!/usr/bin/env node

import {Tokenizer} from './src/tokenizer'

let t  = new Tokenizer()
t.throws = true
let d = ''
process.stdin.on('data', (data) => {
    d += data.toString('utf-8')
})
process.stdin.on('end', () => {
    let last
    try {
        for(let line of t.tokenize(d)){
            // last = line
            console.log(last = line)
        }
    } catch(e) {
        console.error(last, d.split('\n').length, d.split('\n')[last.row].length)
        console.error(d.split('\n')[last.row].substr(0, last.col + 10))
        console.error(e)
    }
})
