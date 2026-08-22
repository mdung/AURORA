import React, { useState, useEffect } from 'react';
import { api } from '../services/api';
import { CheckCircle2, ShieldCheck, RefreshCw, Layers } from 'lucide-react';

export const Reconciliation: React.FC = () => {
  const [summary, setSummary] = useState<any>(null);
  const [records, setRecords] = useState<any[]>([]);

  useEffect(() => {
    api.getReconciliationSummary().then(setSummary).catch(() => {});
    api.getReconciliationRecords().then(setRecords).catch(() => {});
  }, []);

  return (
    <div className="p-6 space-y-6">
      <div>
        <h1 className="text-xl font-bold text-white tracking-tight">Automated Reconciliation Engine</h1>
        <p className="text-xs font-mono text-slate-400">ERP & Bank Transaction Matching Accuracy Metrics</p>
      </div>

      {/* Accuracy KPI Banner */}
      <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4">
          <div className="text-xs font-mono text-slate-400 mb-1">Auto Match Rate</div>
          <div className="text-2xl font-bold font-mono text-emerald-400">{summary?.autoMatchRatePercent || '98.2%'}</div>
          <div className="text-[10px] text-slate-500 font-mono mt-1">High-Confidence ML Match</div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4">
          <div className="text-xs font-mono text-slate-400 mb-1">Matched Records</div>
          <div className="text-2xl font-bold font-mono text-white">{summary?.matchedCount || 1}</div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4">
          <div className="text-xs font-mono text-slate-400 mb-1">Partial Matches</div>
          <div className="text-2xl font-bold font-mono text-amber-400">{summary?.partialMatchCount || 0}</div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4">
          <div className="text-xs font-mono text-slate-400 mb-1">Manual Review Required</div>
          <div className="text-2xl font-bold font-mono text-slate-400">{summary?.unmatchedCount || 0}</div>
        </div>
      </div>

      {/* Records Table */}
      <div className="bg-slate-900 border border-slate-800 rounded-xl overflow-hidden shadow-xl">
        <div className="p-3 bg-slate-950 border-b border-slate-800 text-xs font-mono font-bold text-slate-300">
          Matched Reconciliation Audit Log
        </div>
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs">
            <thead className="bg-slate-950 text-slate-400 font-mono text-[11px] uppercase tracking-wider border-b border-slate-800">
              <tr>
                <th className="p-3.5">Transaction Ref</th>
                <th className="p-3.5">Invoice Number</th>
                <th className="p-3.5">Virtual Account</th>
                <th className="p-3.5 text-right">Matched Amount</th>
                <th className="p-3.5 text-center">Confidence</th>
                <th className="p-3.5 text-center">Status</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/60 text-slate-200 font-mono">
              {records.map((r) => (
                <tr key={r.id} className="hover:bg-slate-800/40 transition">
                  <td className="p-3.5 text-blue-400 font-bold">{r.transactionRef}</td>
                  <td className="p-3.5">{r.invoiceNumber}</td>
                  <td className="p-3.5 text-slate-400">{r.virtualAccountNumber}</td>
                  <td className="p-3.5 text-right font-bold">{r.amount.toLocaleString()} {r.currency}</td>
                  <td className="p-3.5 text-center text-emerald-400 font-bold">{r.confidenceScore}%</td>
                  <td className="p-3.5 text-center">
                    <span className="px-2 py-0.5 rounded text-[10px] bg-emerald-500/10 text-emerald-400 border border-emerald-500/30 font-semibold">
                      {r.matchStatus}
                    </span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
};
