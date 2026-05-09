import React from 'react';
import { useQuery } from '@tanstack/react-query';
import api from '../lib/api';

const Invoices: React.FC = () => {
  const { data: invoices, isLoading } = useQuery({
    queryKey: ['invoices'],
    queryFn: async () => {
      const response = await api.get('/invoices');
      return response.data;
    },
  });

  return (
    <div className="p-8">
      <h1 className="text-2xl font-bold mb-6">Invoices</h1>
      {isLoading ? (
        <p>Loading...</p>
      ) : (
        <div className="bg-white shadow rounded-lg overflow-hidden">
          <table className="w-full text-left">
            <thead className="bg-gray-100">
              <tr>
                <th className="p-4">Invoice #</th>
                <th className="p-4">Partner</th>
                <th className="p-4">Grand Total</th>
                <th className="p-4">Status</th>
              </tr>
            </thead>
            <tbody>
              {invoices?.map((invoice: any) => (
                <tr key={invoice.id} className="border-t">
                  <td className="p-4">{invoice.invoiceNumber}</td>
                  <td className="p-4">{invoice.partner?.name}</td>
                  <td className="p-4">${invoice.grandTotal}</td>
                  <td className="p-4">{invoice.status}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
};

export default Invoices;
