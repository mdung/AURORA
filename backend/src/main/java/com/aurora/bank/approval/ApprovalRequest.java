package com.aurora.bank.approval;

import com.aurora.bank.shared.Currency;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "approval_requests")
public class ApprovalRequest {

    public enum Status {
        PENDING, APPROVED, REJECTED, RETURNED, CANCELLED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String requestType; // PAYMENT, BENEFICIARY, FX_DEAL, LOAN_DRAWDOWN, TRADE_LC

    @Column(nullable = false)
    private Long targetResourceId;

    @Column(nullable = false)
    private String targetReference;

    @Column(precision = 19, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private Currency currency;

    @Column(nullable = false)
    private Long requesterUserId;

    private String requesterName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.PENDING;

    private String comments;
    private Long currentApproverUserId;
    private String requiredRole;

    private Instant createdAt;
    private Instant updatedAt;

    public ApprovalRequest() {
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public ApprovalRequest(String requestType, Long targetResourceId, String targetReference, BigDecimal amount, Currency currency, Long requesterUserId, String requesterName, String requiredRole) {
        this.requestType = requestType;
        this.targetResourceId = targetResourceId;
        this.targetReference = targetReference;
        this.amount = amount;
        this.currency = currency;
        this.requesterUserId = requesterUserId;
        this.requesterName = requesterName;
        this.requiredRole = requiredRole;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRequestType() { return requestType; }
    public void setRequestType(String requestType) { this.requestType = requestType; }
    public Long getTargetResourceId() { return targetResourceId; }
    public void setTargetResourceId(Long targetResourceId) { this.targetResourceId = targetResourceId; }
    public String getTargetReference() { return targetReference; }
    public void setTargetReference(String targetReference) { this.targetReference = targetReference; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Currency getCurrency() { return currency; }
    public void setCurrency(Currency currency) { this.currency = currency; }
    public Long getRequesterUserId() { return requesterUserId; }
    public void setRequesterUserId(Long requesterUserId) { this.requesterUserId = requesterUserId; }
    public String getRequesterName() { return requesterName; }
    public void setRequesterName(String requesterName) { this.requesterName = requesterName; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
    public Long getCurrentApproverUserId() { return currentApproverUserId; }
    public void setCurrentApproverUserId(Long currentApproverUserId) { this.currentApproverUserId = currentApproverUserId; }
    public String getRequiredRole() { return requiredRole; }
    public void setRequiredRole(String requiredRole) { this.requiredRole = requiredRole; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
