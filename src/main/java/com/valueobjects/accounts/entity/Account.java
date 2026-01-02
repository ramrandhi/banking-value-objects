package com.valueobjects.accounts.entity;

import java.math.BigDecimal;
import java.time.Instant;

import com.valueobjects.accounts.enums.AccountStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;

@Entity
@Table(name = "accounts", uniqueConstraints = { @UniqueConstraint(columnNames = "user_id") })
public class Account {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "user_id", nullable = false, unique = true, updatable = false)
	private Long userId;
	@Column(name = "balance", precision = 19, scale = 2)
	private BigDecimal balance;
	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false)
	private AccountStatus status;
	@Version
	@Column(name = "version")
	private Long version;
	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;
	@Column(name = "updated_at", nullable = false)
	private Instant updatedAt;
	@Column(name = "failed_attempts", nullable = false)
	private int failedAttempts;

	protected Account() {
	}

	public static Account createForUser(Long userId) {
		Account account = new Account();
		account.userId = userId;
		account.balance = BigDecimal.ZERO;
		account.status = AccountStatus.ACTIVE;
		account.failedAttempts = 0;
		account.createdAt = Instant.now();
		account.updatedAt = Instant.now();
		return account;
	}

	public void debit(BigDecimal amount) {
		validateActive();
		validateAmount(amount);
		if (balance.compareTo(amount) < 0) {
			recordFailure();
			throw new IllegalStateException("Insufficient balance");
		}
		this.balance = this.balance.subtract(amount);
		resetFailures();
	}

	public void credit(BigDecimal amount) {
		this.balance = this.balance.add(amount);
	}

	private void validateActive() {
		if (this.status != AccountStatus.ACTIVE) {
			throw new IllegalStateException("Account is not active");
		}
	}

	private void validateAmount(BigDecimal amount) {
		if (amount == null || amount.signum() <= 0) {
			throw new IllegalStateException("Amount must be positive");
		}
	}

	public void recordFailure() {
		this.failedAttempts++;

		if (this.failedAttempts >= 3) {
			freeze();
		}
	}
	
	public void freeze() {
	    if (this.status != AccountStatus.ACTIVE) {
	        throw new IllegalStateException("Only active accounts can be frozen");
	    }
	    this.status = AccountStatus.FROZEN;
	}

	public void unfreeze() {
	    if (this.status != AccountStatus.FROZEN) {
	        throw new IllegalStateException("Account is not frozen");
	    }
	    this.status = AccountStatus.ACTIVE;
	}

	public void close() {
	    if (this.status == AccountStatus.CLOSED) {
	        throw new IllegalStateException("Account already closed");
	    }
	    if (balance.signum() != 0) {
	        throw new IllegalStateException("Account balance must be zero");
	    }
	    this.status = AccountStatus.CLOSED;
	}

	public void resetFailures() {
		this.failedAttempts = 0;
	}

	public Long getId() {
		return id;
	}

	public Long getUserId() {
		return userId;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public AccountStatus getStatus() {
		return status;
	}

	public Long getVersion() {
		return version;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public Integer getFailedAttempts() {
		return failedAttempts;
	}
}
