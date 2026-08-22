import React from 'react';
import { Calendar as CalendarIcon, Clock, ArrowRightLeft, Landmark, DollarSign } from 'lucide-react';

export const CalendarPage = () => {
  const events = [
    { date: '2026-08-25', title: 'Scheduled Payroll Disbursal Batch', type: 'PAYMENT', amount: '18,500,000,000 VND' },
    { date: '2026-09-10', title: 'Loan Interest Installment Settlement', type: 'LOAN', amount: '15,000.00 USD' },
    { date: '2026-11-20', title: 'Treasury Deposit Maturity (INV-2026-000001)', type: 'INVESTMENT', amount: '624,500.00 USD' }
  ];

  return (
    <div className="p-8 space-y-6">
      <div>
        <h1 className="text-2xl font-bold tracking-tight">Financial Calendar & Execution Schedule</h1>
        <p className="text-xs text-slate-400 mt-1">Upcoming Scheduled Payments, Loan Installments & Investment Maturities</p>
      </div>

      <div className="space-y-4">
        {events.map((ev, i) => (
          <div key={i} className="bg-slate-900/60 border border-slate-800 rounded-2xl p-5 flex items-center justify-between">
            <div className="flex items-center gap-4">
              <div className="p-3 bg-blue-500/10 text-blue-400 rounded-xl border border-blue-500/20">
                <CalendarIcon className="w-6 h-6" />
              </div>
              <div>
                <span className="text-[10px] font-mono text-blue-400">{ev.date}</span>
                <h3 className="font-bold text-slate-100 text-base">{ev.title}</h3>
                <p className="text-xs text-slate-400 mt-0.5">{ev.type} Execution Schedule</p>
              </div>
            </div>

            <div className="text-right">
              <span className="text-lg font-bold font-mono text-emerald-400">{ev.amount}</span>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};
