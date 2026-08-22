import React, { useState, useEffect } from 'react';
import { api } from '../services/api';
import { TrendingUp, Landmark, ShieldCheck, PieChart, FileSpreadsheet, Percent, HelpCircle } from 'lucide-react';

export const TreasuryCockpit: React.FC = () => {
  const [cockpit, setCockpit] = useState<any>(null);

  useEffect(() => {
    api.getTreasuryCockpit().then(setCockpit).catch(() => {});
  }, []);

  return (
    <div className="p-6 space-y-6">
      <div>
        <h1 className="text-xl font-bold text-white tracking-tight">Treasury Cockpit & CFO Command Center</h1>
        <p className="text-xs font-mono text-slate-400">Consolidated Executive Overview: Liquidity, Debt, Investments & Risk Alerts</p>
      </div>

      {/* Core Treasury Questions Card Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4 font-mono text-xs">
        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4 space-y-2">
          <div className="text-blue-400 flex items-center gap-1 font-bold">
            <Landmark className="w-4 h-4" />
            <span>Where is our money?</span>
          </div>
          <div className="text-xl font-bold text-white">158.45B VND</div>
          <div className="text-[11px] text-slate-400">Across 15 bank accounts in 3 legal entities</div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4 space-y-2">
          <div className="text-rose-400 flex items-center gap-1 font-bold">
            <Percent className="w-4 h-4" />
            <span>What do we owe?</span>
          </div>
          <div className="text-xl font-bold text-white">$3,500,000 USD</div>
          <div className="text-[11px] text-slate-400">Revolving credit facility at 5.25% interest rate</div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4 space-y-2">
          <div className="text-emerald-400 flex items-center gap-1 font-bold">
            <TrendingUp className="w-4 h-4" />
            <span>Treasury Investments</span>
          </div>
          <div className="text-xl font-bold text-white">$5,200,000 USD</div>
          <div className="text-[11px] text-slate-400">Money Market Deposits maturing in 60 days</div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4 space-y-2">
          <div className="text-cyan-400 flex items-center gap-1 font-bold">
            <ShieldCheck className="w-4 h-4" />
            <span>Credit Limit Available</span>
          </div>
          <div className="text-xl font-bold text-white">$6,500,000 USD</div>
          <div className="text-[11px] text-slate-400">65.0% unused capacity remaining</div>
        </div>
      </div>

      <div className="bg-slate-900 border border-slate-800 rounded-xl p-5">
        <h2 className="text-sm font-bold text-slate-200 mb-3">Executive Summary & Advisory</h2>
        <div className="p-4 bg-slate-950 rounded-lg border border-slate-800 text-xs font-mono text-slate-300 space-y-2 leading-relaxed">
          <p>• <strong>Consolidated Liquidity Position:</strong> Excellent liquidity buffer with 125.45B VND in operating cash and $4.85M USD in master virtual treasury accounts.</p>
          <p>• <strong>Debt Covenant & Interest Risk:</strong> Credit utilization is healthy at 35%. Next loan installment of $15,000 USD due in 30 days.</p>
          <p>• <strong>Investment Yield Strategy:</strong> $5.2M USD term deposit is earning 4.85% annual yield, generating $20,500 accrued interest to date.</p>
        </div>
      </div>
    </div>
  );
};
