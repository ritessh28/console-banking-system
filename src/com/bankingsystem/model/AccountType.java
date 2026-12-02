package com.bankingsystem.model;

//enum which defines type of account for compile safety and even in future if we want to add different type
//we can add it here and some changes in bankService in switch while creatingAccount before that we need to
//create a model for that account
public enum AccountType {
    SAVINGS(),
    CURRENT();
}
