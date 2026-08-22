import React, { useState, useEffect } from 'react';
import { api } from '../services/api';
import { ApprovalRequest } from '../types';
import { CheckCircle, XCircle, Clock, ShieldAlert, FileText, AlertTriangle } from 'lucide-react';

export const Approvals: React.FC = () => {
  const [approvals, setApprovals] = useState<ApprovalRequest[]>([]);
  const [comments, setComments] = useState('');
  const [selectedId, setSelectedId] = useState<number | null>(null);
  const [msg, setMsg] = useState<{ type: 'success' | 'error'; text: string } | null>(null);
  const [loading, setLoading] = useState(false);

  const loadApprovals = () => {
    api.getApprovals().then(setApprovals).catch(() => {});
  };

  useEffect(() => {
    loadApprovals();
  }, []);

  const handleApprove = async (id: number) => {
    setLoading(true);
    setMsg(null);
    try {
      await api.approveRequest(id, comments || 'Approved by Finance Director');
      setMsg({ type: 'success', text: 'Transaction approved successfully! Ledger & balance updated.' });
      loadApprovals();
    } catch (err: any) {
      setMsg({ type: 'error', text: err.message || 'Approval failed' });
    } finally {
      setLoading(false);
    }
  };

  const handleReject = async (id: number) => {
    setLoading(true);
    setMsg(null);
    try {
      await api.rejectRequest(id, comments || 'Rejected by Finance Director');
      setMsg({ type: 'success', text: 'Transaction rejected successfully.' });
      loadApprovals();
    } catch (err: any) {
      setMsg({ type: 'error', text: err.message || 'Rejection failed' });
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="p-6 space-y-6">
      <div>
        <h1 className="text-xl font-bold text-white tracking-tight">Approval Center</h1>
        <p className="text-xs font-mono text-slate-400">Maker-Checker-Approver Workflow Inbox & Segregation of Duties Enforcement</p>
      </div>

      {msg && (
        <div className={`p-4 border rounded-lg text-xs font-mono flex items-center space-x-2 ${
          msg.type === 'success' ? 'bg-emerald-500/10 border-emerald-500/30 text-emerald-400' : 'bg-rose-500/10 border-rose-500/30 text-rose-400'
        }`}>
          {msg.type === 'error' ? <AlertTriangle className="w-4 h-4" /> : <CheckCircle className="w-4 h-4" />}
          <span>{msg.text}</span>
        </div>
      )}

      <div className="bg-slate-900 border border-slate-800 rounded-xl overflow-hidden shadow-xl">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs">
            <thead className="bg-slate-950 text-slate-400 font-mono text-[11px] uppercase tracking-wider border-b border-slate-800">
              <tr>
                <th className="p-3.5">Reference & Type</th>
                <th className="p-3.5">Requester (Maker)</th>
                <th className="p-3.5 text-right">Amount</th>
                <th className="p-3.5">Required Role</th>
                <th className="p-3.5 text-center">Status</th>
                <th className="p-3.5 text-center">Decision Actions</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/60 text-slate-200 font-mono">
              {approvals.map((req) => (
                <tr key={req.id} className="hover:bg-slate-800/40 transition">
                  <td className="p-3.5">
                    <div className="font-bold text-blue-400">{req.targetReference}</div>
                    <div className="text-[10px] text-slate-500">{req.requestType}</div>
                  </td>
                  <td className="p-3.5 font-sans font-medium text-slate-200">{req.requesterName}</td>
                  <td className="p-3.5 text-right font-bold text-white">{req.amount.toLocaleString()} {req.currency}</td>
                  <td className="p-3.5 text-amber-400 text-[11px] font-semibold">{req.requiredRole}</td>
                  <td className="p-3.5 text-center">
                    <span className={`px-2 py-0.5 rounded text-[10px] font-semibold ${
                      req.status === 'PENDING' ? 'bg-amber-500/10 text-amber-400 border border-amber-500/30' :
                      req.status === 'APPROVED' ? 'bg-emerald-500/10 text-emerald-400 border border-emerald-500/30' :
                      'bg-rose-500/10 text-rose-400 border border-rose-500/30'
                    }`}>
                      {req.status}
                    </span>
                  </td>
                  <td className="p-3.5 text-center">
                    {req.status === 'PENDING' ? (
                      <div className="flex items-center justify-center space-x-2">
                        <button
                          disabled={loading}
                          onClick={() => handleApprove(req.id)}
                          className="px-3 py-1 bg-emerald-600 hover:bg-emerald-500 text-white font-semibold rounded text-[11px] transition shadow"
                        >
                          Approve
                        </button>
                        <button
                          disabled={loading}
                          onClick={() => handleReject(req.id)}
                          className="px-3 py-1 bg-rose-600 hover:bg-rose-500 text-white font-semibold rounded text-[11px] transition shadow"
                        >
                          Reject
                        </button>
                      </div>
                    ) : (
                      <span className="text-slate-500 text-[11px]">Completed</span>
                    )}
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
