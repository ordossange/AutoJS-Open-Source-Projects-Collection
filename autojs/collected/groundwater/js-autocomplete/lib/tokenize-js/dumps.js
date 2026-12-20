const { Client } = require('pg')
const client = new Client()

// const TYPE = process.argv[2]
// const LIMIT = parseInt(process.argv[3])

async function main(params) {
    await client.connect()
    for (let i = 0; i < 643378; i += 1000) {
        console.error(`Select ${i} to ${i + 1000}`)
        const resp = await client.query(`select body from file where length < 5000 LIMIT 1000 OFFSET ${i};`)
        const outz = resp.rows.map(row => row.body)
        for (let out of outz) {
            if (Math.random() > .99) {
                process.stderr.write('.')
            }
            process.stdout.write(JSON.stringify(out) + '\n')
        }
    }
    await client.end()
}

main()
