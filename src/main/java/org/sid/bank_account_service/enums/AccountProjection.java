package org.sid.bank_account_service.enums;

import org.sid.bank_account_service.entities.BankAccount;
import org.springframework.data.rest.core.config.Projection;

@Projection(types = BankAccount.class, name = "p1" )
public interface AccountProjection {
    public String getId();
    public AccountType getType();
    public Double getBalance();
 }
