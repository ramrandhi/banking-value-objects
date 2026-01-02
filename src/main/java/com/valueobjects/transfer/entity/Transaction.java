package com.valueobjects.transfer.entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import com.valueobjects.transfer.enums.EntryType;
import com.valueobjects.transfer.enums.TransactionStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transactions")
public class Transaction {

	@Id
	private UUID id;

	@Column(nullable = false)
	private UUID referenceId; // same for debit + credit

	@Column(nullable = false)
	private Long accountId;

	@Column(nullable = false, precision = 19, scale = 4)
	private BigDecimal amount;

	@Enumerated(EnumType.STRING)
	private EntryType entryType; // DEBIT or CREDIT

	@Enumerated(EnumType.STRING)
	private TransactionStatus status;

	private Instant createdAt;
	
	protected Transaction() {}

	public Transaction(UUID id, UUID referenceId, Long accountId, BigDecimal amount, EntryType entryType,
			TransactionStatus status, Instant createdAt) {
		super();
		this.id = id;
		this.referenceId = referenceId;
		this.accountId = accountId;
		this.amount = amount;
		this.entryType = entryType;
		this.status = status;
		this.createdAt = createdAt;
	}

	public static Transaction debit(UUID refId, Long accountId, BigDecimal amount) {

		return new Transaction(UUID.randomUUID(), refId, accountId, amount, EntryType.DEBIT, TransactionStatus.PENDING,
				Instant.now());
	}

	public static Transaction credit(UUID refId, Long accountId, BigDecimal amount) {

		return new Transaction(UUID.randomUUID(), refId, accountId, amount, EntryType.DEBIT, TransactionStatus.PENDING,
				Instant.now());
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public UUID getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(UUID referenceId) {
		this.referenceId = referenceId;
	}

	public Long getAccountId() {
		return accountId;
	}

	public void setAccountId(Long accountId) {
		this.accountId = accountId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public EntryType getEntryType() {
		return entryType;
	}

	public void setEntryType(EntryType entryType) {
		this.entryType = entryType;
	}

	public TransactionStatus getStatus() {
		return status;
	}

	public void setStatus(TransactionStatus status) {
		this.status = status;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
}
