package com.aurora.bank.approval;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApprovalRepository extends JpaRepository<ApprovalRequest, Long> {
    List<ApprovalRequest> findByStatusOrderByCreatedAtDesc(ApprovalRequest.Status status);
    List<ApprovalRequest> findByRequesterUserIdOrderByCreatedAtDesc(Long requesterUserId);
}
