import React from 'react';
import { useQuery } from '@tanstack/react-query';
import api from '../lib/api';

const Timesheets: React.FC = () => {
  const { data: timesheets, isLoading } = useQuery({
    queryKey: ['timesheets'],
    queryFn: async () => {
      const response = await api.get('/timesheets');
      return response.data;
    },
  });

  return (
    <div className="p-8">
      <h1 className="text-2xl font-bold mb-6">Timesheets</h1>
      {isLoading ? (
        <p>Loading...</p>
      ) : (
        <div className="bg-white shadow rounded-lg overflow-hidden">
          <table className="w-full text-left">
            <thead className="bg-gray-100">
              <tr>
                <th className="p-4">Employee</th>
                <th className="p-4">Date</th>
                <th className="p-4">Hours</th>
                <th className="p-4">Status</th>
              </tr>
            </thead>
            <tbody>
              {timesheets?.map((ts: any) => (
                <tr key={ts.id} className="border-t">
                  <td className="p-4">{ts.employee?.firstName} {ts.employee?.lastName}</td>
                  <td className="p-4">{ts.date}</td>
                  <td className="p-4">{ts.hoursWorked}</td>
                  <td className="p-4">{ts.status}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
};

export default Timesheets;
