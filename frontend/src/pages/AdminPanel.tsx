import React, { useState, useEffect } from 'react';
import { api } from '../services/api';
import { Settings, Shield, ToggleLeft, ToggleRight, FileText } from 'lucide-react';

export const AdminPanel: React.FC = () => {
  const [flags, setFlags] = useState<any[]>([]);
  const [auditLogs, setAuditLogs] = useState<any[]>([]);

  useEffect(() => {
    api.getFeatureFlags().then(setFlags).catch(() => {});
    api.getAuditLogs().then((res) => setAuditLogs(res?.content || [])).catch(() => {});
  }, []);

  return (
    <div className="p-6 space-y-6">
      <div>
        <h1 className="text-xl font-bold text-white tracking-tight">Corporate Administration & Security Center</h1>
        <p className="text-xs font-mono text-slate-400">Feature Flags, Entitlement Matrices & Immutable Audit Trail</p>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
        {/* Feature Toggles */}
        <div className="bg-slate-900 border border-slate-800 rounded-xl p-5 space-y-4">
          <h2 className="text-sm font-bold text-slate-200 flex items-center gap-2">
            <Settings className="w-4 h-4 text-blue-400" />
            <span>Feature Flags</span>
          </h2>

          <div className="space-y-3">
            {flags.map((f) => (
              <div key={f.id} className="p-3 bg-slate-950 border border-slate-800 rounded-lg text-xs space-y-1">
                <div className="flex items-center justify-between font-mono">
                  <span className="font-bold text-blue-400">{f.key}</span>
                  <span className="text-emerald-400 font-bold">ENABLED</span>
                </div>
                <div className="text-slate-400 text-[11px] font-sans">{f.description}</div>
              </div>
            ))}
          </div>
        </div>

        {/* Audit Log Table */}
        <div className="lg:col-span-2 bg-slate-900 border border-slate-800 rounded-xl overflow-hidden shadow-xl">
          <div className="p-4 bg-slate-950 border-b border-slate-800 text-xs font-mono font-bold text-slate-200 flex items-center gap-2">
            <Shield className="w-4 h-4 text-emerald-400" />
            <span>Immutable Security Audit Log</span>
          </div>

          <div className="overflow-x-auto">
            <table className="w-full text-left text-xs font-mono">
              <thead className="bg-slate-950 text-slate-400 text-[10px] uppercase border-b border-slate-800">
                <tr>
                  <th className="p-3">Timestamp</th>
                  <th className="p-3">Action</th>
                  <th className="p-3">Target Resource</th>
                  <th className="p-3">Description</th>
                </tr>
              </thead>
              <tbody className="divide-y divide-slate-800/60 text-slate-300">
                {auditLogs.map((log) => (
                  <tr key={log.id} className="hover:bg-slate-800/40">
                    <td className="p-3 text-slate-500 text-[10px]">{new Date(log.timestamp).toLocaleString()}</td>
                    <td className="p-3 font-bold text-blue-400">{log.action}</td>
                    <td className="p-3 text-slate-400">{log.resourceType}:{log.resourceId}</td>
                    <td className="p-3 font-sans text-slate-200 text-[11px]">{log.description}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>
  );
};
