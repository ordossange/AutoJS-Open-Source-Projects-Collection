import * as tf from '@tensorflow/tfjs-node'
import { test } from 'tap'
import { Predictor } from './Predictor';
import { promises } from 'fs';
import { join, resolve } from 'path';
import { Encoder } from './encoder';
import { IdTracker } from "./IdTracker";
const { readFile } = promises

test('Predict', async ({ test }) => {
    const model = await tf.loadLayersModel(`file://` + resolve(join(__dirname, '../../../var/models/test/model.json') as string))
    const encodings = Object.assign(JSON.parse(await readFile(resolve(join(__dirname, '../../../var/data/test-encodings.json') as string), 'utf-8')))

    const p = new Predictor(model, await Encoder.New(IdTracker.New(), encodings))

    function Test(s, o) {
        test(s, async ({ ok, equals }) => {
            let out = await p.next(s)
            equals(out.length, 5)
            ok(out[0].value)
            ok(out[0].confidence > 0)
            equals(out[0].value, o)
        })
    }

    function Check(s) {
        test(s, async ({ ok, equals }) => {
            let out = await p.next(s)
            console.log(out)
        })
    }

    Check('var')
    Test('var express', '=')
    Test('var express = ', 'require')
    Test(`var express = require('express')
          const app = `, 'express')
    Test(`for (var `, 'i')
    Check('async')
    Check('export')
    Check('import')
    Check('global')
    Check('window')
    Check('throw')
})
