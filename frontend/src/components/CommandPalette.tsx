import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { Search, X, Wallet, Send, FileText, ArrowRight } from 'lucide-react';

interface CommandPaletteProps {
  isOpen: boolean;
  onClose: () => void;
}

export const CommandPalette: React.FC<CommandPaletteProps> = ({ isOpen, onClose }) => {
  const [query, setQuery] = useState('');
  const navigate = useNavigate();

  useEffect(() => {
    const handleKeyDown = (e: KeyboardEvent) => {
      if ((e.ctrlKey || e.metaKey) && e.key === 'k') {
        e.preventDefault();
        if (isOpen) onClose();
        else onClose(); // parent handles toggle
      }
      if (e.key === 'Escape') onClose();
    };
    window.addEventListener('keydown', handleKeyDown);
    return () => window.removeEventListener('keydown', handleKeyDown);
  }, [isOpen, onClose]);

  if (!isOpen) return null;

  const quickActions = [
    { label: 'View Accounts Portfolio', route: '/accounts', type: 'Account', icon: <Wallet className="w-4 h-4 text-blue-400" /> },
    { label: 'Initiate New Payment (PAY-2026)', route: '/payments', type: 'Payment', icon: <Send className="w-4 h-4 text-emerald-400" /> },
    { label: 'Check Approval Inbox', route: '/approvals', type: 'Approval', icon: <FileText className="w-4 h-4 text-purple-400" /> },
    { label: 'Open Treasury Cockpit', route: '/treasury', type: 'Treasury', icon: <ArrowRight className="w-4 h-4 text-cyan-400" /> },
  ];

  const filtered = quickActions.filter(a => a.label.toLowerCase().includes(query.toLowerCase()));

  return (
    <div className="fixed inset-0 bg-slate-950/80 backdrop-blur-sm z-50 flex items-start justify-center pt-24">
      <div className="bg-slate-900 border border-slate-700 w-full max-w-xl rounded-xl shadow-2xl overflow-hidden">
        <div className="p-3 border-b border-slate-800 flex items-center justify-between">
          <div className="flex items-center space-x-2 flex-1">
            <Search className="w-4 h-4 text-slate-400" />
            <input
              type="text"
              autoFocus
              placeholder="Search accounts, payments, reference keys (e.g. PAY-2026, VN00100)..."
              className="bg-transparent text-sm text-slate-100 placeholder-slate-500 focus:outline-none w-full"
              value={query}
              onChange={(e) => setQuery(e.target.value)}
            />
          </div>
          <button onClick={onClose} className="text-slate-400 hover:text-slate-200">
            <X className="w-4 h-4" />
          </button>
        </div>

        <div className="p-2 max-h-72 overflow-y-auto space-y-1">
          {filtered.map((action, idx) => (
            <button
              key={idx}
              onClick={() => {
                navigate(action.route);
                onClose();
              }}
              className="w-full px-3 py-2 text-xs rounded-lg hover:bg-slate-800 flex items-center justify-between transition text-slate-300 hover:text-white"
            >
              <div className="flex items-center space-x-3">
                {action.icon}
                <span>{action.label}</span>
              </div>
              <span className="font-mono text-[10px] text-slate-500 uppercase">{action.type}</span>
            </button>
          ))}
        </div>
      </div>
    </div>
  );
};
