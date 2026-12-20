import { Token, Tokenizer } from './tokenizer'
import { ok } from 'assert';

const { test } = require('tap')

const t = new Tokenizer()

test('', async ({ test }) => {
    let Skip = (...any:any) => {}
    let Test = (str, n?, cb?) => {
        test(str.substr(0, 20), async (test) => {
            let {equals, notEquals} = test
            let s = Array.from<Token>(t.tokenize(str))
            for(let {type, value} of s) {
                if (value==='unknown') notEquals(type, 'unknown', `tokenized (${type}) ${value}`)
            }
            
            if(n) {
                equals(s.length, n, `${n} tokens required`)
            } else {
                n = s.length
                // console.error(s, n)
                ok(n>0, `${n} tokens detected`)
            }

            if (cb) {
                cb(test, s)
            }
        })
    }
    Test(`var x = 1`, 7)
    Test(`a().foo`, 5)
    Test(`for(let i=0; i<10; i++) {
        a()
    }
    `, 42)
    Test('`foo ${foo}`', 3)
    Test('`foo bar`', 1)
    Test('`\\``', 1)
    Test('`foo ${foo} ${bar}`', 5)

    Test('// #lkadjflkahsef', 1)

    Test('`a${{a:b}}`', 7)
    Test('`a${`${hi}`}`', 5)
    Test('`a\n${hi}\n${bye}\n`', 11)

    Test('vasd03944', 1)
    Test("1/2+2/1", 7)
    Test('/2+2/',1)
    Test('/2+2/s',1)
    Test('// hey you',1)
    Test(`"\\\""`, 1)
    Test(`/\b__p\+='';/g, Z = /\b(__p\+=)''\+/g, q = /(__e\(.*?\)|\b__t\))\+'';/g, V = /&(?:amp|lt|gt|quot|#39);/g`)
    Test('`0\n1\n2\n3`1', null, (t, s) => t.equals(s[6].row, 3))
    Test(`/*
    */`, 3)
    Test(`/*
    a    
    b
    c
    */`, 9)
    Test(`#!/usr/bin/env
foo`, 3)
    Test(`// ni
bye`, 3)
    Test(`\`
    
    \``, 5)
    Test(`    _render({ tz }) {
        return html$1\`
        \${this._renderStyle()}
        <div class="clock">\${DateTime.local()
          .setZone(tz)
          .toFormat('h:mm:ss a z')}</div>
        <div class="buttons">
          <button on-click=\${() =>
            this._handleTzChange(
              'America/New_York'
            )} class="dim link">New York</button>
          <button on-click=\${() => {
            this._handleTzChange('America/Los_Angeles');
          }} class="dim link">Los Angeles</button>
          <button on-click=\${() => {
            this._handleTzChange('Europe/London');
          }} class="dim link">London</button>
        </div>
      \`
  `)
    Test(`/*
    foo
    bar
    */

    a\`
    b
    c\${
        foo
    }
    d
    d\`

    bar
    `, null, ((t,s) => t.equals(s.pop().row, 14)))
    Test(`    static isValidSpecifier(s) {
        return s && s.match(/^[a-z_+-]{1,256}\\/[a-z_+-]{1,256}(\\/[a-z_+-]{1,256})?$/i);
    }
    `)
    Test(`
    const offsetRegex = /(?:(Z)|([+-]\\d\\d)(?::?(\\d\\d))?)/,
    isoTimeBaseRegex = /(\\d\\d)(?::?(\\d\\d)(?::?(\\d\\d)(?:[.,](\\d{1,9}))?)?)?/,
    isoTimeRegex = RegExp(\`\${isoTimeBaseRegex.source}\${offsetRegex.source}?\`),
    isoTimeExtensionRegex = RegExp(\`(?:T\${isoTimeRegex.source})?\`),
    isoYmdRegex = /([+-]\\d{6}|\\d{4})(?:-?(\\d\\d)(?:-?(\\d\\d))?)?/,
    isoWeekRegex = /(\\d{4})-?W(\\d\\d)-?(\\d)/,
    isoOrdinalRegex = /(\\d{4})-?(\\d{3})/,
    extractISOWeekData = simpleParse('weekYear', 'weekNumber', 'weekDay'),
    extractISOOrdinalData = simpleParse('year', 'ordinal'),
    sqlYmdRegex = /(\\d{4})-(\\d\\d)-(\\d\\d)/, // dumbed-down version of the ISO one
    sqlTimeRegex = RegExp(
        \`\${isoTimeBaseRegex.source} ?(?:\${offsetRegex.source}|([a-zA-Z_]{1,256}/[a-zA-Z_]{1,256}))?\`
    ),
    sqlTimeExtensionRegex = RegExp(\`(?: \${sqlTimeRegex.source})?\`);
    `)
    Test(`  function combineRegexes(...regexes) {
        const full = regexes.reduce((f, r) => f + r.source, '');
        return RegExp(\`^\${full}$\`);
      }
    `)
    Test("const lastAttributeNameRegex = /[ \\x09\\x0a\\x0c\\x0d]([^\\0-\\x1F\\x7F-\\x9F \\x09\\x0a\\x0c\\x0d\"'>=/]+)[ \\x09\\x0a\\x0c\\x0d]*=[ \\x09\\x0a\\x0c\\x0d]*(?:[^ \\x09\\x0a\\x0c\\x0d\"'`<>=]*|\"[^\"]*|'[^']*)$/;")
})
