import React, { useState } from 'react';
import { Search, Filter, Download, Eye, ArrowUpRight, ArrowDownLeft, X, FileText, CheckCircle } from 'lucide-react';

export const TransactionExplorer = () => {
  const [searchTerm, setSearchTerm] = useState('');
  const [direction, setDirection] = useState<'ALL' | 'DEBIT' | 'CREDIT'>('ALL');
  const [datePreset, setDatePreset] = useState<'ALL' | 'TODAY' | 'LAST_7_DAYS' | 'LAST_30_DAYS' | 'THIS_QUARTER'>('ALL');
  const [selectedTxn, setSelectedTxn] = useState<any | null>(null);

  const sampleTransactions = [
    { id: 'TXN-2026-000105', reference: 'PAY-2026-000088', date: '2026-08-22 14:32:10', account: 'VN00100188 (Master Operating VND)', counterpart: 'Siemens Industrial AG', amount: '50,000,000.00', currency: 'VND', type: 'CREDIT', status: 'SETTLED', memo: 'Customer Invoice Settlement #8001' },
    { id: 'TXN-2026-000104', reference: 'PAY-2026-000087', date: '2026-08-22 11:15:04', account: 'VN00100188 (Master Operating VND)', counterpart: 'Samsung Electronics VN', amount: '12,500,000.00', currency: 'VND', type: 'DEBIT', status: 'SETTLED', memo: 'Vendor Disbursal Batch #409' },
    { id: 'TXN-2026-000103', reference: 'PAY-2026-000086', date: '2026-08-21 09:40:00', account: 'US00200399 (Global Treasury USD)', counterpart: 'DBS Bank Singapore', amount: '450,000.00', currency: 'USD', type: 'CREDIT', status: 'SETTLED', memo: 'Treasury Money Market Yield Settlement' }
  ];

  return (
    <div className="p-8 space-y-6 relative">
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div>
          <h1 className="text-2xl font-bold tracking-tight">Transaction Explorer</h1>
          <p className="text-xs text-slate-400 mt-1">Multi-Account Double-Entry Ledger Audit Trail & Advanced Filtering</p>
        </div>

        <div className="flex gap-3">
          <button className="flex items-center gap-2 bg-slate-900 border border-slate-800 hover:bg-slate-800 text-slate-200 px-4 py-2.5 rounded-xl text-xs font-semibold transition-all">
            <Download className="w-4 h-4 text-blue-400" /> Export CSV / Excel
          </button>
        </div>
      </div>

      {/* Filter Bar */}
      <div className="bg-slate-900/60 border border-slate-800 rounded-2xl p-4 space-y-4">
        <div className="flex flex-col md:flex-row gap-4">
          <div className="relative flex-1">
            <Search className="absolute left-3.5 top-3 w-4 h-4 text-slate-500" />
            <input
              type="text"
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
              placeholder="Search by Transaction ID, Reference, Counterpart, or Memo..."
              className="w-full bg-slate-950 border border-slate-800 rounded-xl pl-10 pr-4 py-2.5 text-xs text-slate-200 focus:outline-none focus:border-blue-500"
            />
          </div>

          <div className="flex gap-2">
            {(['ALL', 'TODAY', 'LAST_7_DAYS', 'LAST_30_DAYS', 'THIS_QUARTER'] as const).map((preset) => (
              <button
                key={preset}
                onClick={() => setDatePreset(preset)}
                className={`px-3 py-2 rounded-xl text-xs font-semibold transition-all ${
                  datePreset === preset
                    ? 'bg-blue-600/20 text-blue-400 border border-blue-500/30'
                    : 'bg-slate-950 border border-slate-800 text-slate-400 hover:text-slate-200'
                }`}
              >
                {preset.replace('_', ' ')}
              </button>
            ))}
          </div>
        </div>
      </div>

      {/* Transactions Table */}
      <div className="bg-slate-900/60 border border-slate-800 rounded-2xl overflow-hidden shadow-xl">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs">
            <thead className="bg-slate-950 text-slate-400 font-mono text-[11px] uppercase tracking-wider border-b border-slate-800 sticky top-0 z-10">
              <tr>
                <th className="p-4">Transaction Reference</th>
                <th className="p-4">Timestamp</th>
                <th className="p-4">Account</th>
                <th className="p-4">Counterpart Target</th>
                <th className="p-4 text-right">Amount</th>
                <th className="p-4 text-center">Action</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/60 text-slate-200 font-mono">
              {sampleTransactions.map((txn) => (
                <tr key={txn.id} className="hover:bg-slate-800/40 transition">
                  <td className="p-4">
                    <div className="font-bold text-blue-400">{txn.id}</div>
                    <div className="text-[10px] text-slate-500 font-sans">{txn.memo}</div>
                  </td>
                  <td className="p-4 text-slate-400 text-[11px]">{txn.date}</td>
                  <td className="p-4 text-slate-300 font-sans font-medium">{txn.account}</td>
                  <td className="p-4 text-slate-200 font-sans font-medium">{txn.counterpart}</td>
                  <td className="p-4 text-right font-bold">
                    <span className={txn.type === 'CREDIT' ? 'text-emerald-400' : 'text-rose-400'}>
                      {txn.type === 'CREDIT' ? '+' : '-'}{txn.amount} {txn.currency}
                    </span>
                  </td>
                  <td className="p-4 text-center">
                    <button
                      onClick={() => setSelectedTxn(txn)}
                      className="p-2 bg-slate-800 hover:bg-slate-700 text-slate-300 rounded-lg transition"
                      title="View Transaction Drawer"
                    >
                      <Eye className="w-3.5 h-3.5 text-blue-400" />
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {/* Side Panel Drawer */}
      {selectedTxn && (
        <div className="fixed inset-y-0 right-0 w-96 bg-slate-900 border-l border-slate-800 shadow-2xl p-6 z-50 overflow-y-auto space-y-6">
          <div className="flex items-center justify-between border-b border-slate-800 pb-4">
            <h2 className="text-base font-bold text-slate-100">Transaction Details</h2>
            <button onClick={() => setSelectedTxn(null)} className="p-1.5 text-slate-400 hover:text-slate-200 rounded-lg">
              <X className="w-5 h-5" />
            </button>
          </div>

          <div className="space-y-4 text-xs">
            <div>
              <span className="text-slate-500">Transaction ID:</span>
              <p className="font-mono text-blue-400 font-bold text-sm mt-0.5">{selectedTxn.id}</p>
            </div>
            <div>
              <span className="text-slate-500">Payment Reference:</span>
              <p className="font-mono text-slate-200 font-bold mt-0.5">{selectedTxn.reference}</p>
            </div>
            <div>
              <span className="text-slate-500">Executing Account:</span>
              <p className="text-slate-200 font-medium mt-0.5">{selectedTxn.account}</p>
            </div>
            <div>
              <span className="text-slate-500">Counterpart:</span>
              <p className="text-slate-200 font-medium mt-0.5">{selectedTxn.counterpart}</p>
            </div>
            <div>
              <span className="text-slate-500">Gross Settled Amount:</span>
              <p className="font-mono text-emerald-400 font-bold text-base mt-0.5">{selectedTxn.amount} {selectedTxn.currency}</p>
            </div>
            <div>
              <span className="text-slate-500">Memo / Narrative:</span>
              <p className="text-slate-300 mt-0.5">{selectedTxn.memo}</p>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};
