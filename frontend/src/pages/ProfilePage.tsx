import React, { useState, useEffect } from 'react';
import { useTranslation } from 'react-i18next';
import { User, Shield, Key, Building, Globe, CheckCircle2, Save } from 'lucide-react';
import { api } from '../services/api';

export const ProfilePage = () => {
  const { t, i18n } = useTranslation();
  const [language, setLanguage] = useState(i18n.language || 'EN');
  const [theme, setTheme] = useState('DARK');
  const [timezone, setTimezone] = useState('Asia/Ho_Chi_Minh (UTC+7)');
  const [density, setDensity] = useState('COMPACT');
  const [saved, setSaved] = useState(false);

  const handleSave = () => {
    i18n.changeLanguage(language);
    setSaved(true);
    setTimeout(() => setSaved(false), 2000);
  };

  return (
    <div className="p-8 space-y-6">
      <div>
        <h1 className="text-2xl font-bold tracking-tight">{t('profile.title')}</h1>
        <p className="text-xs text-slate-400 mt-1">{t('profile.subtitle')}</p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
        <div className="bg-slate-900/60 border border-slate-800 rounded-2xl p-6 text-center space-y-4">
          <div className="w-20 h-20 bg-blue-600/20 text-blue-400 rounded-full mx-auto flex items-center justify-center font-bold text-2xl border border-blue-500/30">
            DN
          </div>
          <div>
            <h2 className="text-lg font-bold text-slate-100">Dung Nguyen</h2>
            <p className="text-xs text-slate-400 font-medium">Senior Accountant (Maker)</p>
          </div>
          <span className="inline-block px-3 py-1 bg-emerald-500/10 text-emerald-400 border border-emerald-500/20 text-xs font-semibold rounded-full">
            ACCOUNTANT
          </span>
        </div>

        <div className="md:col-span-2 bg-slate-900/60 border border-slate-800 rounded-2xl p-6 space-y-6">
          <h3 className="text-sm font-bold uppercase tracking-wider text-slate-400">{t('profile.identityDetails')}</h3>
          
          <div className="grid grid-cols-2 gap-6 text-xs">
            <div>
              <label className="block text-slate-500 mb-1">Interface Language</label>
              <select
                value={language}
                onChange={(e) => setLanguage(e.target.value)}
                className="w-full bg-slate-950 border border-slate-800 rounded-xl p-2.5 text-slate-200 focus:border-blue-500"
              >
                <option value="EN">English (US)</option>
                <option value="VI">Tiếng Việt (VN)</option>
              </select>
            </div>

            <div>
              <label className="block text-slate-500 mb-1">Timezone Preference</label>
              <select
                value={timezone}
                onChange={(e) => setTimezone(e.target.value)}
                className="w-full bg-slate-950 border border-slate-800 rounded-xl p-2.5 text-slate-200 focus:border-blue-500"
              >
                <option value="Asia/Ho_Chi_Minh (UTC+7)">Asia/Ho_Chi_Minh (UTC+7)</option>
                <option value="UTC">UTC (Universal Time)</option>
                <option value="America/New_York (UTC-5)">America/New_York (UTC-5)</option>
                <option value="Europe/London (UTC+0)">Europe/London (UTC+0)</option>
              </select>
            </div>

            <div>
              <label className="block text-slate-500 mb-1">Sidebar Density</label>
              <select
                value={density}
                onChange={(e) => setDensity(e.target.value)}
                className="w-full bg-slate-950 border border-slate-800 rounded-xl p-2.5 text-slate-200 focus:border-blue-500"
              >
                <option value="COMPACT">Compact Mode</option>
                <option value="COMFORTABLE">Comfortable Mode</option>
              </select>
            </div>

            <div>
              <label className="block text-slate-500 mb-1">MFA Security Protection</label>
              <div className="flex items-center gap-2 pt-2">
                <CheckCircle2 className="w-4 h-4 text-emerald-400" />
                <span className="font-bold text-emerald-400">ACTIVE & PROTECTED</span>
              </div>
            </div>
          </div>

          <button
            onClick={handleSave}
            className="flex items-center gap-2 bg-blue-600 hover:bg-blue-500 text-white font-semibold px-5 py-2.5 rounded-xl text-xs shadow-lg shadow-blue-600/20 transition-all"
          >
            <Save className="w-4 h-4" /> Save User Preferences
          </button>

          {saved && (
            <p className="text-xs text-emerald-400 font-semibold mt-2">Preferences saved & language updated successfully!</p>
          )}
        </div>
      </div>
    </div>
  );
};
