package com.valueobjects.transfer.entity;

import java.time.Instant;
import java.util.UUID;

import com.valueobjects.transfer.enums.SagaState;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transfer_saga")
public class TransferSaga {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID referenceId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SagaState state;

    @Column(nullable = false)
    private Instant updatedAt;

    // ✅ REQUIRED by JPA
    protected TransferSaga() {
    }

    public TransferSaga(UUID referenceId, SagaState state) {
        this.referenceId = referenceId;
        this.state = state;
        this.updatedAt = Instant.now();
    }

    public void updateState(SagaState state) {
        this.state = state;
        this.updatedAt = Instant.now();
    }

    public UUID getReferenceId() {
        return referenceId;
    }

    public SagaState getState() {
        return state;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}

