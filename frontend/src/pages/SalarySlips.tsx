import React from 'react';
import { useQuery } from '@tanstack/react-query';
import api from '../lib/api';

const SalarySlips: React.FC = () => {
  const { data: salarySlips, isLoading } = useQuery({
    queryKey: ['salary-slips'],
    queryFn: async () => {
      const response = await api.get('/salary-slips');
      return response.data;
    },
  });

  return (
    <div className="p-8">
      <h1 className="text-2xl font-bold mb-6">Salary Slips</h1>
      {isLoading ? (
        <p>Loading...</p>
      ) : (
        <div className="bg-white shadow rounded-lg overflow-hidden">
          <table className="w-full text-left">
            <thead className="bg-gray-100">
              <tr>
                <th className="p-4">Employee</th>
                <th className="p-4">Period</th>
                <th className="p-4">Net Salary</th>
                <th className="p-4">Status</th>
              </tr>
            </thead>
            <tbody>
              {salarySlips?.map((slip: any) => (
                <tr key={slip.id} className="border-t">
                  <td className="p-4">{slip.employee?.firstName} {slip.employee?.lastName}</td>
                  <td className="p-4">{slip.month}/{slip.year}</td>
                  <td className="p-4">${slip.netSalary}</td>
                  <td className="p-4">{slip.status}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
};

export default SalarySlips;
