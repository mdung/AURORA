export type Currency = 'VND' | 'USD' | 'EUR' | 'GBP' | 'SGD' | 'JPY' | 'AUD' | 'CNY';

export interface UserInfo {
  id: number;
  email: string;
  username: string;
  fullName: string;
  jobTitle: string;
  legalEntityId: number;
  legalEntityName: string;
  roles: string[];
  permissions: string[];
  preferredLanguage: string;
  preferredTheme: string;
}

export interface BankAccount {
  id: number;
  accountNumber: string;
  iban?: string;
  nickname: string;
  currency: Currency;
  accountType: string;
  status: string;
  ledgerBalance: number;
  availableBalance: number;
  blockedBalance: number;
  overdraftLimit: number;
  branchName?: string;
  bankBicSwift?: string;
}

export interface Payment {
  id: number;
  paymentReference: string;
  paymentType: string;
  sourceAccountNumber: string;
  beneficiaryName: string;
  beneficiaryAccountNumber: string;
  beneficiaryBankName?: string;
  swiftBic?: string;
  amount: number;
  currency: Currency;
  feeAmount?: number;
  paymentPurpose: string;
  status: string;
  makerUserId: number;
  checkerUserId?: number;
  approverUserId?: number;
  createdAt: string;
}

export interface ApprovalRequest {
  id: number;
  requestType: string;
  targetResourceId: number;
  targetReference: string;
  amount: number;
  currency: Currency;
  requesterUserId: number;
  requesterName: string;
  status: 'PENDING' | 'APPROVED' | 'REJECTED' | 'RETURNED';
  comments?: string;
  requiredRole: string;
  createdAt: string;
}

export interface FxRate {
  id: number;
  currencyPair: string;
  baseCurrency: Currency;
  targetCurrency: Currency;
  bidRate: number;
  askRate: number;
  midRate: number;
  change24h: string;
  simulated: boolean;
}

export interface FxDeal {
  id: number;
  dealReference: string;
  dealType: 'SPOT' | 'FORWARD' | 'SWAP';
  buyCurrency: Currency;
  buyAmount: number;
  sellCurrency: Currency;
  sellAmount: number;
  rate: number;
  status: string;
  settlementDate: string;
}

export interface MenuItem {
  id: number;
  parentId?: number;
  code: string;
  labelKey: string;
  route: string;
  icon?: string;
  displayOrder: number;
  requiredPermission?: string;
  module?: string;
  enabled: boolean;
  visible: boolean;
}

export interface AuditEvent {
  id: number;
  userId?: number;
  action: string;
  resourceType: string;
  resourceId?: string;
  description: string;
  timestamp: string;
}
