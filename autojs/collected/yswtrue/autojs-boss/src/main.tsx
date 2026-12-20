import Framework7React from 'framework7-react'
// Import F7 Bundle
import Framework7 from 'framework7/lite-bundle'

// Import ReactDOM
import ReactDOM from 'react-dom/client'

// Import Main App component
import App from './App.jsx'

// Init F7-React Plugin

// eslint-disable-next-line react-hooks/rules-of-hooks
Framework7.use(Framework7React)

// Mount React App
ReactDOM.createRoot(document.getElementById('root') as HTMLElement).render(
  // <React.StrictMode>
  <App />,
  // </React.StrictMode>
)
