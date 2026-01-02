package com.valueobjects.transfer.dto;

import java.math.BigDecimal;

public class TransferRequest {
	Long toAccountId;
	BigDecimal amount;

	public Long getToAccountId() {
		return toAccountId;
	}

	public void setToAccountId(Long toAccountId) {
		this.toAccountId = toAccountId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

}
