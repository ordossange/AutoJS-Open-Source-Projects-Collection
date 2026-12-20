/* eslint-disable */
const path = require('path')
const os = require('os')
const fs = require('fs')
const server = require('./expressApp.js')
const platform = os.platform()
const formidable = require('formidable')
const _storeDir =
  platform == 'android'
    ? path.join('/storage/emulated/0/qx/', 'notes')
    : path.join(__dirname, 'notes')
const config = {
  store: _storeDir,
  uploadDir: path.join(_storeDir, 'uploads'),
  uploadProductDir: path.join(_storeDir, 'uploads', "product"),
  getProductImg(id) {
    return config.uploadProductDir + "/" + id
  },
  productJsonFile: path.join(_storeDir, 'product.json'),
}
if (!fs.existsSync(config.store)) {
  fs.mkdirSync(config.store, { recursive: true })
}
if (!fs.existsSync(config.uploadDir)) {
  fs.mkdirSync(config.uploadDir, { recursive: true })
}
if (!fs.existsSync(config.uploadProductDir)) {
  fs.mkdirSync(config.uploadProductDir, { recursive: true })
}
if (!fs.existsSync(config.productJsonFile)) {
  fs.writeFileSync(config.productJsonFile, '{}', 'utf-8')
}
function setRouter() {
  server.app.get('/test', (req, res) => {
    // return res.end() //这个写死的
    res.json({
      status: 'ok',
      data: 'test'
    })
  })
  server.app.get('/file', (req, res) => {
    const name = req.query.name
  })
  server.app.all('/todolist', (req, res) => {
    const file = path.join(config.store, 'todolist.json')
    if (req.method == 'GET') {
      if (fs.existsSync(file)) {
        const todoList = fs.readFileSync(file).toString()
        res.json({
          status: 'ok',
          data: JSON.parse(todoList)
        })
      } else {
        res.json({
          status: 'error'
        })
      }
    } else {
      fs.writeFileSync(file, JSON.stringify(req.body, null, 2), 'utf-8') //写入文件
      res.json({
        status: 'ok'
      })
    }
  })
  server.app.all('/notebook', (req, res) => {
    if (req.method == 'GET') {
      const files = fs.readdirSync(config.store).filter((f) => f.endsWith('.md'))
      const name = req.query.name
      if (name) {
        const file = path.join(config.store, name + '.md')
        if (fs.existsSync(file)) {
          const content = fs.readFileSync(file, 'utf8')
          res.json({
            status: 'ok',
            data: content
          })
        } else {
          res.json({
            status: 'error',
            message: '文件不存在'
          })
        }
      } else {
        const notes = files
          .map((file) => {
            return file.replace('.md', '')
          })
          .sort((a, b) => {
            return a.localeCompare(b)
          })
        res.json({
          status: 'ok',
          data: notes
        })
      }
    } else if (req.method == 'POST') {
      const { name, content } = req.body
      const file = path.join(config.store, name + '.md')
      if (!fs.existsSync(path.dirname(file))) {
        fs.mkdirSync(path.dirname(file), { recursive: true })
      }
      fs.writeFileSync(file, content, 'utf-8') //写入文件
      res.json({
        status: 'ok'
      })
    } else if (req.method == 'PUT') {
      const { newName, oldName } = req.body
      const oldFile = path.join(config.store, oldName + '.md')
      const newFile = path.join(config.store, newName + '.md')
      fs.renameSync(oldFile, newFile)
      res.json({
        status: 'ok'
      })
    } else if (req.method == 'DELETE') {
      const { name } = req.body
      const file = path.join(config.store, name + '.md')
      fs.unlinkSync(file)
      res.json({
        status: 'ok'
      })
    } else {
      res.json({
        status: 'error'
      })
    }
  })
  function setContentType(res, name) {
    if (name.toLowerCase().endsWith('.png')) {
      res.header('Content-Type', 'image/png')
    } else if (name.toLowerCase().endsWith('.jpg')) {
      res.header('Content-Type', 'image/jpg')
    } else if (name.toLowerCase().endsWith('.jpeg')) {
      res.header('Content-Type', 'image/jpeg')
    } else if (name.toLowerCase().endsWith('.gif')) {
      res.header('Content-Type', 'image/gif')
    } else if (name.toLowerCase().endsWith('.svg')) {
      res.header('Content-Type', 'image/svg+xml')
    } else if (name.toLowerCase().endsWith('.webp')) {
      res.header('Content-Type', 'image/webp')
    } else if (name.toLowerCase().endsWith('.bmp')) {
      res.header('Content-Type', 'image/bmp')
    } else if (name.toLowerCase().endsWith('.ico')) {
      res.header('Content-Type', 'image/x-icon')
    } else if (name.toLowerCase().endsWith('.tif') || name.toLowerCase().endsWith('.tiff')) {
      res.header('Content-Type', 'image/tiff')
    } else if (name.toLowerCase().endsWith('.psd')) {
      res.header('Content-Type', 'image/vnd.adobe.photoshop')
    } else if (name.toLowerCase().endsWith('.heic')) {
      res.header('Content-Type', 'image/heic')
    } else if (name.toLowerCase().endsWith('.heif')) {
      res.header('Content-Type', 'image/heif')
    } else if (name.toLowerCase().endsWith('.avif')) {
      res.header('Content-Type', 'image/avif')
    } else if (name.toLowerCase().endsWith('.mp3')) {
      res.header('Content-Type', 'audio/mpeg')
    } else if (name.toLowerCase().endsWith('.wav')) {
      res.header('Content-Type', 'audio/wav')
    } else if (name.toLowerCase().endsWith('.ogg')) {
      res.header('Content-Type', 'audio/ogg')
    } else if (name.toLowerCase().endsWith('.flac')) {
      res.header('Content-Type', 'audio/flac')
    } else if (name.toLowerCase().endsWith('.aac')) {
      res.header('Content-Type', 'audio/aac')
    } else if (name.toLowerCase().endsWith('.mp4')) {
      res.header('Content-Type', 'video/mp4')
    }
  }
  function handleForm(req, res, callback = () => { }, uploadDir) {
    const form = new formidable.IncomingForm({
      uploadDir, // 临时存储目录
      keepExtensions: true, // 保留文件扩展名
      maxFileSize: 10 * 1024 * 1024, // 10MB
      filter: (part) => part.mimetype?.startsWith('image/') // 只允许图片（可选）
    })

    form.parse(req, callback)
  }
  server.app.all('/notebook/upload', (req, res) => {
    if (req.method == 'POST') {
      handleForm(req, res, (err, fields, files) => {
        if (err) {
          console.error('上传错误:', err)
          return res.status(400).json({ error: '文件上传失败' })
        }

        // formidable 默认会把 file[] 解析为数组
        const uploadedFiles = files['file[]'] // 注意 key 是 'file[]'

        // 如果只传一个文件，可能是对象或数组，根据 formidable 版本而定
        let file
        if (Array.isArray(uploadedFiles)) {
          file = uploadedFiles[0]
        } else {
          file = uploadedFiles
        }

        if (!file) {
          return res.status(400).json({ code: 1, msg: '未找到文件' })
        }

        // 生成访问 URL（假设前端能通过 /uploads 访问）
        const filename = path.basename(file.filepath)
        const url = `/notebook/upload?name=${encodeURIComponent(filename)}`

        // 返回 Vditor 要求的格式（code=0 表示成功）
        res.json({
          code: 0,
          msg: 'success',
          data: { url }
        })
      }, config.uploadDir)
    } else if (req.method == 'GET') {
      const name = req.query.name
      const file = path.join(config.uploadDir, name)

      if (fs.existsSync(file)) {
        setContentType(res, name)
        res.header('Access-Control-Allow-Origin', '*')
        // ContentLength
        res.header('Content-Length', fs.statSync(file).size)
        res.sendFile(file)
      } else {
        res.status(404).send('File not found')
      }
    } else {
      res.status(405).send('Method Not Allowed')
    }
  })
  server.app.all("/product", (req, res) => {
    const productJson = JSON.parse(fs.readFileSync(config.productJsonFile))
    if (req.method == 'POST') {
      handleForm(req, res, (err, fields, files) => {
        if (err) {
          console.error('上传错误:', err)
          return res.status(400).json({ error: '文件上传失败' })
        }
        // formidable 默认会把 file[] 解析为数组
        const uploadedFiles = files['file'] // 注意 key 是 'file[]'
        // 如果只传一个文件，可能是对象或数组，根据 formidable 版本而定
        let file
        if (Array.isArray(uploadedFiles)) {
          file = uploadedFiles[0]
        } else {
          file = uploadedFiles
        }
        const id = fields.id[0]
        const date = fields.date[0]
        const state = fields.state[0]
        if (file) {
          const fullpath = path.join(config.uploadProductDir, id)
          // 删除存在的就文件
          fs.existsSync(fullpath) && fs.unlinkSync(fullpath); // 删除旧文件
          // 重命名自动保存的文件
          fs.renameSync(file.filepath, fullpath)
        }
        productJson[id] = {
          date,
          state,
        }
        fs.writeFileSync(config.productJsonFile, JSON.stringify(productJson))
        // 返回 Vditor 要求的格式（code=0 表示成功）
        res.json({
          status: "ok",
          data: {
            date,
            id,
            state
          }
        })
      }, config.uploadProductDir)
    } else if (req.method == 'GET') {
      const result = Object.keys(productJson).map(item => {
        return {
          id: item,
          date: Number(productJson[item].date),
          state: Number(productJson[item].state)
        }
      }).sort((a, b) => {
        return b.date - a.date
      })
      res.json({
        status: "ok",
        data: result
      })
    } else if (req.method == "DELETE") {
      const deleteAll = req.query.deleteAll
      if (deleteAll) {
        fs.writeFileSync(config.productJsonFile, JSON.stringify({}))
        Object.keys(productJson).forEach(key => {
          fs.unlinkSync(config.getProductImg(key))
        })
        return res.json({
          status: "ok"
        })
      }
      delete productJson[req.query.id]
      fs.writeFileSync(config.productJsonFile, JSON.stringify(productJson))
      const delImg = config.getProductImg(req.query.id)
      fs.existsSync(delImg) && fs.unlinkSync(delImg); // 删除旧文件
      res.json({
        status: "ok"
      })
    } else {
      res.status(405).send('Method Not Allowed')
    }
  })
  server.app.get("/product-img", (req, res) => {
    const id = req.query.id
    const file = config.getProductImg(id)
    if (fs.existsSync(file)) {
      res.header('Access-Control-Allow-Origin', '*')
      setContentType(res, '.jpg')
      res.sendFile(file)
    }
  })
}
setInterval(() => { }, 5000)
module.exports = {
  ...server,
  init: function (...args) {
    server.init(...args)
    setRouter()
  }
}
