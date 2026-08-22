import React from 'react';
import { Landmark, CheckCircle, FileText } from 'lucide-react';

export const OperationsViewPage: React.FC = () => {
  return (
    <div className="p-6 space-y-6">
      <div>
        <div className="flex items-center space-x-2">
          <h1 className="text-xl font-bold text-white tracking-tight">Bank Operations Command Center</h1>
          <span className="px-2 py-0.5 rounded text-[10px] font-mono bg-purple-500/10 text-purple-400 border border-purple-500/30 font-bold uppercase">
            BANK_OPERATOR ROLE
          </span>
        </div>
        <p className="text-xs font-mono text-slate-400">Bank Operations Investigation, Trade LC Issuance & FX Settlement Oversight</p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-4 font-mono text-xs">
        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4 space-y-2">
          <div className="text-blue-400 font-bold">Trade LC Applications</div>
          <div className="text-2xl font-bold text-white">1 Active</div>
          <div className="text-slate-400 text-[11px]">LC-2026-000054 (Import LC)</div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4 space-y-2">
          <div className="text-emerald-400 font-bold">FX Settlements Today</div>
          <div className="text-2xl font-bold text-white">$500,000 USD</div>
          <div className="text-slate-400 text-[11px]">Spot Trade FX-2026-000021</div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4 space-y-2">
          <div className="text-purple-400 font-bold">Payment Clearing Queue</div>
          <div className="text-2xl font-bold text-white">0 Investigations</div>
          <div className="text-slate-400 text-[11px]">SWIFT / CITAD Real-Time Clearing</div>
        </div>
      </div>
    </div>
  );
};
