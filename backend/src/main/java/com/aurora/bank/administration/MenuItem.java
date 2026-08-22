package com.aurora.bank.administration;

import jakarta.persistence.*;

@Entity
@Table(name = "menu_items")
public class MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long parentId;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String labelKey;

    @Column(nullable = false)
    private String route;

    private String icon;
    private int displayOrder;
    private String requiredPermission;
    private String module;
    private boolean enabled = true;
    private boolean visible = true;

    public MenuItem() {}

    public MenuItem(Long parentId, String code, String labelKey, String route, String icon, int displayOrder, String requiredPermission, String module) {
        this.parentId = parentId;
        this.code = code;
        this.labelKey = labelKey;
        this.route = route;
        this.icon = icon;
        this.displayOrder = displayOrder;
        this.requiredPermission = requiredPermission;
        this.module = module;
        this.enabled = true;
        this.visible = true;
    }

    public Long getId() { return id; }
    public Long getParentId() { return parentId; }
    public String getCode() { return code; }
    public String getLabelKey() { return labelKey; }
    public String getRoute() { return route; }
    public String getIcon() { return icon; }
    public int getDisplayOrder() { return displayOrder; }
    public String getRequiredPermission() { return requiredPermission; }
    public String getModule() { return module; }
    public boolean isEnabled() { return enabled; }
    public boolean isVisible() { return visible; }
}
