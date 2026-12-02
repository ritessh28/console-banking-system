package com.bankingsystem.exception;

//throws Exception when jvm  is unable to find Account with specified Account Number
public class AccountNotFoundException extends BankingException{

        public AccountNotFoundException(String msg)
        {
            super(msg);
        }

}

