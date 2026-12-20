let query = 
`WITH ins AS (
    SELECT value, count(*) FROM point JOIN token ON point.token = token.id GROUP BY (value) ORDER BY count DESC LIMIT $1
)
SELECT value, ROW_NUMBER() OVER(ORDER BY count DESC) FROM ins;
`

import * as yargs from 'yargs'
import {Client} from 'pg'

let BLANK = 0
let START = 1
let END = 2
let UNKNOWN = 3

async function main({
    limit
}) {
    let client = new Client()
    await client.connect()

    let {rows} = await client.query(query, [limit])

    // rows = rows.map(({value, row_number: id}) => ({value, id: id + 4}))
    let out = {
        [BLANK]: '/* blank */', 
        [START]: '/* start */',
        [END]: '/* end */',
        [UNKNOWN]: '/* unknown */',
    }

    for(let {value, row_number} of rows) {
        out[+row_number + 4] = value
    }
    
    process.stdout.write(JSON.stringify(out, null, 2))

    return client.end()
}


main(yargs
    .option('limit', {default: 65530})
    .argv)
