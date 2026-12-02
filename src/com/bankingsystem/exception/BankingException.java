package com.bankingsystem.exception;

//Parent/Base Exception for all other sub/child Exceptions so we can use subclass using multi catch block,
//and even it becomes easy when we want to add new Exceptions in future and even one parent exception can handle every banking error
//if it extends this parent Exception
public class BankingException extends Exception {
    public BankingException(String msg)
    {
        super(msg);

    }
}
