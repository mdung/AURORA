import React, { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { api } from '../services/api';
import { BankAccount } from '../types';
import { Wallet, Copy, Check, Filter, Search, Eye, EyeOff, ExternalLink } from 'lucide-react';

export const Accounts: React.FC = () => {
  const [accounts, setAccounts] = useState<BankAccount[]>([]);
  const [copiedAccount, setCopiedAccount] = useState<string | null>(null);
  const [search, setSearch] = useState('');
  const [showBalances, setShowBalances] = useState(true);

  useEffect(() => {
    api.getAccounts().then(setAccounts).catch(() => {});
  }, []);

  const copyToClipboard = (num: string) => {
    navigator.clipboard.writeText(num);
    setCopiedAccount(num);
    setTimeout(() => setCopiedAccount(null), 2000);
  };

  const filtered = accounts.filter(
    (a) =>
      a.accountNumber.includes(search) ||
      a.nickname.toLowerCase().includes(search.toLowerCase()) ||
      a.currency.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div className="p-6 space-y-6">
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div>
          <h1 className="text-xl font-bold text-white tracking-tight">Account Portfolio</h1>
          <p className="text-xs font-mono text-slate-400">Multi-Entity & Multi-Currency Treasury Accounts</p>
        </div>

        <div className="flex items-center gap-3">
          <button
            onClick={() => setShowBalances(!showBalances)}
            className="flex items-center gap-2 bg-slate-900 border border-slate-800 hover:bg-slate-800 text-slate-300 px-3 py-1.5 rounded-lg text-xs font-semibold transition"
          >
            {showBalances ? <EyeOff className="w-3.5 h-3.5 text-blue-400" /> : <Eye className="w-3.5 h-3.5 text-emerald-400" />}
            {showBalances ? 'Hide Balances' : 'Show Balances'}
          </button>

          <div className="relative max-w-xs">
            <Search className="w-4 h-4 text-slate-500 absolute left-3 top-2.5" />
            <input
              type="text"
              placeholder="Filter accounts by number, nickname, currency..."
              className="w-full bg-slate-900 border border-slate-800 rounded-lg pl-9 pr-3 py-1.5 text-xs text-slate-100 placeholder-slate-500 focus:outline-none focus:border-blue-500"
              value={search}
              onChange={(e) => setSearch(e.target.value)}
            />
          </div>
        </div>
      </div>

      <div className="bg-slate-900 border border-slate-800 rounded-xl overflow-hidden shadow-xl">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs">
            <thead className="bg-slate-950 text-slate-400 font-mono text-[11px] uppercase tracking-wider border-b border-slate-800 sticky top-0 z-10">
              <tr>
                <th className="p-3.5">Account Number & IBAN</th>
                <th className="p-3.5">Account Nickname</th>
                <th className="p-3.5">Currency</th>
                <th className="p-3.5">Type</th>
                <th className="p-3.5 text-right">Ledger Balance</th>
                <th className="p-3.5 text-right">Available Balance</th>
                <th className="p-3.5 text-center">Status</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/60 text-slate-200 font-mono">
              {filtered.map((acc) => (
                <tr key={acc.id} className="hover:bg-slate-800/40 transition">
                  <td className="p-3.5">
                    <div className="flex items-center space-x-2">
                      <Link to={`/accounts/${acc.accountNumber}`} className="font-bold text-blue-400 hover:underline flex items-center gap-1">
                        {acc.accountNumber} <ExternalLink className="w-3 h-3 text-slate-500" />
                      </Link>
                      <button
                        onClick={() => copyToClipboard(acc.accountNumber)}
                        className="text-slate-500 hover:text-slate-300 transition"
                        title="Copy Account Number"
                      >
                        {copiedAccount === acc.accountNumber ? <Check className="w-3.5 h-3.5 text-emerald-400" /> : <Copy className="w-3.5 h-3.5" />}
                      </button>
                    </div>
                    {acc.iban && <div className="text-[10px] text-slate-500">{acc.iban}</div>}
                  </td>
                  <td className="p-3.5 font-sans font-medium text-slate-200">{acc.nickname}</td>
                  <td className="p-3.5">
                    <span className="px-2 py-0.5 rounded bg-blue-500/10 text-blue-400 border border-blue-500/30 text-[10px] font-bold">
                      {acc.currency}
                    </span>
                  </td>
                  <td className="p-3.5 text-slate-400 text-[11px]">{acc.accountType}</td>
                  <td className="p-3.5 text-right font-bold">
                    {showBalances ? `${acc.ledgerBalance.toLocaleString()} ${acc.currency}` : '••••••••••••'}
                  </td>
                  <td className="p-3.5 text-right font-bold text-emerald-400">
                    {showBalances ? `${acc.availableBalance.toLocaleString()} ${acc.currency}` : '••••••••••••'}
                  </td>
                  <td className="p-3.5 text-center">
                    <span className="px-2 py-0.5 rounded-full text-[10px] bg-emerald-500/10 text-emerald-400 border border-emerald-500/30 font-semibold">
                      {acc.status}
                    </span>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
};
