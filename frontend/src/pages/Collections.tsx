import React, { useState, useEffect } from 'react';
import { api } from '../services/api';
import { QrCode, FileText, CheckCircle2 } from 'lucide-react';

export const Collections: React.FC = () => {
  const [collections, setCollections] = useState<any[]>([]);
  const [virtualAccounts, setVirtualAccounts] = useState<any[]>([]);

  useEffect(() => {
    api.getCollections().then(setCollections).catch(() => {});
    api.getVirtualAccounts().then(setVirtualAccounts).catch(() => {});
  }, []);

  return (
    <div className="p-6 space-y-6">
      <div>
        <h1 className="text-xl font-bold text-white tracking-tight">Collections & Virtual Accounts</h1>
        <p className="text-xs font-mono text-slate-400">Automated Customer Virtual Account Routing & Receivables Ledger</p>
      </div>

      {/* Virtual Account Allocation */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        <div className="bg-slate-900 border border-slate-800 rounded-xl p-5">
          <h2 className="text-sm font-bold text-slate-200 mb-3 flex items-center gap-2">
            <QrCode className="w-4 h-4 text-blue-400" />
            <span>Virtual Account Directory</span>
          </h2>
          <div className="space-y-3">
            {virtualAccounts.map((va) => (
              <div key={va.id} className="p-3 bg-slate-950/60 border border-slate-800 rounded-lg text-xs font-mono flex items-center justify-between">
                <div>
                  <div className="text-blue-400 font-bold">{va.virtualAccountNumber}</div>
                  <div className="text-slate-300 font-sans">{va.customerName}</div>
                </div>
                <span className="px-2 py-0.5 rounded text-[10px] bg-emerald-500/10 text-emerald-400 border border-emerald-500/30">ACTIVE</span>
              </div>
            ))}
          </div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-5">
          <h2 className="text-sm font-bold text-slate-200 mb-3 flex items-center gap-2">
            <CheckCircle2 className="w-4 h-4 text-emerald-400" />
            <span>Recent Receivables Collected</span>
          </h2>
          <div className="space-y-3">
            {collections.map((col) => (
              <div key={col.id} className="p-3 bg-slate-950/60 border border-slate-800 rounded-lg text-xs font-mono space-y-1">
                <div className="flex items-center justify-between">
                  <span className="font-bold text-white">{col.payerName}</span>
                  <span className="text-emerald-400 font-bold">+{col.amount.toLocaleString()} {col.currency}</span>
                </div>
                <div className="text-slate-400 text-[10px]">Ref: {col.paymentReference} • Matched to Invoice {col.matchedInvoiceNumber}</div>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
};
