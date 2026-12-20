import * as tf from '@tensorflow/tfjs-node'
import { Encoder } from './encoder';
export type Prediction = {
    value: string;
    confidence: number;
}
export class Predictor {
    shape = [1, 128];
    take = 5;
    constructor(public model: tf.LayersModel, public encoder: Encoder) { }
    next(s: string, k: number = 1): Prediction[] {
        const n = this.encoder.encodes(s.substr(Math.max(s.length - 128, 0), 128));
        const zeros: any = tf.zeros([128 - n.length]);
        const tensor: tf.Tensor = tf.concat([
            zeros,
            tf.tensor(n)
        ]).reshape(this.shape);
        const vector = <tf.Tensor<tf.Rank>>this.model.predict(tensor);
        const { indices, values } = tf.topk(vector.flatten(), k);
        const v = values.arraySync();
        const i = indices.arraySync();
        const out: Prediction[] = [];
        for (let j = 0; j < v.length; j++) {
            out.push({
                value: this.encoder.decodes(i[j]),
                confidence: v[j],
            });
        }
        return out;
    }
    until(
        s: string,
        stopAfter: string[] = [';', '{'],
        stopBefore: string[] = ['String', 'Number',],
        limit = 20): string {
        var out: string[] = []
        var next

        for (let i = 0; i < limit; i++) {
            next = this.next(s)[0].value

            if (stopBefore.indexOf(next) >= 0) break

            out.push(next)
            s = s + ' ' + next

            if (stopAfter.indexOf(next) >= 0) break
        }

        return out.join(' ')
    }
}
