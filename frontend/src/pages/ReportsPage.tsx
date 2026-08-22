import React, { useState, useEffect } from 'react';
import { api } from '../services/api';
import { FileText, Download, Filter } from 'lucide-react';

export const ReportsPage: React.FC = () => {
  const [templates, setTemplates] = useState<any[]>([]);

  useEffect(() => {
    api.getMenuItems().then(() => {
      setTemplates([
        { code: 'REP-BAL-01', name: 'Account Balance Summary Report', category: 'Accounts', description: 'Consolidated balance snapshots across all corporate accounts' },
        { code: 'REP-PAY-02', name: 'Payment & Settlement Audit Report', category: 'Payments', description: 'Full history of executed, pending, and rejected payment transfers' },
        { code: 'REP-CASH-03', name: 'Cash Position & Forecasting Report', category: 'Treasury', description: '30-day liquidity projections and currency breakdown' },
        { code: 'REP-FX-04', name: 'FX Exposure & Hedge Ratios', category: 'FX', description: 'Net currency exposures and active forward hedge contracts' },
        { code: 'REP-AUD-05', name: 'Security & Audit Event Report', category: 'Security', description: 'Immutable security log of user access and approval actions' }
      ]);
    });
  }, []);

  const downloadCsv = (code: string) => {
    window.open(`/api/v1/reports/download/csv?reportCode=${code}`, '_blank');
  };

  return (
    <div className="p-6 space-y-6">
      <div>
        <h1 className="text-xl font-bold text-white tracking-tight">Report Center</h1>
        <p className="text-xs font-mono text-slate-400">Generate and Export Corporate Treasury & Financial Audit Reports</p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
        {templates.map((tpl) => (
          <div key={tpl.code} className="bg-slate-900 border border-slate-800 rounded-xl p-5 flex flex-col justify-between space-y-3">
            <div>
              <div className="flex items-center justify-between text-xs font-mono mb-1">
                <span className="text-blue-400 font-bold">{tpl.code}</span>
                <span className="px-2 py-0.5 rounded bg-slate-800 text-slate-400">{tpl.category}</span>
              </div>
              <h2 className="text-sm font-bold text-white">{tpl.name}</h2>
              <p className="text-xs text-slate-400 mt-1">{tpl.description}</p>
            </div>

            <div className="flex items-center space-x-2 pt-2 border-t border-slate-800">
              <button
                onClick={() => downloadCsv(tpl.code)}
                className="px-3 py-1.5 bg-blue-600 hover:bg-blue-500 text-white rounded text-xs font-semibold flex items-center space-x-1.5 transition shadow"
              >
                <Download className="w-3.5 h-3.5" />
                <span>Export CSV</span>
              </button>
              <button
                onClick={() => downloadCsv(tpl.code)}
                className="px-3 py-1.5 bg-slate-800 hover:bg-slate-700 text-slate-300 rounded text-xs font-semibold flex items-center space-x-1.5 transition"
              >
                <FileText className="w-3.5 h-3.5" />
                <span>Export Excel</span>
              </button>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};
