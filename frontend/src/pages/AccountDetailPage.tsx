import React, { useState } from 'react';
import { useParams, Link } from 'react-router-dom';
import { ArrowLeft, Building2, Download, CreditCard, PieChart, ShieldCheck, ArrowUpRight, ArrowDownLeft } from 'lucide-react';

export const AccountDetailPage = () => {
  const { id } = useParams<{ id: string }>();
  const [activeTab, setActiveTab] = useState<'overview' | 'transactions' | 'statements' | 'analytics'>('overview');

  const sampleAccount = {
    accountNumber: id || 'VN00100188',
    nickname: 'Master Operating VND Account',
    iban: `IBAN-${id || 'VN00100188'}`,
    currency: 'VND',
    ledgerBalance: '125,450,000,000.00',
    availableBalance: '125,450,000,000.00',
    legalEntity: 'Aurora Vietnam Ltd (VN01)',
    branch: 'Global Enterprise Banking Center',
    status: 'ACTIVE',
    swift: 'AURORAVNX'
  };

  return (
    <div className="p-8 space-y-6">
      <div className="flex items-center justify-between">
        <div className="flex items-center gap-4">
          <Link to="/accounts" className="p-2 bg-slate-900 border border-slate-800 hover:bg-slate-800 rounded-xl text-slate-400 hover:text-slate-100 transition-all">
            <ArrowLeft className="w-5 h-5" />
          </Link>
          <div>
            <div className="flex items-center gap-3">
              <h1 className="text-2xl font-bold tracking-tight">{sampleAccount.nickname}</h1>
              <span className="px-2.5 py-1 text-xs font-semibold bg-emerald-500/10 text-emerald-400 border border-emerald-500/20 rounded-full">
                {sampleAccount.status}
              </span>
            </div>
            <p className="text-xs text-slate-400 mt-1 font-mono">{sampleAccount.accountNumber} • {sampleAccount.legalEntity}</p>
          </div>
        </div>

        <button className="flex items-center gap-2 bg-slate-900 border border-slate-800 hover:bg-slate-800 text-slate-200 px-4 py-2.5 rounded-xl text-xs font-semibold transition-all">
          <Download className="w-4 h-4 text-blue-400" /> Export MT940 / CSV Statement
        </button>
      </div>

      {/* Account Metric Cards */}
      <div className="grid grid-cols-1 md:grid-cols-4 gap-6">
        <div className="bg-slate-900/60 border border-slate-800 rounded-2xl p-5">
          <span className="text-xs font-semibold uppercase text-slate-400">Available Balance</span>
          <div className="text-xl font-bold font-mono text-emerald-400 mt-2">{sampleAccount.availableBalance} {sampleAccount.currency}</div>
        </div>
        <div className="bg-slate-900/60 border border-slate-800 rounded-2xl p-5">
          <span className="text-xs font-semibold uppercase text-slate-400">Ledger Balance</span>
          <div className="text-xl font-bold font-mono text-slate-100 mt-2">{sampleAccount.ledgerBalance} {sampleAccount.currency}</div>
        </div>
        <div className="bg-slate-900/60 border border-slate-800 rounded-2xl p-5">
          <span className="text-xs font-semibold uppercase text-slate-400">Account Currency</span>
          <div className="text-xl font-bold font-mono text-blue-400 mt-2">{sampleAccount.currency}</div>
        </div>
        <div className="bg-slate-900/60 border border-slate-800 rounded-2xl p-5">
          <span className="text-xs font-semibold uppercase text-slate-400">Servicing Branch</span>
          <div className="text-sm font-semibold text-slate-200 mt-2">{sampleAccount.branch}</div>
        </div>
      </div>

      {/* Tabs Header */}
      <div className="flex border-b border-slate-800 gap-8">
        {(['overview', 'transactions', 'statements', 'analytics'] as const).map((tab) => (
          <button
            key={tab}
            onClick={() => setActiveTab(tab)}
            className={`pb-4 text-sm font-semibold capitalize transition-all border-b-2 ${
              activeTab === tab
                ? 'border-blue-500 text-blue-400'
                : 'border-transparent text-slate-400 hover:text-slate-200'
            }`}
          >
            {tab}
          </button>
        ))}
      </div>

      {/* Tab Content */}
      <div className="bg-slate-900/60 border border-slate-800 rounded-2xl p-6">
        {activeTab === 'overview' && (
          <div className="space-y-6">
            <h3 className="text-sm font-bold uppercase tracking-wider text-slate-400">Account Specifications</h3>
            <div className="grid grid-cols-2 gap-6 text-xs">
              <div>
                <span className="text-slate-500">Account Number:</span>
                <p className="font-mono text-slate-200 font-bold mt-1">{sampleAccount.accountNumber}</p>
              </div>
              <div>
                <span className="text-slate-500">IBAN:</span>
                <p className="font-mono text-slate-200 font-bold mt-1">{sampleAccount.iban}</p>
              </div>
              <div>
                <span className="text-slate-500">SWIFT / BIC:</span>
                <p className="font-mono text-slate-200 font-bold mt-1">{sampleAccount.swift}</p>
              </div>
              <div>
                <span className="text-slate-500">Legal Entity Owner:</span>
                <p className="text-slate-200 font-bold mt-1">{sampleAccount.legalEntity}</p>
              </div>
            </div>
          </div>
        )}

        {activeTab === 'transactions' && (
          <div className="space-y-4">
            <h3 className="text-sm font-bold uppercase tracking-wider text-slate-400">Recent Account Transactions</h3>
            <div className="space-y-3 text-xs">
              <div className="p-4 bg-slate-950/60 border border-slate-800 rounded-xl flex items-center justify-between">
                <div className="flex items-center gap-3">
                  <div className="p-2 bg-emerald-500/10 text-emerald-400 rounded-lg">
                    <ArrowDownLeft className="w-4 h-4" />
                  </div>
                  <div>
                    <p className="font-bold text-slate-200">Customer Invoice Collection - Siemens Industrial AG</p>
                    <p className="text-slate-500 text-[10px]">TXN-2026-000105 • 2026-08-22 14:32</p>
                  </div>
                </div>
                <span className="font-mono font-bold text-emerald-400">+50,000,000.00 VND</span>
              </div>
              <div className="p-4 bg-slate-950/60 border border-slate-800 rounded-xl flex items-center justify-between">
                <div className="flex items-center gap-3">
                  <div className="p-2 bg-rose-500/10 text-rose-400 rounded-lg">
                    <ArrowUpRight className="w-4 h-4" />
                  </div>
                  <div>
                    <p className="font-bold text-slate-200">Vendor Disbursal - Samsung Electronics VN</p>
                    <p className="text-slate-500 text-[10px]">PAY-2026-000088 • 2026-08-22 11:15</p>
                  </div>
                </div>
                <span className="font-mono font-bold text-rose-400">-12,500,000.00 VND</span>
              </div>
            </div>
          </div>
        )}

        {activeTab === 'statements' && (
          <div className="space-y-4 text-xs text-slate-400">
            <p>Statements generated on-demand in MT940, BAI2, CSV, and PDF formats.</p>
            <div className="flex gap-4">
              <button className="px-4 py-2 bg-blue-600/20 text-blue-400 border border-blue-500/30 rounded-lg font-semibold">Download Monthly Statement (PDF)</button>
              <button className="px-4 py-2 bg-slate-800 text-slate-200 rounded-lg font-semibold">Export Swift MT940</button>
            </div>
          </div>
        )}

        {activeTab === 'analytics' && (
          <div className="space-y-4 text-xs text-slate-400">
            <p>Account Cash Velocity & Liquidity Utilization Trend Analysis.</p>
            <div className="h-40 bg-slate-950/50 border border-slate-800 rounded-xl flex items-center justify-center font-mono text-slate-500">
              [Liquidity Utilization & Balance Trend Analytics Chart]
            </div>
          </div>
        )}
      </div>
    </div>
  );
};
