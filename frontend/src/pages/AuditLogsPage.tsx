import React, { useState } from 'react';
import { Shield, Search, Download, Filter } from 'lucide-react';

export const AuditLogsPage = () => {
  const [searchTerm, setSearchTerm] = useState('');

  const logs = [
    { id: 'AUD-901', user: 'cfo@aurora-demo.com', action: 'USER_LOGIN_SUCCESS', module: 'AUTH', ip: '192.168.1.246', timestamp: '2026-08-22 17:35:10', status: 'SUCCESS' },
    { id: 'AUD-902', user: 'accountant@aurora-demo.com', action: 'PAYMENT_CREATED', module: 'PAYMENT', ip: '192.168.1.246', timestamp: '2026-08-22 16:20:44', status: 'SUCCESS' },
    { id: 'AUD-903', user: 'approver@aurora-demo.com', action: 'PAYMENT_APPROVED', module: 'APPROVAL', ip: '192.168.1.246', timestamp: '2026-08-22 16:45:00', status: 'SUCCESS' }
  ];

  return (
    <div className="p-8 space-y-6">
      <div className="flex justify-between items-center">
        <div>
          <h1 className="text-2xl font-bold tracking-tight">Security Audit Logs</h1>
          <p className="text-xs text-slate-400 mt-1">Immutable Trail of Enterprise System Actions, Authentication & Transactions</p>
        </div>

        <button className="flex items-center gap-2 bg-slate-900 border border-slate-800 hover:bg-slate-800 text-slate-200 px-4 py-2.5 rounded-xl text-xs font-semibold transition-all">
          <Download className="w-4 h-4 text-blue-400" /> Export Audit CSV
        </button>
      </div>

      <div className="flex gap-4">
        <div className="relative flex-1">
          <Search className="absolute left-3.5 top-3 w-4 h-4 text-slate-500" />
          <input
            type="text"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            placeholder="Search by User, Action, Correlation ID, or IP..."
            className="w-full bg-slate-900 border border-slate-800 rounded-xl pl-10 pr-4 py-2.5 text-xs text-slate-200 focus:outline-none focus:border-blue-500"
          />
        </div>
      </div>

      <div className="bg-slate-900/60 border border-slate-800 rounded-2xl overflow-hidden">
        <table className="w-full text-left text-xs text-slate-300">
          <thead className="bg-slate-950/80 text-slate-400 font-semibold uppercase border-b border-slate-800">
            <tr>
              <th className="p-4">Audit ID</th>
              <th className="p-4">User</th>
              <th className="p-4">Action</th>
              <th className="p-4">Module</th>
              <th className="p-4">IP Address</th>
              <th className="p-4">Timestamp</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-slate-800/60">
            {logs.map((log) => (
              <tr key={log.id} className="hover:bg-slate-800/30 transition-all">
                <td className="p-4 font-mono text-blue-400 font-bold">{log.id}</td>
                <td className="p-4 font-medium text-slate-200">{log.user}</td>
                <td className="p-4 font-mono text-slate-100">{log.action}</td>
                <td className="p-4 text-slate-400">{log.module}</td>
                <td className="p-4 font-mono text-slate-500">{log.ip}</td>
                <td className="p-4 font-mono text-slate-500">{log.timestamp}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};
