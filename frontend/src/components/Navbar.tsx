import React, { useState } from 'react';
import { useAuth } from '../context/AuthContext';
import { useTranslation } from 'react-i18next';
import { Search, Globe, Shield, User as UserIcon, LogOut, ChevronDown, Bell, Building2 } from 'lucide-react';

interface NavbarProps {
  onOpenCommandPalette: () => void;
}

export const Navbar: React.FC<NavbarProps> = ({ onOpenCommandPalette }) => {
  const { user, logout, setLanguage } = useAuth();
  const { i18n, t } = useTranslation();
  const [showProfileMenu, setShowProfileMenu] = useState(false);

  const currentLang = i18n.language?.toUpperCase() || 'EN';

  return (
    <header className="h-14 bg-slate-900 border-b border-slate-800 px-4 flex items-center justify-between sticky top-0 z-30">
      {/* Brand & Organization Context Switcher */}
      <div className="flex items-center space-x-6">
        <div className="flex items-center space-x-2">
          <div className="w-8 h-8 rounded-lg bg-gradient-to-tr from-blue-600 to-cyan-400 flex items-center justify-center font-bold text-white shadow-lg shadow-blue-500/20">
            A
          </div>
          <div>
            <span className="font-bold tracking-wider text-white text-base">AURORA</span>
            <span className="text-[10px] block font-mono text-blue-400 -mt-1 tracking-widest uppercase">Treasury OS</span>
          </div>
        </div>

        <div className="hidden md:flex items-center space-x-2 bg-slate-800/80 border border-slate-700/60 rounded-md px-3 py-1 text-xs">
          <Building2 className="w-3.5 h-3.5 text-blue-400" />
          <span className="text-slate-300 font-medium">Aurora Holdings</span>
          <span className="text-slate-500">/</span>
          <span className="text-blue-300 font-semibold">{user?.legalEntityName || 'Aurora Vietnam Ltd'}</span>
          <ChevronDown className="w-3 h-3 text-slate-400 ml-1" />
        </div>
      </div>

      {/* Global Command Palette Trigger */}
      <div className="flex-1 max-w-md mx-6 hidden md:block">
        <button
          onClick={onOpenCommandPalette}
          className="w-full bg-slate-950/60 border border-slate-800 hover:border-slate-700 text-slate-400 text-xs rounded-md px-3 py-1.5 flex items-center justify-between transition"
        >
          <div className="flex items-center space-x-2">
            <Search className="w-3.5 h-3.5 text-slate-500" />
            <span>{t('common.search')}</span>
          </div>
          <kbd className="bg-slate-800 text-slate-300 text-[10px] font-mono px-1.5 py-0.5 rounded border border-slate-700">Ctrl K</kbd>
        </button>
      </div>

      {/* Right Controls: Notifications, Language, User Menu */}
      <div className="flex items-center space-x-3">
        {/* Language Switcher EN | VI */}
        <div className="flex items-center bg-slate-800 border border-slate-700 rounded-md p-0.5 text-xs font-mono">
          <button
            onClick={() => setLanguage('EN')}
            className={`px-2 py-0.5 rounded transition ${currentLang === 'EN' ? 'bg-blue-600 text-white font-semibold' : 'text-slate-400 hover:text-slate-200'}`}
          >
            EN
          </button>
          <button
            onClick={() => setLanguage('VI')}
            className={`px-2 py-0.5 rounded transition ${currentLang === 'VI' ? 'bg-blue-600 text-white font-semibold' : 'text-slate-400 hover:text-slate-200'}`}
          >
            VI
          </button>
        </div>

        {/* Notifications */}
        <button className="relative p-1.5 text-slate-400 hover:text-slate-200 rounded-md hover:bg-slate-800 transition">
          <Bell className="w-4 h-4" />
          <span className="absolute top-1 right-1 w-2 h-2 rounded-full bg-blue-500 animate-pulse"></span>
        </button>

        {/* User Profile dropdown */}
        <div className="relative">
          <button
            onClick={() => setShowProfileMenu(!showProfileMenu)}
            className="flex items-center space-x-2 pl-2 pr-1 py-1 rounded-md hover:bg-slate-800 transition text-xs"
          >
            <div className="w-7 h-7 rounded-full bg-slate-700 border border-slate-600 flex items-center justify-center text-blue-300 font-semibold">
              {user?.fullName ? user.fullName.substring(0, 2).toUpperCase() : 'AU'}
            </div>
            <div className="text-left hidden lg:block">
              <div className="text-slate-200 font-medium leading-tight">{user?.fullName || 'Alexander Vance'}</div>
              <div className="text-[10px] text-blue-400 font-mono leading-tight">{user?.jobTitle || 'CFO'}</div>
            </div>
            <ChevronDown className="w-3 h-3 text-slate-400" />
          </button>

          {showProfileMenu && (
            <div className="absolute right-0 mt-2 w-56 bg-slate-900 border border-slate-800 rounded-lg shadow-2xl py-1 text-xs z-50">
              <div className="px-3 py-2 border-b border-slate-800">
                <div className="text-slate-200 font-semibold">{user?.fullName}</div>
                <div className="text-slate-400 font-mono text-[11px]">{user?.email}</div>
              </div>
              <div className="px-3 py-1.5 text-[10px] font-mono text-blue-400 uppercase tracking-wider">
                Roles: {user?.roles?.join(', ')}
              </div>
              <button
                onClick={logout}
                className="w-full text-left px-3 py-2 text-rose-400 hover:bg-slate-800 flex items-center space-x-2 transition"
              >
                <LogOut className="w-3.5 h-3.5" />
                <span>{t('common.logout')}</span>
              </button>
            </div>
          )}
        </div>
      </div>
    </header>
  );
};
