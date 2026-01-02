package com.valueobjects.transfer.entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(
    name = "idempotency_keys",
    indexes = {
        @Index(name = "idx_idempotency_key", columnList = "idempotency_key")
    }
)
public class IdempotencyKey {

	@Id
    @Column(name = "idempotency_key", length = 128)
    private String key;

	@Column(name = "reference_id", nullable = false, length = 36)
	private UUID referenceId;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    protected IdempotencyKey() {}

    @PrePersist
    void onCreate() {
        this.createdAt = Instant.now();
    }
	
	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public UUID getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(UUID referenceId) {
		this.referenceId = referenceId;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
	
	@Override
	public boolean equals(Object o) {
	    if (this == o) return true;
	    if (!(o instanceof IdempotencyKey)) return false;
	    return key.equals(((IdempotencyKey) o).key);
	}

	@Override
	public int hashCode() {
	    return key.hashCode();
	}
}
