package com.aurora.bank.organization;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "business_units")
public class BusinessUnit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "legal_entity_id", nullable = false)
    private LegalEntity legalEntity;

    @Column(nullable = false)
    private String code;

    @Column(nullable = false)
    private String name;

    private Instant createdAt;

    public BusinessUnit() {
        this.createdAt = Instant.now();
    }

    public BusinessUnit(LegalEntity legalEntity, String code, String name) {
        this.legalEntity = legalEntity;
        this.code = code;
        this.name = name;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LegalEntity getLegalEntity() { return legalEntity; }
    public void setLegalEntity(LegalEntity legalEntity) { this.legalEntity = legalEntity; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
