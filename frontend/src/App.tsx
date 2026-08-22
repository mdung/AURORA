import React, { useState } from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import { QueryClient, QueryClientProvider } from '@tanstack/react-query';
import { AuthProvider, useAuth } from './context/AuthContext';

import { Navbar } from './components/Navbar';
import { Sidebar } from './components/Sidebar';
import { CommandPalette } from './components/CommandPalette';

import { Login } from './pages/Login';
import { ForgotPassword } from './pages/ForgotPassword';
import { ResetPassword } from './pages/ResetPassword';

import { Dashboard } from './pages/Dashboard';
import { Accounts } from './pages/Accounts';
import { AccountDetailPage } from './pages/AccountDetailPage';
import { Payments } from './pages/Payments';
import { PaymentDetailPage } from './pages/PaymentDetailPage';
import { Approvals } from './pages/Approvals';
import { Collections } from './pages/Collections';
import { Reconciliation } from './pages/Reconciliation';
import { FxWorkspace } from './pages/FxWorkspace';
import { TreasuryCockpit } from './pages/TreasuryCockpit';
import { AiAssistant } from './pages/AiAssistant';
import { AdminPanel } from './pages/AdminPanel';
import { Beneficiaries } from './pages/Beneficiaries';
import { ReportsPage } from './pages/ReportsPage';
import { SecurityCenterPage } from './pages/SecurityCenterPage';
import { RiskCenterPage } from './pages/RiskCenterPage';
import { OperationsViewPage } from './pages/OperationsViewPage';
import { NotificationsPage } from './pages/NotificationsPage';
import { ProfilePage } from './pages/ProfilePage';
import { LendingPage } from './pages/LendingPage';
import { TradeFinancePage } from './pages/TradeFinancePage';
import { InvestmentsPage } from './pages/InvestmentsPage';
import { AuditLogsPage } from './pages/AuditLogsPage';
import { CalendarPage } from './pages/CalendarPage';
import { AnalyticsPage } from './pages/AnalyticsPage';
import { TransactionExplorer } from './pages/TransactionExplorer';

const queryClient = new QueryClient();

const AuthenticatedLayout: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const [cmdOpen, setCmdOpen] = useState(false);

  return (
    <div className="min-h-screen bg-slate-950 text-slate-100 flex flex-col">
      <Navbar onOpenCommandPalette={() => setCmdOpen(true)} />
      <div className="flex flex-1">
        <Sidebar />
        <main className="flex-1 overflow-y-auto bg-slate-950">
          {children}
        </main>
      </div>
      <CommandPalette isOpen={cmdOpen} onClose={() => setCmdOpen(false)} />
    </div>
  );
};

const ProtectedRoute: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const { user, loading } = useAuth();

  if (loading) {
    return (
      <div className="min-h-screen bg-slate-950 flex items-center justify-center text-slate-400 font-mono text-xs">
        Loading AURORA Operating System...
      </div>
    );
  }

  if (!user) {
    return <Navigate to="/login" replace />;
  }

  return <AuthenticatedLayout>{children}</AuthenticatedLayout>;
};

export function App() {
  return (
    <QueryClientProvider client={queryClient}>
      <AuthProvider>
        <BrowserRouter>
          <Routes>
            <Route path="/login" element={<Login />} />
            <Route path="/forgot-password" element={<ForgotPassword />} />
            <Route path="/reset-password" element={<ResetPassword />} />

            <Route path="/" element={<ProtectedRoute><Dashboard /></ProtectedRoute>} />
            <Route path="/accounts" element={<ProtectedRoute><Accounts /></ProtectedRoute>} />
            <Route path="/accounts/:id" element={<ProtectedRoute><AccountDetailPage /></ProtectedRoute>} />
            <Route path="/payments" element={<ProtectedRoute><Payments /></ProtectedRoute>} />
            <Route path="/payments/:id" element={<ProtectedRoute><PaymentDetailPage /></ProtectedRoute>} />
            <Route path="/transactions" element={<ProtectedRoute><TransactionExplorer /></ProtectedRoute>} />
            <Route path="/approvals" element={<ProtectedRoute><Approvals /></ProtectedRoute>} />
            <Route path="/collections" element={<ProtectedRoute><Collections /></ProtectedRoute>} />
            <Route path="/reconciliation" element={<ProtectedRoute><Reconciliation /></ProtectedRoute>} />
            <Route path="/fx" element={<ProtectedRoute><FxWorkspace /></ProtectedRoute>} />
            <Route path="/treasury" element={<ProtectedRoute><TreasuryCockpit /></ProtectedRoute>} />
            <Route path="/ai-assistant" element={<ProtectedRoute><AiAssistant /></ProtectedRoute>} />
            <Route path="/admin" element={<ProtectedRoute><AdminPanel /></ProtectedRoute>} />
            <Route path="/beneficiaries" element={<ProtectedRoute><Beneficiaries /></ProtectedRoute>} />
            <Route path="/reports" element={<ProtectedRoute><ReportsPage /></ProtectedRoute>} />
            <Route path="/security-center" element={<ProtectedRoute><SecurityCenterPage /></ProtectedRoute>} />
            <Route path="/risk-center" element={<ProtectedRoute><RiskCenterPage /></ProtectedRoute>} />
            <Route path="/operations-view" element={<ProtectedRoute><OperationsViewPage /></ProtectedRoute>} />
            <Route path="/notifications" element={<ProtectedRoute><NotificationsPage /></ProtectedRoute>} />
            <Route path="/profile" element={<ProtectedRoute><ProfilePage /></ProtectedRoute>} />
            <Route path="/lending" element={<ProtectedRoute><LendingPage /></ProtectedRoute>} />
            <Route path="/trade-finance" element={<ProtectedRoute><TradeFinancePage /></ProtectedRoute>} />
            <Route path="/investments" element={<ProtectedRoute><InvestmentsPage /></ProtectedRoute>} />
            <Route path="/audit-logs" element={<ProtectedRoute><AuditLogsPage /></ProtectedRoute>} />
            <Route path="/calendar" element={<ProtectedRoute><CalendarPage /></ProtectedRoute>} />
            <Route path="/analytics" element={<ProtectedRoute><AnalyticsPage /></ProtectedRoute>} />

            <Route path="*" element={<Navigate to="/" replace />} />
          </Routes>
        </BrowserRouter>
      </AuthProvider>
    </QueryClientProvider>
  );
}

export default App;
