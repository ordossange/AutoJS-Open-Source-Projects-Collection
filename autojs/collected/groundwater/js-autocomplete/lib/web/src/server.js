let express = require('express')

let app = express()

app.use(express.static('./static'))
app.use(express.static('./out'))
app.listen(3000, () => console.log(`Server listening http://localhost:3000`))
