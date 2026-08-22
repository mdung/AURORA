import React, { useState, useEffect } from 'react';
import { api } from '../services/api';
import { FxRate, FxDeal } from '../types';
import { RefreshCw, TrendingUp, ShieldAlert, ArrowRight } from 'lucide-react';

export const FxWorkspace: React.FC = () => {
  const [rates, setRates] = useState<FxRate[]>([]);
  const [deals, setDeals] = useState<FxDeal[]>([]);
  const [exposures, setExposures] = useState<any>(null);

  // FX Booking Form State
  const [buyCurrency, setBuyCurrency] = useState('USD');
  const [buyAmount, setBuyAmount] = useState('500000');
  const [sellCurrency, setSellCurrency] = useState('VND');
  const [bookingMsg, setBookingMsg] = useState('');
  const [loading, setLoading] = useState(false);

  const loadFx = () => {
    api.getFxRates().then(setRates).catch(() => {});
    api.getFxDeals().then(setDeals).catch(() => {});
    api.getFxExposures().then(setExposures).catch(() => {});
  };

  useEffect(() => {
    loadFx();
  }, []);

  const handleBookDeal = async (e: React.FormEvent) => {
    e.preventDefault();
    setLoading(true);
    setBookingMsg('');
    try {
      const booked = await api.bookFxDeal({
        dealType: 'SPOT',
        buyCurrency: buyCurrency as any,
        buyAmount: parseFloat(buyAmount),
        sellCurrency: sellCurrency as any,
        sellAmount: parseFloat(buyAmount) * 25450,
        rate: 25450,
      });
      setBookingMsg(`FX Spot Deal ${booked.dealReference} Booked Successfully! Rate: 25,450 VND/USD.`);
      loadFx();
    } catch (err: any) {
      setBookingMsg(`Booking Error: ${err.message}`);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="p-6 space-y-6">
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div>
          <div className="flex items-center space-x-2">
            <h1 className="text-xl font-bold text-white tracking-tight">Foreign Exchange (FX) & Exposure Workspace</h1>
            <span className="px-2 py-0.5 rounded text-[10px] font-mono bg-amber-500/10 text-amber-400 border border-amber-500/30 font-bold uppercase tracking-wider">
              SIMULATED MARKET DATA
            </span>
          </div>
          <p className="text-xs font-mono text-slate-400">Live Foreign Exchange Streaming & Corporate Currency Exposure Management</p>
        </div>
      </div>

      {/* Currency Rates Ticker Grid */}
      <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
        {rates.map((rate) => (
          <div key={rate.id} className="bg-slate-900 border border-slate-800 rounded-xl p-4 flex items-center justify-between">
            <div>
              <div className="text-sm font-bold text-white font-mono">{rate.currencyPair}</div>
              <div className="text-xs text-slate-400 font-mono mt-1">
                Bid: <span className="text-slate-200">{rate.bidRate}</span> | Ask: <span className="text-slate-200">{rate.askRate}</span>
              </div>
            </div>
            <div className="text-right">
              <div className="text-base font-bold font-mono text-blue-400">{rate.midRate}</div>
              <span className={`text-[11px] font-mono font-semibold ${rate.change24h.startsWith('+') ? 'text-emerald-400' : 'text-rose-400'}`}>
                {rate.change24h}
              </span>
            </div>
          </div>
        ))}
      </div>

      {/* Book FX Deal & Net Exposure Split */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        {/* FX Execution Ticket */}
        <div className="bg-slate-900 border border-slate-800 rounded-xl p-5">
          <h2 className="text-sm font-bold text-slate-200 mb-3 flex items-center gap-2">
            <RefreshCw className="w-4 h-4 text-blue-400" />
            <span>Book FX Trade Ticket (Spot)</span>
          </h2>

          {bookingMsg && (
            <div className="mb-4 p-3 bg-emerald-500/10 border border-emerald-500/30 rounded-lg text-emerald-300 text-xs font-mono">
              {bookingMsg}
            </div>
          )}

          <form onSubmit={handleBookDeal} className="space-y-4 text-xs">
            <div className="grid grid-cols-2 gap-3">
              <div>
                <label className="block text-slate-400 mb-1">Buy Currency</label>
                <select
                  className="w-full bg-slate-950 border border-slate-800 rounded-lg p-2 text-slate-200 font-mono"
                  value={buyCurrency}
                  onChange={(e) => setBuyCurrency(e.target.value)}
                >
                  <option value="USD">USD</option>
                  <option value="EUR">EUR</option>
                  <option value="SGD">SGD</option>
                </select>
              </div>

              <div>
                <label className="block text-slate-400 mb-1">Sell Currency</label>
                <select
                  className="w-full bg-slate-950 border border-slate-800 rounded-lg p-2 text-slate-200 font-mono"
                  value={sellCurrency}
                  onChange={(e) => setSellCurrency(e.target.value)}
                >
                  <option value="VND">VND</option>
                </select>
              </div>
            </div>

            <div>
              <label className="block text-slate-400 mb-1">Buy Amount ({buyCurrency})</label>
              <input
                type="number"
                className="w-full bg-slate-950 border border-slate-800 rounded-lg p-2 text-slate-200 font-mono"
                value={buyAmount}
                onChange={(e) => setBuyAmount(e.target.value)}
              />
            </div>

            <div className="p-3 bg-slate-950 rounded-lg border border-slate-800/80 font-mono text-[11px] space-y-1">
              <div className="flex justify-between text-slate-400">
                <span>Execution Rate:</span>
                <span className="text-blue-400 font-bold">25,450.00 VND/USD</span>
              </div>
              <div className="flex justify-between text-slate-400">
                <span>Estimated Equivalent:</span>
                <span className="text-white font-bold">{(parseFloat(buyAmount || '0') * 25450).toLocaleString()} VND</span>
              </div>
            </div>

            <button
              type="submit"
              disabled={loading}
              className="w-full bg-blue-600 hover:bg-blue-500 text-white font-semibold py-2.5 rounded-lg text-xs transition shadow-lg shadow-blue-600/20"
            >
              {loading ? 'Booking Trade...' : 'Confirm & Book FX Trade'}
            </button>
          </form>
        </div>

        {/* Currency Exposure & Hedged Ratio */}
        <div className="bg-slate-900 border border-slate-800 rounded-xl p-5 flex flex-col justify-between">
          <div>
            <h2 className="text-sm font-bold text-slate-200 mb-3 flex items-center gap-2">
              <TrendingUp className="w-4 h-4 text-emerald-400" />
              <span>Consolidated FX Net Exposure</span>
            </h2>

            <div className="space-y-3 font-mono text-xs">
              <div className="p-3 bg-slate-950 rounded-lg border border-slate-800 flex justify-between items-center">
                <span className="text-slate-400">USD Net Exposure</span>
                <span className="text-white font-bold">$1,250,000.00 USD</span>
              </div>
              <div className="p-3 bg-slate-950 rounded-lg border border-slate-800 flex justify-between items-center">
                <span className="text-slate-400">EUR Net Exposure</span>
                <span className="text-white font-bold">€450,000.00 EUR</span>
              </div>
              <div className="p-3 bg-slate-950 rounded-lg border border-slate-800 flex justify-between items-center">
                <span className="text-slate-400">Hedged Ratio</span>
                <span className="text-emerald-400 font-bold">{exposures?.HEDGED_PERCENTAGE || '65.5%'}</span>
              </div>
            </div>
          </div>

          <div className="pt-4 border-t border-slate-800 text-[11px] font-mono text-slate-400">
            Treasury Guidance: 34.5% unhedged USD position subject to market volatility.
          </div>
        </div>
      </div>
    </div>
  );
};
