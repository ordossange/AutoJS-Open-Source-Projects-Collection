#!/usr/bin/env node
const { Client } = require('pg')
const client = new Client()

// const TYPE = process.argv[2]
const LIMIT = parseInt(process.argv[2])

async function main(params) {
    await client.connect()
    const resp = await client.query(`SELECT name, sum(count) FROM token GROUP BY name ORDER BY sum DESC LIMIT ${LIMIT};`)
    const names = resp.rows.map(row => row.name)
    await client.end()
}

main()
