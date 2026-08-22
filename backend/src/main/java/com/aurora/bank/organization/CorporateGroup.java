package com.aurora.bank.organization;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "corporate_groups")
public class CorporateGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String name;

    private String taxId;
    private String headquarterCountry;
    private Instant createdAt;

    public CorporateGroup() {
        this.createdAt = Instant.now();
    }

    public CorporateGroup(String code, String name, String taxId, String headquarterCountry) {
        this.code = code;
        this.name = name;
        this.taxId = taxId;
        this.headquarterCountry = headquarterCountry;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTaxId() { return taxId; }
    public void setTaxId(String taxId) { this.taxId = taxId; }
    public String getHeadquarterCountry() { return headquarterCountry; }
    public void setHeadquarterCountry(String headquarterCountry) { this.headquarterCountry = headquarterCountry; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
