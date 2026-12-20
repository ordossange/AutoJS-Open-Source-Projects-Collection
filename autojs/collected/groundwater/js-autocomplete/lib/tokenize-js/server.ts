#!/usr/bin/env node

import assert from 'assert'
import express from 'express'
import body_parser from 'body-parser'
import * as tf from '@tensorflow/tfjs-node'

import { Tokenizer, Token } from './src/tokenizer'

import { Encoder } from './src/encoder'
import { IdTracker } from "./src/IdTracker";
import { promises } from 'fs'
import { resolve } from 'path'
import { Predictor } from './src/Predictor';
const { readFile } = promises

var predictor: Predictor

const {
  PORT = 3000,
  HOST = 'localhost',
} = process.env

async function main({ model: model_path, encoding: encoding_files }) {
  const model = await tf.loadLayersModel(`file://` + resolve(model_path as string))
  var encodings = new Map()
  for (let file of encoding_files) {
    console.log(`Loading Encoding: ${file}`)
    // encodings = Object.assign(JSON.parse(await readFile(file, 'utf-8')))
    for (let [key, val] of Object.entries(JSON.parse(await readFile(file, 'utf-8')))) {
      encodings.set(+key, val)
    }
  }

  var rev = new Map()
  for (let [key, value] of encodings.entries()) {
    rev.set(value, +key)
  }

  let UNKNOWN = rev.get('/* unknown */')
  console.log(`Registered ${Object.keys(encodings).length} encodings`)
  // const predictor = new Predictor(model, await Encoder.New(IdTracker.New(), encodings))
  let t = Tokenizer.New()

  const SLICES_SIZE = 128
  let zeros = Array.from(function* () { for (let i = 0; i < SLICES_SIZE; i++) yield 0 }())
  zeros[SLICES_SIZE - 1] = rev.get('/* start */')

  const apiv1 = express()
  apiv1.use(body_parser.json())
  apiv1.post('/endofline', (req, res) => {
    let { words } = req.body
    try {
      let tokens = Array.from(t.tokenize(words)).map(t => rev.get(t.value) || UNKNOWN)
      let n = tokens.length
      tokens = [...zeros.slice(n), ...tokens]

      let out: number[] = []
      let enc = [tokens]
      var per = 1.0
      for (let i = 0; i < 10; i++) {
        let x = (<tf.Tensor>model.predict(tf.tensor(enc))).arraySync()
        let pre = <number[]>tf.argMax(x, 1).arraySync()
        if (pre[0] === UNKNOWN) {
          break
        }
        per = per * x[0][pre[0]]
        out.push(pre[0])
        enc = [[...enc[0].slice(1), pre[0]]]
      }
      let bak = out.map(d => encodings.get(d) || '/* unknown */')
      console.log(`${words} => ${Math.floor(per * 100)}% ${bak.join('')}`)
      res.json(bak.join(''))
    } catch (e) {
      console.log(e)
      res.json(null)
    }
  })

  apiv1.post('/predict', (req, res) => {
    let { words } = req.body
    try {
      let tokens = Array.from(t.tokenize(words)).map(t => rev.get(t.value) || UNKNOWN)
      let n = tokens.length
      tokens = [...zeros.slice(n), ...tokens]

      let out: { token: number, confidence: number }[] = []
      let enc = [tokens]
      var per = 1.0
      while (per > .1) {
        let x = (<tf.Tensor>model.predict(tf.tensor(enc))).arraySync()
        let pre = <number[]>tf.argMax(x, 1).arraySync()
        if (pre[0] === UNKNOWN) {
          break
        }
        let token = encodings.get(pre[0])
        if (token === '/* unknown */') break

        per = per * x[0][pre[0]]

        out.push({
          confidence: per,
          token,
        })
        enc = [[...enc[0].slice(1), pre[0]]]
      }
      console.log(out)
      res.json(out)
    } catch (e) {
      console.log(e)
      res.json(null)
    }
  })

  const apiv2 = express()
  apiv2.post('/endofline', (req, res) => {
    let { words } = req.body
    Array.from(t.tokenize(words))
  })

  const app = express()
  app.use(express.static(__dirname + '/../static', { etag: false, index: 'index.html' }))
  app.use('/browser.js', express.static(__dirname + '/../out/browser.js', { etag: false }))
  app.use('/api/v1', apiv1)

  return app.listen(+PORT, HOST, () => {
    console.log(`Server listening on http://${HOST}:${PORT}`)
  })
}

main(require('yargs')
  .option('model', { alias: 'm' })
  .option('encoding', { alias: 'e' })
  .array('encoding')
  .demandOption(['model'], 'Missing model as hdf5 file')
  .demandOption(['encoding'], 'Missing encoding as json file')
  .help()
  .argv)
