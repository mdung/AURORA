import React, { useState } from 'react';
import { api } from '../services/api';
import { Bot, Send, User as UserIcon, Sparkles, ShieldCheck } from 'lucide-react';

interface ChatMessage {
  sender: 'user' | 'assistant';
  text: string;
}

export const AiAssistant: React.FC = () => {
  const [messages, setMessages] = useState<ChatMessage[]>([
    {
      sender: 'assistant',
      text: 'Hello! I am Aurora Assistant, your corporate financial intelligence provider. You can ask me about consolidated USD cash positions, pending payment approvals, low balance alerts, or unhedged FX exposures.',
    },
  ]);
  const [prompt, setPrompt] = useState('');
  const [loading, setLoading] = useState(false);

  const handleSend = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!prompt.trim() || loading) return;

    const userText = prompt;
    setPrompt('');
    setMessages((prev) => [...prev, { sender: 'user', text: userText }]);
    setLoading(true);

    try {
      const res = await api.chatAssistant(userText);
      setMessages((prev) => [...prev, { sender: 'assistant', text: res.response }]);
    } catch (err: any) {
      setMessages((prev) => [...prev, { sender: 'assistant', text: 'Error connecting to Aurora AI Assistant.' }]);
    } finally {
      setLoading(false);
    }
  };

  const setQuickPrompt = (q: string) => {
    setPrompt(q);
  };

  return (
    <div className="p-6 space-y-6 max-w-4xl mx-auto">
      <div>
        <div className="flex items-center space-x-2">
          <h1 className="text-xl font-bold text-white tracking-tight">Aurora Financial Assistant</h1>
          <span className="px-2 py-0.5 rounded text-[10px] font-mono bg-blue-500/10 text-blue-400 border border-blue-500/30 font-bold uppercase">
            AI Advisory Engine
          </span>
        </div>
        <p className="text-xs font-mono text-slate-400">Natural-Language Financial Intelligence & Real-Time Treasury Ledger Analysis</p>
      </div>

      {/* Suggested Quick Questions */}
      <div className="flex flex-wrap gap-2 text-xs font-mono">
        <button
          onClick={() => setQuickPrompt('How much USD exposure do we have?')}
          className="px-3 py-1.5 bg-slate-900 hover:bg-slate-800 border border-slate-800 text-blue-300 rounded-lg transition"
        >
          USD Exposure & Hedging Status?
        </button>
        <button
          onClick={() => setQuickPrompt('Which payments require my approval?')}
          className="px-3 py-1.5 bg-slate-900 hover:bg-slate-800 border border-slate-800 text-amber-300 rounded-lg transition"
        >
          Pending Approvals Inbox?
        </button>
        <button
          onClick={() => setQuickPrompt('Which accounts have unusually low balances?')}
          className="px-3 py-1.5 bg-slate-900 hover:bg-slate-800 border border-slate-800 text-emerald-300 rounded-lg transition"
        >
          Low Balance Account Alert?
        </button>
      </div>

      {/* Chat Messages Window */}
      <div className="bg-slate-900 border border-slate-800 rounded-xl p-4 min-h-[380px] max-h-[500px] overflow-y-auto space-y-4">
        {messages.map((m, idx) => (
          <div key={idx} className={`flex items-start space-x-3 ${m.sender === 'user' ? 'justify-end' : ''}`}>
            {m.sender === 'assistant' && (
              <div className="w-8 h-8 rounded-lg bg-blue-600/20 border border-blue-500/30 flex items-center justify-center text-blue-400">
                <Bot className="w-4 h-4" />
              </div>
            )}
            <div
              className={`p-3.5 rounded-xl text-xs max-w-lg leading-relaxed ${
                m.sender === 'user'
                  ? 'bg-blue-600 text-white font-medium ml-auto'
                  : 'bg-slate-950 border border-slate-800 text-slate-200 font-mono whitespace-pre-wrap'
              }`}
            >
              {m.text}
            </div>
            {m.sender === 'user' && (
              <div className="w-8 h-8 rounded-lg bg-slate-800 border border-slate-700 flex items-center justify-center text-slate-300">
                <UserIcon className="w-4 h-4" />
              </div>
            )}
          </div>
        ))}
      </div>

      {/* Chat Input */}
      <form onSubmit={handleSend} className="flex items-center space-x-2">
        <input
          type="text"
          placeholder="Ask Aurora Assistant anything about your accounts, cash flow, FX, or approvals..."
          className="flex-1 bg-slate-900 border border-slate-800 rounded-lg px-4 py-2.5 text-xs text-slate-100 placeholder-slate-500 focus:outline-none focus:border-blue-500"
          value={prompt}
          onChange={(e) => setPrompt(e.target.value)}
        />
        <button
          type="submit"
          disabled={loading}
          className="px-4 py-2.5 bg-blue-600 hover:bg-blue-500 text-white font-semibold rounded-lg text-xs transition flex items-center space-x-2 shadow-lg shadow-blue-600/20"
        >
          <Send className="w-3.5 h-3.5" />
          <span>Send Query</span>
        </button>
      </form>
    </div>
  );
};
