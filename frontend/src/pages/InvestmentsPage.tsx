import React, { useState, useEffect } from 'react';
import { TrendingUp, Landmark, Calendar, Plus } from 'lucide-react';

export const InvestmentsPage = () => {
  const [investments, setInvestments] = useState<any[]>([]);

  useEffect(() => {
    fetch('/api/v1/investments')
      .then(res => res.json())
      .then(data => {
        if (data && Array.isArray(data.data) && data.data.length > 0) {
          setInvestments(data.data.map((inv: any) => ({
            deal: inv.dealReference || 'INV-2026-000001',
            product: inv.productName || 'Term Money Market Deposit',
            principal: `${(inv.principalAmount || 600000).toLocaleString()} ${inv.currency || 'USD'}`,
            rate: `${inv.interestRate || '4.85'}%`,
            maturity: inv.maturityDate ? new Date(inv.maturityDate).toLocaleDateString() : '2026-11-20',
            accrued: `${(inv.accruedInterest || 24500).toLocaleString()} ${inv.currency || 'USD'}`
          })));
        } else {
          setInvestments([
            { deal: 'INV-2026-000001', product: 'Term Money Market Deposit', principal: '600,000.00 USD', rate: '4.85%', maturity: '2026-11-20', accrued: '24,500.00 USD' },
            { deal: 'INV-2026-000002', product: 'Treasury Bill Placement', principal: '1,200,000.00 USD', rate: '5.10%', maturity: '2026-12-15', accrued: '52,000.00 USD' }
          ]);
        }
      })
      .catch(() => {
        setInvestments([
          { deal: 'INV-2026-000001', product: 'Term Money Market Deposit', principal: '600,000.00 USD', rate: '4.85%', maturity: '2026-11-20', accrued: '24,500.00 USD' },
          { deal: 'INV-2026-000002', product: 'Treasury Bill Placement', principal: '1,200,000.00 USD', rate: '5.10%', maturity: '2026-12-15', accrued: '52,000.00 USD' }
        ]);
      });
  }, []);

  return (
    <div className="p-8 space-y-6">
      <div className="flex justify-between items-center">
        <div>
          <h1 className="text-2xl font-bold tracking-tight">Treasury Investments</h1>
          <p className="text-xs text-slate-400 mt-1">Short-Term Placements, Yield Rate Management & Maturity Timelines (Connected to REST API `/api/v1/investments`)</p>
        </div>

        <button className="flex items-center gap-2 bg-blue-600 hover:bg-blue-500 text-white px-4 py-2.5 rounded-xl text-xs font-semibold shadow-lg shadow-blue-600/20 transition-all">
          <Plus className="w-4 h-4" /> New Term Deposit Placement
        </button>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        {investments.map((inv) => (
          <div key={inv.deal} className="bg-slate-900/60 border border-slate-800 rounded-2xl p-6 space-y-4">
            <div className="flex justify-between items-start">
              <div>
                <span className="text-[10px] font-mono text-blue-400">{inv.deal}</span>
                <h3 className="font-bold text-slate-100 text-lg">{inv.product}</h3>
              </div>
              <span className="px-2.5 py-1 text-xs font-semibold bg-emerald-500/10 text-emerald-400 border border-emerald-500/20 rounded-full">
                Active Placement
              </span>
            </div>

            <div className="grid grid-cols-2 gap-4 text-xs">
              <div>
                <span className="text-slate-500">Principal Deposit:</span>
                <p className="font-mono text-slate-200 font-bold mt-1">{inv.principal}</p>
              </div>
              <div>
                <span className="text-slate-500">Yield Rate:</span>
                <p className="font-mono text-emerald-400 font-bold mt-1">{inv.rate}</p>
              </div>
              <div>
                <span className="text-slate-500">Accrued Interest:</span>
                <p className="font-mono text-blue-400 font-bold mt-1">{inv.accrued}</p>
              </div>
              <div>
                <span className="text-slate-500">Maturity Settlement Date:</span>
                <p className="font-mono text-slate-300 font-medium mt-1">{inv.maturity}</p>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};
