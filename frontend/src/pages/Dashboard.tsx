import React from 'react';
import { Link } from 'react-router-dom';

const Dashboard: React.FC = () => {
  return (
    <div className="p-8">
      <h1 className="text-3xl font-bold mb-8">Dashboard</h1>
      <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
        <div className="p-6 bg-white shadow rounded-lg border-l-4 border-blue-500">
          <h2 className="text-gray-500 text-sm uppercase font-semibold">Products</h2>
          <p className="text-3xl font-bold mt-2">Manage</p>
          <Link to="/products" className="text-blue-600 text-sm mt-4 inline-block">View All →</Link>
        </div>
        <div className="p-6 bg-white shadow rounded-lg border-l-4 border-green-500">
          <h2 className="text-gray-500 text-sm uppercase font-semibold">Jobwork</h2>
          <p className="text-3xl font-bold mt-2">Challans</p>
          <Link to="/challans" className="text-green-600 text-sm mt-4 inline-block">Manage →</Link>
        </div>
        <div className="p-6 bg-white shadow rounded-lg border-l-4 border-red-500">
          <h2 className="text-gray-500 text-sm uppercase font-semibold">Billing</h2>
          <p className="text-3xl font-bold mt-2">Invoices</p>
          <Link to="/invoices" className="text-red-600 text-sm mt-4 inline-block">View All →</Link>
        </div>
        <div className="p-6 bg-white shadow rounded-lg border-l-4 border-purple-500">
          <h2 className="text-gray-500 text-sm uppercase font-semibold">HR & Payroll</h2>
          <p className="text-3xl font-bold mt-2">Timesheets</p>
          <Link to="/timesheets" className="text-purple-600 text-sm mt-4 inline-block">Submit →</Link>
          <Link to="/salary-slips" className="text-purple-600 text-sm ml-4 mt-4 inline-block">Salary Slips →</Link>
        </div>
        <div className="p-6 bg-white shadow rounded-lg border-l-4 border-yellow-500">
          <h2 className="text-gray-500 text-sm uppercase font-semibold">Assets</h2>
          <p className="text-3xl font-bold mt-2">Inventory</p>
          <Link to="/assets" className="text-yellow-600 text-sm mt-4 inline-block">Manage →</Link>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
