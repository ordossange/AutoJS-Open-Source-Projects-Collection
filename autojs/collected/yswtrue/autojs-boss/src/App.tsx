import * as F7 from 'framework7-react'
import { useEffect, useMemo } from 'react'

import LoginPage from './pages/LoginPage'
import LogViewerPage from './pages/LogViewerPage'

// Root App with Router
export default function App() {
  const routes = useMemo(() => ([
    { path: '/', component: LoginPage },
    { path: '/logs/', component: LogViewerPage },
  ]), [])

  // 挂载一个示例函数给 AJ 调用（保持原示例语义）
  useEffect(() => {
    // @ts-expect-error window type
    window.test_aj_call_web = () => '我是 web 返回值'
  }, [])

  return (
    <F7.App routes={routes} theme="auto" name="AutoX Kit">
      <F7.View main url="/" />
    </F7.App>
  )
}
