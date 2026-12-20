// 取消eslint检查
/* eslint-disable */
const express = require('express')
const path = require('path')
const fs = require('fs')
const appexpress = express()
const cors = require('cors')
const os = require('os')
const platform = os.platform()

function setLimitSize() {
  // 设置 json 和 urlencoded 中间件的请求体大小限制为 5mb
  appexpress.use(
    express.json({
      limit: '50mb'
    })
  )
  appexpress.use(
    express.urlencoded({
      limit: '50mb',
      extended: true
    })
  )
}

const R = {
  success: (res, msg, data) => {
    res.json({
      status: 'ok',
      msg: msg,
      data: data
    })
  },
  error: (res, msg, data) => {
    res.json({
      status: 'error',
      msg: msg,
      data: data
    })
  }
}

function isPC() {
  let os = require('os')
  let platform = os.platform()
  console.log(platform)
  switch (platform) {
    case 'win32':
      return true
    case 'android':
      return false
    default:
      return false
  }
}
let runningServer = null
const serverModule = {
  app: appexpress,
  init(staticPath = null, log0 = false) {
      console.log("init")
    // 部署
    // 静态资源目录，指向刚刚打包生成的 dist 目录
    staticPath && appexpress.use(express.static(staticPath))
    setLimitSize()
    appexpress.use((req, res, next) => {
      res.header('Access-Control-Allow-Origin', '*')
      res.header('Access-Control-Allow-Methods', 'DELETE,PUT,POST,GET,OPTIONS')
      // res.header('Access-Control-Allow-Headers', 'Content-Type, Authorization')
      res.header(
        'Access-Control-Allow-Headers',
        'Origin, Expires, Content-Type, X-E4M-With, Authorization'
      )

      //因edge浏览器更新 需要设置
      res.header('Cross-Origin-Resource-Policy', 'same-origin') //相同站点
      res.header('Cross-Origin-Resource-Policy', 'cross-origin') //跨域
      if (log0) {
        console.log(req.url)
      }
      next()
    })

    appexpress.use(
      cors({
        origin: '*',
        methods: 'GET,HEAD,PUT,PATCH,POST,DELETE',
        preflightContinue: false,
        optionsSuccessStatus: 204
      })
    )
    appexpress.use(express.json()) // 解析 JSON 格式的请求体
    appexpress.use(
      express.raw({
        type: 'application/octet-stream',
        limit: '100mb'
      })
    ) // 解析 URL-encoded 格式的请求体
    return serverModule
  },
  start: (port = 3000) => {
    runningServer = appexpress.listen(port, () => {
      console.log(`Example app listening on port ${port}`)
      console.log(`http://localhost:${port}`)
    })
  },
  stop: () => {
    runningServer && runningServer.close()
  }
}
module.exports = serverModule
