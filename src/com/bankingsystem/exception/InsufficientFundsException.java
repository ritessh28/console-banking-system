package com.bankingsystem.exception;

import java.math.BigDecimal;

//throws Exception when money  fund is less than the required amount and even carries shortfall to show how much was missing
public class InsufficientFundsException extends BankingException{
    private final BigDecimal shortfall;
    public InsufficientFundsException(String msg, BigDecimal shortfall)
    {
        super(msg);
        this.shortfall=shortfall;
    }
    public BigDecimal getShortfall()
    {
        return shortfall;
    }
}
