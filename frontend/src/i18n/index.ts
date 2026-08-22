import i18n from 'i18next';
import { initReactI18next } from 'react-i18next';

const resources = {
  EN: {
    translation: {
      "nav": {
        "overview": "Overview",
        "accounts": "Accounts",
        "payments": "Payments",
        "approvals": "Approval Inbox",
        "collections": "Collections & VA",
        "reconciliation": "Reconciliation",
        "fx": "FX & Exposure",
        "treasury": "Treasury Cockpit",
        "analytics": "Executive Analytics",
        "lending": "Lending & Credit",
        "tradeFinance": "Trade Finance",
        "investments": "Treasury Deposits",
        "calendar": "Financial Calendar",
        "reports": "Reports Center",
        "ai": "Aurora Assistant",
        "security": "Security Center",
        "risk": "Risk & Exceptions",
        "ops": "Bank Operations",
        "auditLogs": "Audit Logs",
        "notifications": "Notifications",
        "profile": "Profile Settings",
        "admin": "Administration"
      },
      "dashboard": {
        "title": "Executive Treasury Dashboard",
        "totalLiquidity": "Total Liquidity",
        "availableCash": "Available Cash",
        "pendingApprovals": "Pending Approvals",
        "todayInflow": "Today's Inflow",
        "todayOutflow": "Today's Outflow",
        "netFlow": "Net Flow",
        "cashForecast": "Cash Flow Forecast (30 Days)",
        "quickActions": "Quick Actions",
        "createPayment": "New Payment",
        "bookFx": "Book FX Deal",
        "viewReports": "Treasury Reports"
      },
      "lending": {
        "title": "Credit & Lending Facilities",
        "subtitle": "Corporate Credit Lines, Term Loans & Drawdown Management",
        "revolvingLine": "Revolving Credit Line",
        "workingCapital": "Working Capital Line",
        "approvedLimit": "Approved Limit",
        "drawnAmount": "Drawn Amount",
        "interestRate": "Interest Rate"
      },
      "tradeFinance": {
        "title": "Trade Finance & Letters of Credit",
        "subtitle": "Cross-Border Commercial Trade Instruments & Document Checklist",
        "issueLc": "Issue New Letter of Credit",
        "applicant": "Applicant",
        "beneficiary": "Beneficiary"
      },
      "investments": {
        "title": "Treasury Investments",
        "subtitle": "Short-Term Placements, Yield Rate Management & Maturity Timelines",
        "newPlacement": "New Term Deposit Placement",
        "principal": "Principal Deposit",
        "yieldRate": "Yield Rate",
        "accruedInterest": "Accrued Interest",
        "maturityDate": "Maturity Settlement Date"
      },
      "calendar": {
        "title": "Financial Calendar & Execution Schedule",
        "subtitle": "Upcoming Scheduled Payments, Loan Installments & Investment Maturities"
      },
      "notifications": {
        "title": "Notification Center",
        "subtitle": "Enterprise System Alerts, Approval Triggers & Security Activity",
        "markAllRead": "Mark All as Read"
      },
      "profile": {
        "title": "User Profile & Entitlements",
        "subtitle": "Corporate Identity Credentials, Role Boundaries & Security Access",
        "identityDetails": "Identity Details",
        "assignedEntity": "Assigned Legal Entity",
        "timezone": "Timezone Preference"
      },
      "payment": {
        "title": "Payment Hub",
        "createTitle": "Initiate Payment",
        "sourceAccount": "Source Account",
        "beneficiary": "Beneficiary",
        "amount": "Amount",
        "currency": "Currency",
        "purpose": "Payment Purpose",
        "submit": "Submit for Approval",
        "status": "Status",
        "reference": "Reference"
      },
      "approval": {
        "title": "Approval Center",
        "waitingForMe": "Waiting for my decision",
        "approve": "Approve Transaction",
        "reject": "Reject Transaction",
        "reason": "Comments / Decision Rationale"
      },
      "common": {
        "search": "Search accounts, payments, beneficiaries... (Ctrl+K)",
        "logout": "Sign Out",
        "settings": "Preferences",
        "simulated": "SIMULATED MARKET DATA"
      }
    }
  },
  VI: {
    translation: {
      "nav": {
        "overview": "Tổng quan",
        "accounts": "Tài khoản",
        "payments": "Chuyển tiền",
        "approvals": "Hộp thư phê duyệt",
        "collections": "Thu hộ & Virtual Account",
        "reconciliation": "Đối soát tự động",
        "fx": "Ngoại hối & Rủi ro",
        "treasury": "Bàn làm việc Quản lý vốn",
        "analytics": "Phân tích Quản trị",
        "lending": "Tín dụng & Cho vay",
        "tradeFinance": "Tài trợ Thương mại",
        "investments": "Tiền gửi & Đầu tư",
        "calendar": "Lịch Tài chính",
        "reports": "Báo cáo Tổng hợp",
        "ai": "Trợ lý Trí tuệ Aurora",
        "security": "Trung tâm An ninh",
        "risk": "Rủi ro & Ngoại lệ",
        "ops": "Vận hành Ngân hàng",
        "auditLogs": "Nhật ký Nhật ký Audit",
        "notifications": "Thông báo Hệ thống",
        "profile": "Cấu hình Tài khoản",
        "admin": "Quản trị Hệ thống"
      },
      "dashboard": {
        "title": "Bảng Điều Hành Quản Lý Vốn Doanh Nghiệp",
        "totalLiquidity": "Tổng Thanh Khoản Consolidated",
        "availableCash": "Tiền Mặt Khả Dụng",
        "pendingApprovals": "Lệnh Chờ Phê Duyệt",
        "todayInflow": "Dòng Tiền Vào Hôm Nay",
        "todayOutflow": "Dòng Tiền Ra Hôm Nay",
        "netFlow": "Dòng Tiền Thuần (Net)",
        "cashForecast": "Dự Báo Dòng Tiền (30 Ngày)",
        "quickActions": "Thao Tác Nhanh",
        "createPayment": "Tạo Lệnh Chuyển Tiền",
        "bookFx": "Giao Dịch Ngoại Hối",
        "viewReports": "Báo Cáo Tài Chính"
      },
      "lending": {
        "title": "Hạn Mức Tín Dụng & Cho Vay",
        "subtitle": "Quản lý Hạn mức Tín dụng Doanh nghiệp, Khoản vay Trung/Dài hạn & Giải ngân",
        "revolvingLine": "Hạn mức Tín dụng Xoay vòng",
        "workingCapital": "Vốn Lưu Động",
        "approvedLimit": "Hạn mức Phê duyệt",
        "drawnAmount": "Dư nợ Giải ngân",
        "interestRate": "Lãi suất"
      },
      "tradeFinance": {
        "title": "Tài Trợ Thương Mại & Tín Dụng Thư (L/C)",
        "subtitle": "Công cụ Thương mại Quốc tế & Danh mục Chứng từ Xuất Nhập khẩu",
        "issueLc": "Phát hành L/C Mới",
        "applicant": "Bên Yêu cầu Phát hành",
        "beneficiary": "Bên Thụ hưởng"
      },
      "investments": {
        "title": "Đầu Tư & Tiền Gửi Thị Trường Tiền Tệ",
        "subtitle": "Quản lý Tiền gửi Ngắn hạn, Lãi suất Danh mục & Tiến độ Đáo hạn",
        "newPlacement": "Gửi Tiền Mới",
        "principal": "Tiền Gốc Ban Đầu",
        "yieldRate": "Lãi suất Danh mục",
        "accruedInterest": "Lãi Cộng dồn",
        "maturityDate": "Ngày Đáo hạn"
      },
      "calendar": {
        "title": "Lịch Tài Chính & Tiến Độ Giao Dịch",
        "subtitle": "Lịch Lệnh Thanh toán, Kỳ Trả nợ Vay & Đáo hạn Tiền gửi"
      },
      "notifications": {
        "title": "Trung Tâm Thông Báo",
        "subtitle": "Cảnh báo Hệ thống, Luồng Phê duyệt & Hoạt động An ninh",
        "markAllRead": "Đánh dấu Tất cả đã đọc"
      },
      "profile": {
        "title": "Hồ Sơ Người Dùng & Quyền Hạn",
        "subtitle": "Thông tin Định danh Doanh nghiệp, Phân quyền Vẫn hành & An toàn Hệ thống",
        "identityDetails": "Chi tiết Định danh",
        "assignedEntity": "Pháp nhân Trực thuộc",
        "timezone": "Múi giờ Cấu hình"
      },
      "payment": {
        "title": "Trung Tâm Chuyển Tiền",
        "createTitle": "Khởi Tạo Lệnh Chuyển Tiền",
        "sourceAccount": "Tài Khoản Nguồn",
        "beneficiary": "Đơn Vị Thụ Hưởng",
        "amount": "Số Tiền",
        "currency": "Loại Tiền",
        "purpose": "Nội Dung Thanh Toán",
        "submit": "Gửi Phê Duyệt",
        "status": "Trạng Thái",
        "reference": "Mã Giao Dịch"
      },
      "approval": {
        "title": "Trung Tâm Phê Duyệt",
        "waitingForMe": "Chờ tôi phê duyệt",
        "approve": "Duyệt Giao Dịch",
        "reject": "Từ Chối Giao Dịch",
        "reason": "Ghi chú / Lý do phê duyệt"
      },
      "common": {
        "search": "Tìm kiếm tài khoản, lệnh chuyển tiền... (Ctrl+K)",
        "logout": "Đăng xuất",
        "settings": "Cấu hình cá nhân",
        "simulated": "DỮ LIỆU THỊ TRƯỜNG MÔ PHỎNG"
      }
    }
  }
};

i18n
  .use(initReactI18next)
  .init({
    resources,
    lng: 'EN',
    fallbackLng: 'EN',
    interpolation: {
      escapeValue: false
    }
  });

export default i18n;
