// import {Readable, Writable} from 'stream'

declare module 'crdt' {
    export interface Sequence<T> {
        push(any: T): void
        [Symbol.asyncIterator](): AsyncIterableIterator<T>
    }
}