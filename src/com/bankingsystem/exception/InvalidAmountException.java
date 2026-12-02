package com.bankingsystem.exception;


//throws Exception when amount is lower than zero and does not satisfy banking requirements
public class InvalidAmountException extends BankingException {
    public InvalidAmountException(String msg)
    {
        super(msg);

    }

}
