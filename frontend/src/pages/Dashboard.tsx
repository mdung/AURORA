import React, { useState, useEffect } from 'react';
import { useTranslation } from 'react-i18next';
import { useNavigate } from 'react-router-dom';
import { api } from '../services/api';
import { BankAccount, Payment, ApprovalRequest } from '../types';
import { Wallet, ArrowUpRight, ArrowDownRight, Clock, AlertTriangle, TrendingUp, Send, RefreshCw, ShieldCheck } from 'lucide-react';
import { ResponsiveContainer, AreaChart, Area, XAxis, YAxis, Tooltip } from 'recharts';

export const Dashboard: React.FC = () => {
  const { t } = useTranslation();
  const navigate = useNavigate();
  const [accounts, setAccounts] = useState<BankAccount[]>([]);
  const [pendingApprovals, setPendingApprovals] = useState<ApprovalRequest[]>([]);
  const [forecastData, setForecastData] = useState<any[]>([]);

  useEffect(() => {
    api.getAccounts().then(setAccounts).catch(() => {});
    api.getApprovals('PENDING').then(setPendingApprovals).catch(() => {});
    api.getCashForecast().then(setForecastData).catch(() => {});
  }, []);

  return (
    <div className="p-6 space-y-6">
      {/* Header */}
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div>
          <h1 className="text-xl font-bold text-white tracking-tight">{t('dashboard.title')}</h1>
          <p className="text-xs font-mono text-slate-400">Aurora Holdings Group • Real-Time Consolidated Liquidity</p>
        </div>

        <div className="flex items-center space-x-3">
          <button
            onClick={() => navigate('/payments')}
            className="px-3 py-2 bg-blue-600 hover:bg-blue-500 text-white rounded-lg text-xs font-semibold flex items-center space-x-2 transition shadow-lg shadow-blue-600/20"
          >
            <Send className="w-3.5 h-3.5" />
            <span>{t('dashboard.createPayment')}</span>
          </button>
          <button
            onClick={() => navigate('/fx')}
            className="px-3 py-2 bg-slate-800 hover:bg-slate-700 text-slate-200 border border-slate-700 rounded-lg text-xs font-semibold flex items-center space-x-2 transition"
          >
            <RefreshCw className="w-3.5 h-3.5 text-blue-400" />
            <span>{t('dashboard.bookFx')}</span>
          </button>
        </div>
      </div>

      {/* KPI Cards Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-4">
        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4 relative overflow-hidden">
          <div className="flex items-center justify-between text-slate-400 text-xs font-mono mb-2">
            <span>{t('dashboard.totalLiquidity')}</span>
            <Wallet className="w-4 h-4 text-blue-400" />
          </div>
          <div className="text-2xl font-bold font-mono text-white tracking-tight">
            158,450,000,000 <span className="text-xs font-sans text-blue-400 font-semibold">VND</span>
          </div>
          <div className="mt-2 flex items-center text-[11px] text-emerald-400 space-x-1 font-mono">
            <ArrowUpRight className="w-3.5 h-3.5" />
            <span>+4.2% vs previous period</span>
          </div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4">
          <div className="flex items-center justify-between text-slate-400 text-xs font-mono mb-2">
            <span>{t('dashboard.pendingApprovals')}</span>
            <Clock className="w-4 h-4 text-amber-400" />
          </div>
          <div className="text-2xl font-bold font-mono text-amber-400">
            {pendingApprovals.length} <span className="text-xs font-sans text-slate-400 font-normal">items</span>
          </div>
          <div className="mt-2 text-[11px] text-slate-400 font-mono">
            Requires SoD Checker Approval
          </div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4">
          <div className="flex items-center justify-between text-slate-400 text-xs font-mono mb-2">
            <span>{t('dashboard.todayInflow')}</span>
            <ArrowUpRight className="w-4 h-4 text-emerald-400" />
          </div>
          <div className="text-2xl font-bold font-mono text-emerald-400">
            +125,000,000 <span className="text-xs font-sans text-slate-400">VND</span>
          </div>
          <div className="mt-2 text-[11px] text-slate-400 font-mono">
            Auto-matched via Virtual Account
          </div>
        </div>

        <div className="bg-slate-900 border border-slate-800 rounded-xl p-4">
          <div className="flex items-center justify-between text-slate-400 text-xs font-mono mb-2">
            <span>{t('dashboard.todayOutflow')}</span>
            <ArrowDownRight className="w-4 h-4 text-rose-400" />
          </div>
          <div className="text-2xl font-bold font-mono text-rose-400">
            -45,000,000 <span className="text-xs font-sans text-slate-400">VND</span>
          </div>
          <div className="mt-2 text-[11px] text-slate-400 font-mono">
            Freight Forwarding Settlement
          </div>
        </div>
      </div>

      {/* Main Chart + Pending Approvals Alert Section */}
      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        {/* Cash Flow Forecast Graph */}
        <div className="lg:col-span-2 bg-slate-900 border border-slate-800 rounded-xl p-5">
          <div className="flex items-center justify-between mb-4">
            <div>
              <h2 className="text-sm font-bold text-slate-200">{t('dashboard.cashForecast')}</h2>
              <p className="text-[11px] font-mono text-slate-400">30-Day Deterministic Projection</p>
            </div>
            <div className="flex items-center space-x-3 text-xs font-mono">
              <span className="flex items-center text-blue-400"><span className="w-2 h-2 rounded-full bg-blue-500 mr-1.5"></span> Net Balance</span>
              <span className="flex items-center text-emerald-400"><span className="w-2 h-2 rounded-full bg-emerald-500 mr-1.5"></span> Inflow</span>
            </div>
          </div>

          <div className="h-64">
            <ResponsiveContainer width="100%" height="100%">
              <AreaChart data={forecastData}>
                <defs>
                  <linearGradient id="colorNet" x1="0" y1="0" x2="0" y2="1">
                    <stop offset="5%" stopColor="#3b82f6" stopOpacity={0.4}/>
                    <stop offset="95%" stopColor="#3b82f6" stopOpacity={0}/>
                  </linearGradient>
                </defs>
                <XAxis dataKey="date" stroke="#64748b" fontSize={10} tickLine={false} />
                <YAxis stroke="#64748b" fontSize={10} tickLine={false} />
                <Tooltip contentStyle={{ backgroundColor: '#0f172a', borderColor: '#334155', borderRadius: '8px', fontSize: '11px' }} />
                <Area type="monotone" dataKey="netBalance" stroke="#3b82f6" fillOpacity={1} fill="url(#colorNet)" strokeWidth={2} />
              </AreaChart>
            </ResponsiveContainer>
          </div>
        </div>

        {/* Actionable Pending Approvals & Risk Signals */}
        <div className="bg-slate-900 border border-slate-800 rounded-xl p-5 flex flex-col justify-between">
          <div>
            <div className="flex items-center justify-between pb-3 border-b border-slate-800 mb-4">
              <h2 className="text-sm font-bold text-slate-200 flex items-center gap-2">
                <AlertTriangle className="w-4 h-4 text-amber-400" />
                <span>Action Required</span>
              </h2>
              <span className="text-[10px] font-mono bg-amber-500/10 text-amber-400 px-2 py-0.5 rounded border border-amber-500/30">
                {pendingApprovals.length} Pending
              </span>
            </div>

            <div className="space-y-3">
              {pendingApprovals.map((req) => (
                <div key={req.id} className="p-3 bg-slate-950/60 border border-slate-800 rounded-lg text-xs space-y-1">
                  <div className="flex items-center justify-between font-mono">
                    <span className="font-semibold text-blue-400">{req.targetReference}</span>
                    <span className="text-slate-200 font-bold">{req.amount.toLocaleString()} {req.currency}</span>
                  </div>
                  <div className="text-slate-400 text-[11px]">Requested by: {req.requesterName}</div>
                  <div className="pt-2 flex justify-end">
                    <button
                      onClick={() => navigate('/approvals')}
                      className="px-2.5 py-1 bg-blue-600 hover:bg-blue-500 text-white font-semibold rounded text-[11px] transition"
                    >
                      Review & Approve
                    </button>
                  </div>
                </div>
              ))}

              {pendingApprovals.length === 0 && (
                <div className="text-center py-8 text-slate-500 text-xs">
                  <ShieldCheck className="w-8 h-8 text-slate-600 mx-auto mb-2" />
                  All transactions approved. No pending approval requests.
                </div>
              )}
            </div>
          </div>

          <div className="pt-4 border-t border-slate-800 mt-4 text-[11px] text-slate-400 font-mono">
            Security Compliance: SoD Enforced • OWASP ASVS 5.0
          </div>
        </div>
      </div>
    </div>
  );
};
