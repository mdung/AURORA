package com.aurora.bank.beneficiary;

import com.aurora.bank.approval.ApprovalRepository;
import com.aurora.bank.approval.ApprovalRequest;
import com.aurora.bank.shared.ApiResponse;
import com.aurora.bank.shared.OrganizationContextFilter;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/beneficiaries")
public class BeneficiaryController {

    private final BeneficiaryRepository beneficiaryRepository;
    private final ApprovalRepository approvalRepository;

    public BeneficiaryController(BeneficiaryRepository beneficiaryRepository, ApprovalRepository approvalRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
        this.approvalRepository = approvalRepository;
    }

    @GetMapping
    public ApiResponse<List<Beneficiary>> getBeneficiaries(@RequestParam(required = false) Long legalEntityId) {
        Long targetEntityId = legalEntityId != null ? legalEntityId : OrganizationContextFilter.getCurrentLegalEntityId();
        if (targetEntityId != null) {
            return ApiResponse.ok(beneficiaryRepository.findByLegalEntityId(targetEntityId));
        }
        return ApiResponse.ok(beneficiaryRepository.findAll());
    }

    @PostMapping
    public ApiResponse<Beneficiary> createBeneficiary(@RequestBody Beneficiary beneficiary) {
        beneficiary.setStatus(Beneficiary.BeneficiaryStatus.PENDING_APPROVAL);
        Beneficiary saved = beneficiaryRepository.save(beneficiary);

        // Generate Approval Request record for Checker Review (DRAFT -> PENDING_APPROVAL -> ACTIVE)
        ApprovalRequest request = new ApprovalRequest(
                "BENEFICIARY",
                saved.getId(),
                "New Counterparty Beneficiary Approval: " + saved.getName() + " (" + saved.getAccountNumber() + ")",
                BigDecimal.ZERO,
                saved.getCurrency(),
                1L,
                "Maker User",
                "APPROVER"
        );
        approvalRepository.save(request);

        return ApiResponse.ok("Beneficiary creation request submitted for dual-authorization approval", saved);
    }
}
