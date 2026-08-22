import { UserInfo, BankAccount, Payment, ApprovalRequest, FxRate, FxDeal, MenuItem, AuditEvent } from '../types';

const API_BASE = '/api/v1';

export function getAuthToken(): string | null {
  return localStorage.getItem('aurora_access_token');
}

export function setAuthToken(token: string) {
  localStorage.setItem('aurora_access_token', token);
}

export function removeAuthToken() {
  localStorage.removeItem('aurora_access_token');
}

async function request<T>(endpoint: string, options: RequestInit = {}): Promise<T> {
  const token = getAuthToken();
  const headers: Record<string, string> = {
    'Content-Type': 'application/json',
    ...(options.headers as Record<string, string>),
  };

  if (token) {
    headers['Authorization'] = `Bearer ${token}`;
  }

  const res = await fetch(`${API_BASE}${endpoint}`, {
    ...options,
    headers: headers as HeadersInit,
  });

  const body = await res.json();
  if (!res.ok || !body.success) {
    throw new Error(body.message || body.code || 'API Request failed');
  }

  return body.data;
}

export const api = {
  // Auth
  login: (credentials: any) => request<any>('/auth/login', { method: 'POST', body: JSON.stringify(credentials) }),
  getCurrentUser: () => request<UserInfo>('/auth/me'),
  updatePreferences: (prefs: { language?: string; theme?: string }) => request<UserInfo>('/auth/preferences', { method: 'PUT', body: JSON.stringify(prefs) }),

  // Accounts
  getAccounts: () => request<BankAccount[]>('/accounts'),
  getAccountById: (id: number) => request<BankAccount>(`/accounts/${id}`),

  // Payments
  getPayments: () => request<Payment[]>('/payments'),
  createPayment: (payment: Partial<Payment>) => request<Payment>('/payments', { method: 'POST', body: JSON.stringify(payment) }),

  // Approvals
  getApprovals: (status?: string) => request<ApprovalRequest[]>(`/approvals${status ? `?status=${status}` : ''}`),
  approveRequest: (id: number, comments?: string) => request<ApprovalRequest>(`/approvals/${id}/approve`, { method: 'POST', body: JSON.stringify({ comments }) }),
  rejectRequest: (id: number, comments?: string) => request<ApprovalRequest>(`/approvals/${id}/reject`, { method: 'POST', body: JSON.stringify({ comments }) }),

  // Cash & FX
  getCashPosition: () => request<any>('/cash-management/position'),
  getCashForecast: () => request<any[]>('/cash-management/forecast'),
  getFxRates: () => request<FxRate[]>('/fx/rates'),
  getFxDeals: () => request<FxDeal[]>('/fx/deals'),
  getFxExposures: () => request<any>('/fx/exposures'),
  bookFxDeal: (deal: Partial<FxDeal>) => request<FxDeal>('/fx/deals', { method: 'POST', body: JSON.stringify(deal) }),

  // Collections & Reconciliation
  getCollections: () => request<any[]>('/collections'),
  getVirtualAccounts: () => request<any[]>('/collections/virtual-accounts'),
  getInvoices: () => request<any[]>('/collections/invoices'),
  getReconciliationSummary: () => request<any>('/reconciliation/dashboard'),
  getReconciliationRecords: () => request<any[]>('/reconciliation/records'),

  // Lending & Treasury
  getFacilities: () => request<any[]>('/lending/facilities'),
  getLoans: () => request<any[]>('/lending/loans'),
  getLettersOfCredit: () => request<any[]>('/trade-finance/letters-of-credit'),
  getInvestments: () => request<any[]>('/investments'),
  getTreasuryCockpit: () => request<any>('/treasury/cockpit'),

  // AI & Admin
  chatAssistant: (prompt: string) => request<any>('/ai/assistant/chat', { method: 'POST', body: JSON.stringify({ prompt }) }),
  getMenuItems: () => request<MenuItem[]>('/admin/menu'),
  getFeatureFlags: () => request<any[]>('/admin/feature-flags'),
  getAuditLogs: () => request<any>('/audit-logs'),
};
