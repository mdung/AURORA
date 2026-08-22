import React, { useState, useEffect } from 'react';
import { AlertTriangle, ShieldAlert, CheckCircle2 } from 'lucide-react';

export const RiskCenterPage: React.FC = () => {
  const exceptions = [
    { id: 1, type: 'LARGE_PAYMENT_WARNING', title: 'Large Payment Threshold Exceeded', desc: 'PAY-2026-102 (3,000,000,000 VND) exceeds standard single-maker threshold.', severity: 'HIGH' },
    { id: 2, type: 'UNHEDGED_FX_EXPOSURE', title: 'Unhedged Currency Position', desc: '$431,250 USD net unhedged position subject to market rate shifts.', severity: 'MEDIUM' },
    { id: 3, type: 'DORMANT_ACCOUNT_ALERT', title: 'Low Account Balance Warning', desc: 'Payroll account VN00100199 approaching minimum operational buffer.', severity: 'LOW' }
  ];

  return (
    <div className="p-6 space-y-6">
      <div>
        <h1 className="text-xl font-bold text-white tracking-tight">Risk & Exception Center</h1>
        <p className="text-xs font-mono text-slate-400">Automated Corporate Financial Risk Flags & Operational Exception Monitoring</p>
      </div>

      <div className="space-y-3">
        {exceptions.map((ex) => (
          <div key={ex.id} className="bg-slate-900 border border-slate-800 rounded-xl p-5 flex items-start space-x-4">
            <div className="p-2 bg-amber-500/10 border border-amber-500/30 text-amber-400 rounded-lg">
              <AlertTriangle className="w-5 h-5" />
            </div>
            <div className="flex-1 space-y-1">
              <div className="flex items-center justify-between font-mono text-xs">
                <span className="font-bold text-white text-sm">{ex.title}</span>
                <span className={`px-2 py-0.5 rounded text-[10px] font-bold ${
                  ex.severity === 'HIGH' ? 'bg-rose-500/10 text-rose-400 border border-rose-500/30' : 'bg-amber-500/10 text-amber-400 border border-amber-500/30'
                }`}>
                  SEVERITY: {ex.severity}
                </span>
              </div>
              <p className="text-xs text-slate-300 font-sans">{ex.desc}</p>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};
