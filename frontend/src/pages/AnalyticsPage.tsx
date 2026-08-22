import React from 'react';
import { BarChart3, TrendingUp, PieChart, ArrowUpRight, DollarSign } from 'lucide-react';
import { AreaChart, Area, XAxis, YAxis, Tooltip, ResponsiveContainer } from 'recharts';

export const AnalyticsPage = () => {
  const chartData = [
    { month: 'Jan', inflows: 450, outflows: 320 },
    { month: 'Feb', inflows: 520, outflows: 410 },
    { month: 'Mar', inflows: 610, outflows: 480 },
    { month: 'Apr', inflows: 580, outflows: 430 },
    { month: 'May', inflows: 720, outflows: 510 },
    { month: 'Jun', inflows: 850, outflows: 590 }
  ];

  return (
    <div className="p-8 space-y-6">
      <div>
        <h1 className="text-2xl font-bold tracking-tight">Executive Treasury Analytics</h1>
        <p className="text-xs text-slate-400 mt-1">Group Cash Velocity, Inflow/Outflow Trends & Working Capital Metrics</p>
      </div>

      <div className="bg-slate-900/60 border border-slate-800 rounded-2xl p-6 space-y-4">
        <h3 className="text-sm font-bold uppercase tracking-wider text-slate-400">Cash Flow Movement (Past 6 Months)</h3>
        <div className="h-72 w-full">
          <ResponsiveContainer width="100%" height="100%">
            <AreaChart data={chartData}>
              <XAxis dataKey="month" stroke="#64748b" fontSize={12} />
              <YAxis stroke="#64748b" fontSize={12} />
              <Tooltip contentStyle={{ backgroundColor: '#0f172a', borderColor: '#1e293b', borderRadius: '12px' }} />
              <Area type="monotone" dataKey="inflows" stroke="#10b981" fill="#10b98120" name="Inflows (Billion VND)" />
              <Area type="monotone" dataKey="outflows" stroke="#f43f5e" fill="#f43f5e20" name="Outflows (Billion VND)" />
            </AreaChart>
          </ResponsiveContainer>
        </div>
      </div>
    </div>
  );
};
