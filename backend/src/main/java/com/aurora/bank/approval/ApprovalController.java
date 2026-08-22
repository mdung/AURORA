package com.aurora.bank.approval;

import com.aurora.bank.identity.User;
import com.aurora.bank.shared.ApiResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/approvals")
public class ApprovalController {

    private final ApprovalService approvalService;
    private final ApprovalRepository approvalRepository;

    public ApprovalController(ApprovalService approvalService, ApprovalRepository approvalRepository) {
        this.approvalService = approvalService;
        this.approvalRepository = approvalRepository;
    }

    @GetMapping
    public ApiResponse<List<ApprovalRequest>> getApprovals(@RequestParam(required = false) String status) {
        if ("PENDING".equalsIgnoreCase(status)) {
            return ApiResponse.ok(approvalService.getPendingApprovals());
        }
        return ApiResponse.ok(approvalRepository.findAll());
    }

    @PostMapping("/{id}/approve")
    public ApiResponse<ApprovalRequest> approve(
            @PathVariable Long id,
            @RequestBody(required = false) Map<String, String> body,
            @AuthenticationPrincipal User user
    ) {
        String comments = body != null ? body.getOrDefault("comments", "Approved") : "Approved";
        ApprovalRequest request = approvalService.approveRequest(id, user, comments);
        return ApiResponse.ok("Request approved successfully", request);
    }

    @PostMapping("/{id}/reject")
    public ApiResponse<ApprovalRequest> reject(
            @PathVariable Long id,
            @RequestBody(required = false) Map<String, String> body,
            @AuthenticationPrincipal User user
    ) {
        String comments = body != null ? body.getOrDefault("comments", "Rejected") : "Rejected";
        ApprovalRequest request = approvalService.rejectRequest(id, user, comments);
        return ApiResponse.ok("Request rejected", request);
    }
}
