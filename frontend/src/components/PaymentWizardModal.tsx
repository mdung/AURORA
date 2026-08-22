import React, { useState } from 'react';
import { Send, ArrowRight, ArrowLeft, CheckCircle2, ShieldCheck, DollarSign } from 'lucide-react';
import { api } from '../services/api';

interface PaymentWizardModalProps {
  isOpen: boolean;
  onClose: () => void;
  onSuccess: () => void;
}

export const PaymentWizardModal: React.FC<PaymentWizardModalProps> = ({ isOpen, onClose, onSuccess }) => {
  const [step, setStep] = useState(1);
  const [paymentType, setPaymentType] = useState('DOMESTIC');
  const [sourceAccount, setSourceAccount] = useState('VN00100188');
  const [beneficiaryName, setBeneficiaryName] = useState('Siemens Industrial AG');
  const [beneficiaryAccount, setBeneficiaryAccount] = useState('DE89370400440532013000');
  const [amount, setAmount] = useState('3000000000');
  const [currency, setCurrency] = useState('VND');
  const [purpose, setPurpose] = useState('Strategic Equipment Supply Contract Invoice');
  const [schedule, setSchedule] = useState('IMMEDIATE');
  const [otp, setOtp] = useState('123456');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  if (!isOpen) return null;

  const handleFinish = async () => {
    setLoading(true);
    setError('');
    try {
      await api.createPayment({
        paymentType: paymentType as any,
        sourceAccountNumber: sourceAccount,
        beneficiaryName,
        beneficiaryAccountNumber: beneficiaryAccount,
        amount: parseFloat(amount),
        currency: currency as any,
        paymentPurpose: purpose,
      });
      onSuccess();
      onClose();
    } catch (err: any) {
      setError(err.message || 'Payment submission failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="fixed inset-0 bg-slate-950/80 backdrop-blur-sm z-50 flex items-center justify-center p-4">
      <div className="bg-slate-900 border border-slate-800 w-full max-w-xl rounded-xl shadow-2xl overflow-hidden flex flex-col max-h-[90vh]">
        {/* Wizard Header */}
        <div className="p-4 border-b border-slate-800 flex items-center justify-between">
          <div>
            <h2 className="text-sm font-bold text-white">8-Step Multi-Stage Payment Wizard</h2>
            <p className="text-[10px] font-mono text-blue-400">Step {step} of 8 — {
              step === 1 ? 'Select Payment Type' :
              step === 2 ? 'Select Source Account' :
              step === 3 ? 'Choose Beneficiary' :
              step === 4 ? 'Enter Amount & Currency' :
              step === 5 ? 'Payment Details & Remittance' :
              step === 6 ? 'Schedule Execution' :
              step === 7 ? 'Review Summary & Fee Breakdown' : 'MFA Step-Up Security Verification'
            }</p>
          </div>
          <button onClick={onClose} className="text-slate-400 hover:text-white text-xs font-mono">Esc [X]</button>
        </div>

        {/* Wizard Content Body */}
        <div className="p-6 flex-1 overflow-y-auto space-y-4 text-xs font-mono">
          {error && <div className="p-3 bg-rose-500/10 border border-rose-500/30 text-rose-400 rounded">{error}</div>}

          {step === 1 && (
            <div className="space-y-2">
              <label className="text-slate-300 font-bold block mb-2 font-sans">Select Payment Type:</label>
              {['DOMESTIC', 'INTERNAL', 'SWIFT', 'PAYROLL'].map((t) => (
                <button
                  key={t}
                  onClick={() => setPaymentType(t)}
                  className={`w-full p-3 rounded-lg border text-left flex justify-between items-center ${paymentType === t ? 'bg-blue-600/20 border-blue-500 text-blue-300 font-bold' : 'bg-slate-950 border-slate-800 text-slate-400'}`}
                >
                  <span>{t} Transfer</span>
                  {paymentType === t && <CheckCircle2 className="w-4 h-4 text-blue-400" />}
                </button>
              ))}
            </div>
          )}

          {step === 2 && (
            <div className="space-y-2">
              <label className="text-slate-300 font-bold block mb-2 font-sans">Source Account Selection:</label>
              <input type="text" className="w-full bg-slate-950 border border-slate-800 rounded p-2.5 text-white" value={sourceAccount} onChange={(e) => setSourceAccount(e.target.value)} />
              <p className="text-[10px] text-slate-500">Available Balance: 125,450,000,000 VND</p>
            </div>
          )}

          {step === 3 && (
            <div className="space-y-3">
              <div>
                <label className="block text-slate-400 mb-1 font-sans">Beneficiary Name</label>
                <input type="text" className="w-full bg-slate-950 border border-slate-800 rounded p-2 text-white" value={beneficiaryName} onChange={(e) => setBeneficiaryName(e.target.value)} />
              </div>
              <div>
                <label className="block text-slate-400 mb-1 font-sans">Beneficiary IBAN / Account Number</label>
                <input type="text" className="w-full bg-slate-950 border border-slate-800 rounded p-2 text-white font-mono" value={beneficiaryAccount} onChange={(e) => setBeneficiaryAccount(e.target.value)} />
              </div>
            </div>
          )}

          {step === 4 && (
            <div className="space-y-3">
              <div>
                <label className="block text-slate-400 mb-1 font-sans">Transfer Amount ({currency})</label>
                <input type="number" className="w-full bg-slate-950 border border-slate-800 rounded p-2 text-white text-base font-bold font-mono" value={amount} onChange={(e) => setAmount(e.target.value)} />
              </div>
            </div>
          )}

          {step === 5 && (
            <div>
              <label className="block text-slate-400 mb-1 font-sans">Remittance Purpose & Invoice Reference</label>
              <textarea className="w-full bg-slate-950 border border-slate-800 rounded p-2 text-white" rows={3} value={purpose} onChange={(e) => setPurpose(e.target.value)} />
            </div>
          )}

          {step === 6 && (
            <div className="space-y-2">
              <label className="block text-slate-400 mb-1 font-sans">Execution Schedule</label>
              <select className="w-full bg-slate-950 border border-slate-800 rounded p-2 text-white" value={schedule} onChange={(e) => setSchedule(e.target.value)}>
                <option value="IMMEDIATE">Immediate Execution</option>
                <option value="SCHEDULED">Scheduled Future Date</option>
              </select>
            </div>
          )}

          {step === 7 && (
            <div className="p-4 bg-slate-950 border border-slate-800 rounded-lg space-y-2">
              <div className="text-blue-400 font-bold">Review Payment Summary</div>
              <div className="flex justify-between text-slate-300"><span>Type:</span><span>{paymentType}</span></div>
              <div className="flex justify-between text-slate-300"><span>Source Account:</span><span>{sourceAccount}</span></div>
              <div className="flex justify-between text-slate-300"><span>Beneficiary:</span><span>{beneficiaryName}</span></div>
              <div className="flex justify-between text-white font-bold text-sm pt-2 border-t border-slate-800"><span>Total Amount:</span><span>{parseFloat(amount).toLocaleString()} {currency}</span></div>
            </div>
          )}

          {step === 8 && (
            <div className="space-y-3">
              <div className="p-3 bg-amber-500/10 border border-amber-500/30 text-amber-400 rounded text-[11px]">
                High-Value Transaction: Enter your 6-digit TOTP / Email OTP for Step-Up Verification.
              </div>
              <input type="text" placeholder="123456" className="w-full bg-slate-950 border border-slate-800 rounded p-2 text-white text-center font-bold text-lg tracking-widest" value={otp} onChange={(e) => setOtp(e.target.value)} />
            </div>
          )}
        </div>

        {/* Wizard Footer Controls */}
        <div className="p-4 border-t border-slate-800 flex justify-between items-center">
          <button
            disabled={step === 1}
            onClick={() => setStep(step - 1)}
            className="px-3 py-1.5 bg-slate-800 hover:bg-slate-700 text-slate-300 rounded text-xs disabled:opacity-50"
          >
            Back
          </button>

          {step < 8 ? (
            <button
              onClick={() => setStep(step + 1)}
              className="px-4 py-1.5 bg-blue-600 hover:bg-blue-500 text-white rounded text-xs font-semibold flex items-center space-x-1"
            >
              <span>Next Step</span>
              <ArrowRight className="w-3.5 h-3.5" />
            </button>
          ) : (
            <button
              onClick={handleFinish}
              disabled={loading}
              className="px-4 py-1.5 bg-emerald-600 hover:bg-emerald-500 text-white rounded text-xs font-semibold flex items-center space-x-1 shadow"
            >
              <ShieldCheck className="w-3.5 h-3.5" />
              <span>{loading ? 'Executing...' : 'Authorize & Submit Payment'}</span>
            </button>
          )}
        </div>
      </div>
    </div>
  );
};
