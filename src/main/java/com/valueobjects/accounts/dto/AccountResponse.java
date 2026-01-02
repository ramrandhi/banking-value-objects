package com.valueobjects.accounts.dto;

import com.valueobjects.accounts.enums.AccountStatus;

public record AccountResponse(Long accountId, String status) {
	public AccountResponse(Long accountId, AccountStatus status) {
        this(accountId, status.name());
    }
}
