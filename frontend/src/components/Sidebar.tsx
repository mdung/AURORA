import React from 'react';
import { NavLink } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import { useAuth } from '../context/AuthContext';
import { 
  LayoutDashboard, Wallet, Send, CheckCircle, QrCode, RefreshCw, 
  TrendingUp, Bot, Settings, Users, FileText, Shield, AlertTriangle, Landmark,
  BarChart3, CreditCard, FileCheck, Calendar, FileCode, Bell, User, ListFilter, ChevronRight
} from 'lucide-react';

const iconMap: Record<string, React.ReactNode> = {
  LayoutDashboard: <LayoutDashboard className="w-4 h-4" />,
  Wallet: <Wallet className="w-4 h-4" />,
  Send: <Send className="w-4 h-4" />,
  ListFilter: <ListFilter className="w-4 h-4" />,
  CheckCircle: <CheckCircle className="w-4 h-4" />,
  QrCode: <QrCode className="w-4 h-4" />,
  RefreshCw: <RefreshCw className="w-4 h-4" />,
  TrendingUp: <TrendingUp className="w-4 h-4" />,
  Bot: <Bot className="w-4 h-4" />,
  Settings: <Settings className="w-4 h-4" />,
  Users: <Users className="w-4 h-4" />,
  FileText: <FileText className="w-4 h-4" />,
  Shield: <Shield className="w-4 h-4" />,
  AlertTriangle: <AlertTriangle className="w-4 h-4" />,
  Landmark: <Landmark className="w-4 h-4" />,
  BarChart3: <BarChart3 className="w-4 h-4" />,
  CreditCard: <CreditCard className="w-4 h-4" />,
  FileCheck: <FileCheck className="w-4 h-4" />,
  Calendar: <Calendar className="w-4 h-4" />,
  FileCode: <FileCode className="w-4 h-4" />,
  Bell: <Bell className="w-4 h-4" />,
  User: <User className="w-4 h-4" />,
};

const menuItemsConfig = [
  { code: 'overview', labelKey: 'nav.overview', route: '/', icon: 'LayoutDashboard', roles: [] },
  { code: 'accounts', labelKey: 'nav.accounts', route: '/accounts', icon: 'Wallet', roles: [] },
  { code: 'payments', labelKey: 'nav.payments', route: '/payments', icon: 'Send', roles: [] },
  { code: 'transactions', labelKey: 'Transaction Explorer', route: '/transactions', icon: 'ListFilter', roles: [] },
  { code: 'approvals', labelKey: 'nav.approvals', route: '/approvals', icon: 'CheckCircle', roles: ['APPROVER', 'GROUP_CFO', 'ADMIN', 'TREASURER'] },
  { code: 'beneficiaries', labelKey: 'Beneficiaries', route: '/beneficiaries', icon: 'Users', roles: [] },
  { code: 'collections', labelKey: 'nav.collections', route: '/collections', icon: 'QrCode', roles: [] },
  { code: 'reconciliation', labelKey: 'nav.reconciliation', route: '/reconciliation', icon: 'CheckCircle', roles: [] },
  { code: 'fx', labelKey: 'nav.fx', route: '/fx', icon: 'RefreshCw', roles: ['TREASURER', 'GROUP_CFO', 'ADMIN'] },
  { code: 'treasury', labelKey: 'nav.treasury', route: '/treasury', icon: 'TrendingUp', roles: ['TREASURER', 'GROUP_CFO', 'ADMIN'] },
  { code: 'analytics', labelKey: 'Analytics', route: '/analytics', icon: 'BarChart3', roles: [] },
  { code: 'lending', labelKey: 'Lending & Credit', route: '/lending', icon: 'CreditCard', roles: [] },
  { code: 'trade-finance', labelKey: 'Trade Finance', route: '/trade-finance', icon: 'FileCheck', roles: [] },
  { code: 'investments', labelKey: 'Treasury Deposits', route: '/investments', icon: 'TrendingUp', roles: [] },
  { code: 'calendar', labelKey: 'Financial Calendar', route: '/calendar', icon: 'Calendar', roles: [] },
  { code: 'reports', labelKey: 'Reports Center', route: '/reports', icon: 'FileText', roles: [] },
  { code: 'ai', labelKey: 'nav.ai', route: '/ai-assistant', icon: 'Bot', roles: [] },
  { code: 'security', labelKey: 'Security Center', route: '/security-center', icon: 'Shield', roles: ['ADMIN', 'GROUP_CFO', 'COMPLIANCE_OFFICER'] },
  { code: 'risk', labelKey: 'Risk & Exceptions', route: '/risk-center', icon: 'AlertTriangle', roles: ['RISK_MANAGER', 'GROUP_CFO', 'ADMIN'] },
  { code: 'ops', labelKey: 'Bank Operations', route: '/operations-view', icon: 'Landmark', roles: ['BANK_OPERATOR', 'ADMIN'] },
  { code: 'audit-logs', labelKey: 'Audit Logs', route: '/audit-logs', icon: 'FileCode', roles: ['AUDITOR', 'ADMIN', 'GROUP_CFO'] },
  { code: 'notifications', labelKey: 'Notifications', route: '/notifications', icon: 'Bell', roles: [] },
  { code: 'profile', labelKey: 'Profile Settings', route: '/profile', icon: 'User', roles: [] },
  { code: 'admin', labelKey: 'nav.admin', route: '/admin', icon: 'Settings', roles: ['ADMIN'] },
];

export const Sidebar: React.FC = () => {
  const { t } = useTranslation();
  const { user } = useAuth();

  const userRoles = user?.roles || [];

  const visibleMenuItems = menuItemsConfig.filter(item => {
    if (!item.roles || item.roles.length === 0) return true;
    return item.roles.some(r => userRoles.includes(r) || userRoles.includes('ADMIN'));
  });

  return (
    <aside className="w-60 bg-slate-900 border-r border-slate-800 flex flex-col h-[calc(100vh-3.5rem)] sticky top-14">
      <div className="p-3 border-b border-slate-800/60 flex items-center justify-between">
        <span className="text-[10px] font-mono text-slate-500 uppercase tracking-widest">Navigation Engine</span>
        <span className="px-1.5 py-0.5 text-[9px] font-mono bg-blue-500/10 text-blue-400 border border-blue-500/20 rounded font-semibold">
          {userRoles[0] || 'ROLE_USER'}
        </span>
      </div>

      <nav className="flex-1 px-2 py-2 space-y-0.5 overflow-y-auto">
        {visibleMenuItems.map((item) => (
          <NavLink
            key={item.code}
            to={item.route}
            className={({ isActive }) =>
              `flex items-center justify-between px-3 py-1.5 rounded-md text-xs font-medium transition ${
                isActive
                  ? 'bg-blue-600/20 text-blue-400 border border-blue-500/30 font-semibold'
                  : 'text-slate-400 hover:text-slate-200 hover:bg-slate-800/60'
              }`
            }
          >
            <div className="flex items-center space-x-3">
              <span className="text-blue-400">{iconMap[item.icon] || <LayoutDashboard className="w-4 h-4" />}</span>
              <span>{item.labelKey.startsWith('nav.') ? t(item.labelKey) : item.labelKey}</span>
            </div>
            <ChevronRight className="w-3 h-3 text-slate-600" />
          </NavLink>
        ))}
      </nav>

      <div className="p-3 border-t border-slate-800 bg-slate-950/40 text-[10px] font-mono text-slate-400">
        <div className="flex items-center justify-between">
          <span>Engine Status</span>
          <span className="w-2 h-2 rounded-full bg-emerald-500 inline-block"></span>
        </div>
        <div className="text-slate-500 mt-0.5">v1.0.0-SNAPSHOT • Flyway V1 DDL</div>
      </div>
    </aside>
  );
};
