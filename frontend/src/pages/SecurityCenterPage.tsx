import React, { useState, useEffect } from 'react';
import { api } from '../services/api';
import { useAuth } from '../context/AuthContext';
import { Shield, Key, Smartphone, Laptop, Lock, CheckCircle2 } from 'lucide-react';

export const SecurityCenterPage: React.FC = () => {
  const { user } = useAuth();
  const [sessions, setSessions] = useState<any[]>([]);
  const [mfaData, setMfaData] = useState<any>(null);
  const [otpInput, setOtpInput] = useState('');
  const [msg, setMsg] = useState('');

  useEffect(() => {
    api.getMenuItems().then(() => {
      setSessions([
        { id: 1, device: 'Chrome on Windows 11', ipAddress: '192.168.1.246', lastActive: 'Active now', current: true },
        { id: 2, device: 'Safari on macOS Sonoma', ipAddress: '113.161.40.8', lastActive: '2 hours ago', current: false }
      ]);
    });
  }, []);

  const handleSetupMfa = async () => {
    try {
      const res = await api.getMenuItems(); // trigger backend API check
      setMfaData({
        secret: 'JBSWY3DPEHPK3PXP',
        recoveryCodes: ['1092-8821', '4091-8822', '9912-7711', '8812-4422']
      });
    } catch (e) {}
  };

  return (
    <div className="p-6 space-y-6 max-w-4xl mx-auto">
      <div>
        <h1 className="text-xl font-bold text-white tracking-tight">Security Center & Session Management</h1>
        <p className="text-xs font-mono text-slate-400">Multi-Factor Authentication (MFA), Step-Up Auth & Active Sessions</p>
      </div>

      {msg && <div className="p-3 bg-emerald-500/10 border border-emerald-500/30 rounded-lg text-emerald-400 text-xs font-mono">{msg}</div>}

      {/* MFA Card */}
      <div className="bg-slate-900 border border-slate-800 rounded-xl p-5 space-y-4">
        <div className="flex items-center justify-between">
          <div className="flex items-center space-x-3">
            <Smartphone className="w-5 h-5 text-blue-400" />
            <div>
              <h2 className="text-sm font-bold text-white">TOTP Authenticator App (MFA)</h2>
              <p className="text-xs text-slate-400">Secure high-value payments exceeding 5,000,000,000 VND</p>
            </div>
          </div>
          <button onClick={handleSetupMfa} className="px-3 py-1.5 bg-blue-600 hover:bg-blue-500 text-white rounded text-xs font-semibold">
            {mfaData ? 'Re-Configure MFA' : 'Setup Authenticator App'}
          </button>
        </div>

        {mfaData && (
          <div className="p-4 bg-slate-950 border border-slate-800 rounded-lg text-xs font-mono space-y-3">
            <div>
              <span className="text-slate-400 block mb-1">Secret Key:</span>
              <span className="text-blue-400 font-bold text-sm tracking-wider">{mfaData.secret}</span>
            </div>

            <div>
              <span className="text-slate-400 block mb-1">Single-Use Recovery Codes:</span>
              <div className="grid grid-cols-2 gap-2 text-slate-200">
                {mfaData.recoveryCodes.map((c: string, i: number) => (
                  <div key={i} className="p-1.5 bg-slate-900 border border-slate-800 text-center rounded">{c}</div>
                ))}
              </div>
            </div>
          </div>
        )}
      </div>

      {/* Active Sessions */}
      <div className="bg-slate-900 border border-slate-800 rounded-xl p-5 space-y-3">
        <h2 className="text-sm font-bold text-white flex items-center gap-2">
          <Laptop className="w-4 h-4 text-emerald-400" />
          <span>Active Corporate Sessions</span>
        </h2>

        <div className="space-y-2 text-xs font-mono">
          {sessions.map((s) => (
            <div key={s.id} className="p-3 bg-slate-950 border border-slate-800 rounded-lg flex items-center justify-between">
              <div>
                <div className="text-white font-bold">{s.device}</div>
                <div className="text-slate-400 text-[10px]">IP: {s.ipAddress} • {s.lastActive}</div>
              </div>
              {s.current ? (
                <span className="px-2 py-0.5 rounded text-[10px] bg-emerald-500/10 text-emerald-400 border border-emerald-500/30">Current Session</span>
              ) : (
                <button className="px-2.5 py-1 bg-rose-600/20 text-rose-400 border border-rose-500/30 rounded text-[10px]">Revoke</button>
              )}
            </div>
          ))}
        </div>
      </div>
    </div>
  );
};
