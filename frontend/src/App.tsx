import { Routes, Route, Navigate } from 'react-router-dom';
import Login from './pages/Login';
import Register from './pages/Register';
import Dashboard from './pages/Dashboard';
import Products from './pages/Products';
import Assets from './pages/Assets';
import SalarySlips from './pages/SalarySlips';
import Challans from './pages/Challans';
import Invoices from './pages/Invoices';
import Timesheets from './pages/Timesheets';

function App() {
  const isAuthenticated = !!localStorage.getItem('token');

  return (
    <div className="min-h-screen bg-gray-50">
      <Routes>
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />
        <Route
          path="/dashboard"
          element={isAuthenticated ? <Dashboard /> : <Navigate to="/login" />}
        />
        <Route
          path="/products"
          element={isAuthenticated ? <Products /> : <Navigate to="/login" />}
        />
        <Route
          path="/assets"
          element={isAuthenticated ? <Assets /> : <Navigate to="/login" />}
        />
        <Route
          path="/salary-slips"
          element={isAuthenticated ? <SalarySlips /> : <Navigate to="/login" />}
        />
        <Route
          path="/challans"
          element={isAuthenticated ? <Challans /> : <Navigate to="/login" />}
        />
        <Route
          path="/invoices"
          element={isAuthenticated ? <Invoices /> : <Navigate to="/login" />}
        />
        <Route
          path="/timesheets"
          element={isAuthenticated ? <Timesheets /> : <Navigate to="/login" />}
        />
        <Route path="/" element={<Navigate to="/dashboard" />} />
      </Routes>
    </div>
  );
}

export default App;
