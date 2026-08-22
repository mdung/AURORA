import React from 'react';
import { useParams, Link } from 'react-router-dom';
import { ArrowLeft, CheckCircle2, Clock, FileText, Download, ShieldCheck, UserCheck } from 'lucide-react';

export const PaymentDetailPage = () => {
  const { id } = useParams<{ id: string }>();

  const payment = {
    paymentReference: id || 'PAY-2026-000001',
    amount: '12,500,000.00',
    currency: 'VND',
    sourceAccount: 'VN00100188 (Master Operating VND Account)',
    beneficiaryName: 'Siemens Industrial AG',
    beneficiaryAccount: 'BEN-ACC-1001 (Correspondent Bank)',
    paymentType: 'DOMESTIC_ACH',
    status: 'COMPLETED',
    maker: 'Dung Nguyen (Senior Accountant)',
    checker: 'Lan Tran (VP Corporate Finance)',
    createdAt: '2026-08-22 09:15:22',
    approvedAt: '2026-08-22 09:45:10',
    purpose: 'Commercial Vendor Invoice Settlement #8001'
  };

  return (
    <div className="p-8 space-y-6">
      <div className="flex items-center justify-between">
        <div className="flex items-center gap-4">
          <Link to="/payments" className="p-2 bg-slate-900 border border-slate-800 hover:bg-slate-800 rounded-xl text-slate-400 hover:text-slate-100 transition-all">
            <ArrowLeft className="w-5 h-5" />
          </Link>
          <div>
            <div className="flex items-center gap-3">
              <h1 className="text-2xl font-bold tracking-tight">{payment.paymentReference}</h1>
              <span className="px-2.5 py-1 text-xs font-semibold bg-emerald-500/10 text-emerald-400 border border-emerald-500/20 rounded-full">
                {payment.status}
              </span>
            </div>
            <p className="text-xs text-slate-400 mt-1">Submitted by {payment.maker}</p>
          </div>
        </div>

        <button className="flex items-center gap-2 bg-slate-900 border border-slate-800 hover:bg-slate-800 text-slate-200 px-4 py-2.5 rounded-xl text-xs font-semibold transition-all">
          <Download className="w-4 h-4 text-blue-400" /> Export Advice Notice (PDF)
        </button>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
        <div className="md:col-span-2 bg-slate-900/60 border border-slate-800 rounded-2xl p-6 space-y-6">
          <h3 className="text-sm font-bold uppercase tracking-wider text-slate-400">Payment Breakdown</h3>
          <div className="grid grid-cols-2 gap-6 text-xs">
            <div>
              <span className="text-slate-500">Transfer Amount:</span>
              <p className="text-xl font-bold font-mono text-emerald-400 mt-1">{payment.amount} {payment.currency}</p>
            </div>
            <div>
              <span className="text-slate-500">Payment Routing Type:</span>
              <p className="font-mono text-slate-200 font-bold mt-1">{payment.paymentType}</p>
            </div>
            <div>
              <span className="text-slate-500">Source Account:</span>
              <p className="text-slate-200 font-medium mt-1">{payment.sourceAccount}</p>
            </div>
            <div>
              <span className="text-slate-500">Beneficiary Target:</span>
              <p className="text-slate-200 font-medium mt-1">{payment.beneficiaryName} ({payment.beneficiaryAccount})</p>
            </div>
            <div className="col-span-2">
              <span className="text-slate-500">Payment Purpose / Reference:</span>
              <p className="text-slate-200 font-medium mt-1">{payment.purpose}</p>
            </div>
          </div>
        </div>

        {/* Audit Workflow Timeline */}
        <div className="bg-slate-900/60 border border-slate-800 rounded-2xl p-6 space-y-4">
          <h3 className="text-sm font-bold uppercase tracking-wider text-slate-400">Approval Workflow Audit Log</h3>
          <div className="space-y-4 text-xs">
            <div className="flex gap-3">
              <div className="p-2 bg-blue-500/10 text-blue-400 rounded-lg h-fit">
                <FileText className="w-4 h-4" />
              </div>
              <div>
                <p className="font-bold text-slate-200">Created by Maker</p>
                <p className="text-slate-400 text-[11px]">{payment.maker}</p>
                <p className="text-slate-500 text-[10px]">{payment.createdAt}</p>
              </div>
            </div>

            <div className="flex gap-3">
              <div className="p-2 bg-emerald-500/10 text-emerald-400 rounded-lg h-fit">
                <UserCheck className="w-4 h-4" />
              </div>
              <div>
                <p className="font-bold text-slate-200">Approved by Checker</p>
                <p className="text-slate-400 text-[11px]">{payment.checker}</p>
                <p className="text-slate-500 text-[10px]">{payment.approvedAt}</p>
              </div>
            </div>

            <div className="flex gap-3">
              <div className="p-2 bg-emerald-500/10 text-emerald-400 rounded-lg h-fit">
                <CheckCircle2 className="w-4 h-4" />
              </div>
              <div>
                <p className="font-bold text-slate-200">Settled via Clearing House</p>
                <p className="text-slate-400 text-[11px]">Core Clearing Adapter</p>
                <p className="text-slate-500 text-[10px]">{payment.approvedAt}</p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};
