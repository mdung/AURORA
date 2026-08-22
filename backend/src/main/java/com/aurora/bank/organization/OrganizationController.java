package com.aurora.bank.organization;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/organizations")
public class OrganizationController {

    private final CorporateGroupRepository groupRepository;
    private final LegalEntityRepository legalEntityRepository;

    public OrganizationController(CorporateGroupRepository groupRepository, LegalEntityRepository legalEntityRepository) {
        this.groupRepository = groupRepository;
        this.legalEntityRepository = legalEntityRepository;
    }

    @GetMapping("/groups")
    public ApiResponse<List<CorporateGroup>> getGroups() {
        return ApiResponse.ok(groupRepository.findAll());
    }

    @GetMapping("/legal-entities")
    public ApiResponse<List<LegalEntity>> getLegalEntities(@RequestParam(required = false) Long groupId) {
        if (groupId != null) {
            return ApiResponse.ok(legalEntityRepository.findByGroupId(groupId));
        }
        return ApiResponse.ok(legalEntityRepository.findAll());
    }
}
