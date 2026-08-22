import React, { useState } from 'react';
import { Bell, CheckCheck, ShieldAlert, CreditCard, Sliders } from 'lucide-react';

export const NotificationsPage = () => {
  const [filter, setFilter] = useState<'ALL' | 'UNREAD' | 'SECURITY' | 'PAYMENT'>('ALL');

  const notifications = [
    { id: 1, title: 'Payment Pending Approval', message: 'Payment PAY-2026-000022 (500,000,000 VND) submitted by Dung Nguyen requires your checker approval.', category: 'PAYMENT', time: '10 mins ago', read: false },
    { id: 2, title: 'Step-Up MFA Verification', message: 'New login detected from IP 192.168.1.246. Trusted device challenge verified.', category: 'SECURITY', time: '1 hour ago', read: false },
    { id: 3, title: 'Auto-Sweep Settlement Completed', message: 'Zero Balancing Sweep executed across 3 sub-accounts. Transferred 1.5B VND to Master Account.', category: 'SYSTEM', time: '3 hours ago', read: true },
    { id: 4, title: 'Beneficiary Approval Triggered', message: 'Siemens Industrial AG account details modified by Maker. Status changed to PENDING_APPROVAL.', category: 'PAYMENT', time: 'Yesterday', read: true }
  ];

  return (
    <div className="p-8 space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-2xl font-bold tracking-tight">Notification Center</h1>
          <p className="text-xs text-slate-400 mt-1">Enterprise System Alerts, Approval Triggers & Security Activity</p>
        </div>

        <button className="flex items-center gap-2 bg-slate-900 border border-slate-800 hover:bg-slate-800 text-slate-200 px-4 py-2.5 rounded-xl text-xs font-semibold transition-all">
          <CheckCheck className="w-4 h-4 text-emerald-400" /> Mark All as Read
        </button>
      </div>

      <div className="flex gap-4 border-b border-slate-800 pb-3">
        {(['ALL', 'UNREAD', 'PAYMENT', 'SECURITY'] as const).map((cat) => (
          <button
            key={cat}
            onClick={() => setFilter(cat)}
            className={`px-3 py-1.5 rounded-lg text-xs font-semibold capitalize transition-all ${
              filter === cat
                ? 'bg-blue-600/20 text-blue-400 border border-blue-500/30'
                : 'text-slate-400 hover:text-slate-200'
            }`}
          >
            {cat}
          </button>
        ))}
      </div>

      <div className="space-y-3">
        {notifications.map((n) => (
          <div
            key={n.id}
            className={`p-5 rounded-2xl border transition-all flex items-start justify-between ${
              n.read ? 'bg-slate-900/40 border-slate-800/80 text-slate-400' : 'bg-slate-900/90 border-blue-500/30 text-slate-200 shadow-lg'
            }`}
          >
            <div className="flex items-start gap-4">
              <div className={`p-3 rounded-xl border ${n.category === 'SECURITY' ? 'bg-amber-500/10 text-amber-400 border-amber-500/20' : 'bg-blue-500/10 text-blue-400 border-blue-500/20'}`}>
                <Bell className="w-5 h-5" />
              </div>
              <div>
                <div className="flex items-center gap-3">
                  <h3 className="font-bold text-sm text-slate-100">{n.title}</h3>
                  {!n.read && <span className="w-2 h-2 rounded-full bg-blue-500"></span>}
                </div>
                <p className="text-xs text-slate-300 mt-1">{n.message}</p>
                <span className="text-[10px] text-slate-500 font-mono mt-2 block">{n.time}</span>
              </div>
            </div>
          </div>
        ))}
      </div>
    </div>
  );
};
