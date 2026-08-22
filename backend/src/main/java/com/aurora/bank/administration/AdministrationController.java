package com.aurora.bank.administration;

import com.aurora.bank.shared.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
public class AdministrationController {

    private final MenuItemRepository menuItemRepository;
    private final FeatureFlagRepository featureFlagRepository;

    public AdministrationController(MenuItemRepository menuItemRepository, FeatureFlagRepository featureFlagRepository) {
        this.menuItemRepository = menuItemRepository;
        this.featureFlagRepository = featureFlagRepository;
    }

    @GetMapping("/menu")
    public ApiResponse<List<MenuItem>> getMenuItems() {
        return ApiResponse.ok(menuItemRepository.findByEnabledTrueOrderByDisplayOrderAsc());
    }

    @GetMapping("/feature-flags")
    public ApiResponse<List<FeatureFlag>> getFeatureFlags() {
        return ApiResponse.ok(featureFlagRepository.findAll());
    }
}
