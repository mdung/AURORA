import React from 'react';
import { FileCheck, Globe2, ShieldCheck, Download, Plus } from 'lucide-react';

export const TradeFinancePage = () => {
  const lcs = [
    { number: 'LC-2026-000001', type: 'Irrevocable Import LC', applicant: 'Aurora Vietnam Ltd', beneficiary: 'Siemens Industrial AG', amount: '300,000.00 USD', status: 'ISSUED', bank: 'Standard Chartered Singapore' },
    { number: 'LC-2026-000002', type: 'Transferable LC', applicant: 'Aurora Singapore Pte Ltd', beneficiary: 'Tokyo Trading Corp', amount: '450,000.00 USD', status: 'ISSUED', bank: 'DBS Bank Singapore' }
  ];

  return (
    <div className="p-8 space-y-6">
      <div className="flex justify-between items-center">
        <div>
          <h1 className="text-2xl font-bold tracking-tight">Trade Finance & Letters of Credit</h1>
          <p className="text-xs text-slate-400 mt-1">Cross-Border Commercial Trade Instruments & Document Checklist</p>
        </div>

        <button className="flex items-center gap-2 bg-blue-600 hover:bg-blue-500 text-white px-4 py-2.5 rounded-xl text-xs font-semibold shadow-lg shadow-blue-600/20 transition-all">
          <Plus className="w-4 h-4" /> Issue New Letter of Credit
        </button>
      </div>

      <div className="space-y-4">
        {lcs.map((lc) => (
          <div key={lc.number} className="bg-slate-900/60 border border-slate-800 rounded-2xl p-6 flex items-center justify-between">
            <div className="flex items-center gap-4">
              <div className="p-3 bg-blue-500/10 text-blue-400 rounded-xl border border-blue-500/20">
                <FileCheck className="w-6 h-6" />
              </div>
              <div>
                <span className="text-[10px] font-mono text-blue-400">{lc.number}</span>
                <h3 className="font-bold text-slate-100 text-base">{lc.type}</h3>
                <p className="text-xs text-slate-400 mt-1">{lc.applicant} → {lc.beneficiary}</p>
              </div>
            </div>

            <div className="text-right">
              <span className="text-lg font-bold font-mono text-emerald-400">{lc.amount}</span>
              <p className="text-[11px] text-slate-500 font-mono mt-1">{lc.bank}</p>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};
