#!/usr/bin/env node

import assert from 'assert'
import express from 'express'
import body_parser from 'body-parser'
import * as tf from '@tensorflow/tfjs-node'

import { Tokenizer, Token } from '../tokenize-js/src/tokenizer'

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
  zeros[SLICES_SIZE - 1] = rev['/* start */']

  const apiv1 = express()
  apiv1.use(body_parser.json())
  apiv1.post('/endofline', (req, res) => {
    console.log(req.body.words)
    try {
      let { words } = req.body
      let tokens = Array.from(t.tokenize(words)).map(t => rev.get(t.value) || UNKNOWN)
      let n = tokens.length
      tokens = [...zeros.slice(n), ...tokens]
      let out: number[] = []
      let enc = [tokens]
      for (let i = 0; i < 10; i++) {
        let pre = tf.argMax(<tf.Tensor>model.predict(tf.tensor(enc)), 1)
        let str = <number[]>pre.arraySync()
        if (str[0] === UNKNOWN) {
          break
        }
        out.push(str[0])
        enc = [[...enc[0].slice(1), str[0]]]
      }
      let bak = out.map(d => encodings[String(d)] || '/* unknown */')
      res.json(bak)
    } catch (e) {
      res.json(null)
    }
  })

  const apiv2 = express()
  apiv2.post('/endofline', (req, res) => {
    let { words } = req.body
    Array.from(t.tokenize(words))
  })

  const app = express()
  app.use(express.static(__dirname + '/../../static', { etag: false, index: 'index.html' }))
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
