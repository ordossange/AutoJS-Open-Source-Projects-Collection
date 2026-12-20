import * as F7 from 'framework7-react'
import { useState } from 'react'

import jpgFile from '../assets/head.jpg'
import { invokeFn } from '../utils/bridge'

export default function LoginPage() {
  const [username, setUsername] = useState('test1')
  const [password, setPassword] = useState('123456987')

  const onSubmit = async () => {
    if (!username || !password) {
      F7.f7.dialog.alert('请输入账号和密码')
      return
    }
    try {
      F7.f7.preloader.show()
      let result = await invokeFn('login', { username, password })
      console.log('登陆结果', JSON.stringify(result))
    }
    finally {
      F7.f7.preloader.hide()
    }
    F7.f7.views.main.router.navigate('/logs/')
  }

  return (
    <F7.Page name="login">
      <F7.Navbar title="登录" />
      <F7.Block strong>
        <img src={jpgFile} alt="logo" width={64} height={64} style={{ display: 'block', margin: '10px auto' }} />
      </F7.Block>
      <F7.List form>
        <F7.ListInput
          label="账号"
          type="text"
          placeholder="请输入账号"
          clearButton
          value={username}
          onInput={e => setUsername((e.target as HTMLInputElement).value)}
        />
        <F7.ListInput
          label="密码"
          type="password"
          placeholder="请输入密码"
          clearButton
          value={password}
          onInput={e => setPassword((e.target as HTMLInputElement).value)}
        />
      </F7.List>
      <F7.Block strong>
        <F7.Button large fill onClick={onSubmit}>登录</F7.Button>
      </F7.Block>
    </F7.Page>
  )
}
