import * as monaco from 'monaco-editor';
let c = document.getElementById('container')
monaco.editor.create(c, {
    value: [
        'function x() {',
        '\tconsole.log("Hello world!");',
        '}'
    ].join('\n'),
    language: 'javascript'
})
