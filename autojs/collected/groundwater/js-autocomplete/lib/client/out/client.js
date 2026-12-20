#!/usr/bin/env node
"use strict";
const readline = require('readline');
const http = require('http');
const { FRESH_HOST = 'localhost', FRESH_PORT = 3000, } = process.env;
class Server {
    async predict(words) {
        var done;
        http.request({
            hostname: FRESH_HOST,
            port: +FRESH_PORT,
            path: "/api/v1/endofline",
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            }
        }, async (res) => {
            let data = '';
            for await (let next of res) {
                data += next.toString('utf-8');
            }
            try {
                done(JSON.parse(data));
            }
            catch (e) {
                console.error(data);
                console.error(e);
                done(null);
            }
        }).end(JSON.stringify({
            words
        }));
        return new Promise($ => done = $);
    }
}
let s = new Server();
let b = '';
const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout,
    async completer(linePartial, callback) {
        let next = await s.predict(b + linePartial);
        return callback(null, [[linePartial + ' ' + next.trim()], linePartial]);
    }
});
rl.on('line', line => {
    // console.log(line)
    b += line + '\n';
    process.stdout.write('> ');
});
process.stdout.write('> ');
