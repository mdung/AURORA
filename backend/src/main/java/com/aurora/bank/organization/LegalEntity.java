package com.aurora.bank.organization;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "legal_entities")
public class LegalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "group_id", nullable = false)
    private CorporateGroup group;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String name;

    private String registrationNumber;
    private String country;
    private String baseCurrency;
    private Instant createdAt;

    public LegalEntity() {
        this.createdAt = Instant.now();
    }

    public LegalEntity(CorporateGroup group, String code, String name, String registrationNumber, String country, String baseCurrency) {
        this.group = group;
        this.code = code;
        this.name = name;
        this.registrationNumber = registrationNumber;
        this.country = country;
        this.baseCurrency = baseCurrency;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public CorporateGroup getGroup() { return group; }
    public void setGroup(CorporateGroup group) { this.group = group; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getBaseCurrency() { return baseCurrency; }
    public void setBaseCurrency(String baseCurrency) { this.baseCurrency = baseCurrency; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
