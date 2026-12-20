import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import ClientView from './views/ClientView';
import AdminView from './views/AdminView';

function App() {
  return (
    <Router>
      <div className="min-h-screen bg-tg-bg text-tg-text">
        <Routes>
          <Route path="/" element={<ClientView />} />
          <Route path="/admin" element={<AdminView />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
