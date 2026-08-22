import React, { useState, useEffect } from 'react';
import { api } from '../services/api';
import { Payment } from '../types';
import { Send, Plus, FileSpreadsheet, CheckCircle, Clock, XCircle } from 'lucide-react';
import { PaymentWizardModal } from '../components/PaymentWizardModal';
import { BulkPaymentModal } from '../components/BulkPaymentModal';

export const Payments: React.FC = () => {
  const [payments, setPayments] = useState<Payment[]>([]);
  const [showWizard, setShowWizard] = useState(false);
  const [showBulkModal, setShowBulkModal] = useState(false);

  const loadData = () => {
    api.getPayments().then(setPayments).catch(() => {});
  };

  useEffect(() => {
    loadData();
  }, []);

  const getStatusBadge = (status: string) => {
    if (status === 'COMPLETED') return <span className="px-2 py-0.5 rounded text-[10px] bg-emerald-500/10 text-emerald-400 border border-emerald-500/30 font-semibold">COMPLETED</span>;
    if (status === 'PENDING_APPROVAL') return <span className="px-2 py-0.5 rounded text-[10px] bg-amber-500/10 text-amber-400 border border-amber-500/30 font-semibold">PENDING APPROVAL</span>;
    if (status === 'REJECTED') return <span className="px-2 py-0.5 rounded text-[10px] bg-rose-500/10 text-rose-400 border border-rose-500/30 font-semibold">REJECTED</span>;
    return <span className="px-2 py-0.5 rounded text-[10px] bg-slate-800 text-slate-400 border border-slate-700">{status}</span>;
  };

  return (
    <div className="p-6 space-y-6">
      <div className="flex flex-col md:flex-row md:items-center justify-between gap-4">
        <div>
          <h1 className="text-xl font-bold text-white tracking-tight">Payment Hub & Execution Engine</h1>
          <p className="text-xs font-mono text-slate-400">Initiate Single Transfers via 8-Step Wizard or Upload Bulk CSV Batches</p>
        </div>

        <div className="flex items-center space-x-3">
          <button
            onClick={() => setShowBulkModal(true)}
            className="px-3.5 py-2 bg-slate-800 hover:bg-slate-700 text-slate-200 border border-slate-700 rounded-lg text-xs font-semibold flex items-center space-x-2 transition"
          >
            <FileSpreadsheet className="w-4 h-4 text-emerald-400" />
            <span>Bulk CSV Batch Upload</span>
          </button>
          <button
            onClick={() => setShowWizard(true)}
            className="px-4 py-2 bg-blue-600 hover:bg-blue-500 text-white rounded-lg text-xs font-semibold flex items-center space-x-2 transition shadow-lg shadow-blue-600/20"
          >
            <Plus className="w-4 h-4" />
            <span>8-Step Payment Wizard</span>
          </button>
        </div>
      </div>

      {/* Payment Table */}
      <div className="bg-slate-900 border border-slate-800 rounded-xl overflow-hidden shadow-xl">
        <div className="overflow-x-auto">
          <table className="w-full text-left text-xs">
            <thead className="bg-slate-950 text-slate-400 font-mono text-[11px] uppercase tracking-wider border-b border-slate-800">
              <tr>
                <th className="p-3.5">Payment Reference</th>
                <th className="p-3.5">Source Account</th>
                <th className="p-3.5">Beneficiary Name & Account</th>
                <th className="p-3.5 text-right">Amount</th>
                <th className="p-3.5">Purpose</th>
                <th className="p-3.5 text-center">Status</th>
                <th className="p-3.5">Created Date</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/60 text-slate-200 font-mono">
              {payments.map((p) => (
                <tr key={p.id} className="hover:bg-slate-800/40 transition">
                  <td className="p-3.5 font-bold text-blue-400">{p.paymentReference}</td>
                  <td className="p-3.5 text-slate-300">{p.sourceAccountNumber}</td>
                  <td className="p-3.5">
                    <div className="font-sans font-medium text-slate-200">{p.beneficiaryName}</div>
                    <div className="text-[10px] text-slate-500">{p.beneficiaryAccountNumber}</div>
                  </td>
                  <td className="p-3.5 text-right font-bold">{p.amount.toLocaleString()} {p.currency}</td>
                  <td className="p-3.5 font-sans text-slate-300 text-[11px] max-w-xs truncate">{p.paymentPurpose}</td>
                  <td className="p-3.5 text-center">{getStatusBadge(p.status)}</td>
                  <td className="p-3.5 text-slate-400 text-[11px]">{new Date(p.createdAt).toLocaleDateString()}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      <PaymentWizardModal isOpen={showWizard} onClose={() => setShowWizard(false)} onSuccess={loadData} />
      <BulkPaymentModal isOpen={showBulkModal} onClose={() => setShowBulkModal(false)} onSuccess={loadData} />
    </div>
  );
};
