import React from 'react';
import { useQuery } from '@tanstack/react-query';
import api from '../lib/api';

const Challans: React.FC = () => {
  const { data: challans, isLoading } = useQuery({
    queryKey: ['challans'],
    queryFn: async () => {
      const response = await api.get('/challans');
      return response.data;
    },
  });

  return (
    <div className="p-8">
      <h1 className="text-2xl font-bold mb-6">Challans (Inward/Outward)</h1>
      {isLoading ? (
        <p>Loading...</p>
      ) : (
        <div className="bg-white shadow rounded-lg overflow-hidden">
          <table className="w-full text-left">
            <thead className="bg-gray-100">
              <tr>
                <th className="p-4">Challan #</th>
                <th className="p-4">Type</th>
                <th className="p-4">Partner</th>
                <th className="p-4">Status</th>
              </tr>
            </thead>
            <tbody>
              {challans?.map((challan: any) => (
                <tr key={challan.id} className="border-t">
                  <td className="p-4">{challan.challanNumber}</td>
                  <td className="p-4">{challan.type}</td>
                  <td className="p-4">{challan.partner?.name}</td>
                  <td className="p-4">{challan.status}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
};

export default Challans;
