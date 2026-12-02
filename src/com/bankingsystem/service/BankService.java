package com.bankingsystem.service;

import com.bankingsystem.exception.AccountDetailsException;
import com.bankingsystem.exception.AccountNotFoundException;
import com.bankingsystem.exception.InsufficientFundsException;
import com.bankingsystem.exception.InvalidAmountException;
import com.bankingsystem.model.*;

import java.math.BigDecimal;
import java.util.*;

//Main operation class which handles all Banking operations such as AccountCreation, deposits, withdrawals,
//transfers and viewing transaction history overall operations needed for BankingService does not print anything
//on console just operation specific class
public class BankService {

    //map which holds all types of bank account in a particular BankService identified by a unique accountNumber
    private final Map<String, BankAccount> accountMap=new HashMap<>();

    //Contains PREFIX which should be combined with a number
    private static final String PREFIX="ACC";

    //initial value which gets combined with PREFIX and automatically increments after an account is created
    private int accountCounter=1001;

    //generates accountNumber by concatenating PREFIX with a unique  number
    private  String generateAccountNumber()
    {
        return PREFIX+accountCounter;

    }

    //validates required fields before creating account and throws exception if validation fails . uses switch
    //to know the account type and create specific type of account based on the expression and adds the
    //entry in map with unique account number and specific account object and even increment the accountCounter only
    // if the  creation of account is successful otherwise wont increment so next time different account number may be generated

    public BankAccount createAccount
            (String accountHolderName, AccountType accountType, BigDecimal openingBalance)
            throws AccountDetailsException, InvalidAmountException {
        if(accountHolderName==null||accountHolderName.isBlank()||accountType==null)
        {
            throw  new AccountDetailsException("Invalid account holder name or account type is invalid");
        }
        String accountNumber=generateAccountNumber();
        BankAccount account;
        switch (accountType)
        {
            case SAVINGS:
                account=new SavingsAccount(accountNumber,accountHolderName,openingBalance);
                break;
            case CURRENT:
                account=new CurrentAccount(accountNumber,accountHolderName,openingBalance);
                break;
            default:
                throw new AccountDetailsException("Unknown account type");


        }
        accountMap.put(accountNumber,account);
        accountCounter++;
        return accountMap.get(accountNumber);

    }

    //accept accountNumber performs some validations if validation fails throws exception otherwise first it trims()
    //the accountNumber and convert it to UpperCase due to case sensitivity problem and returns it if found
    //otherwise throws exception
    private BankAccount findAccount(String accountNumber) throws AccountNotFoundException {
        if(accountNumber==null)
        {
            throw new AccountNotFoundException("Invalid account number");
        }
        String normalized=accountNumber.trim().toUpperCase();
        BankAccount account=accountMap.get(normalized);
        if(account==null)
        {
            throw new AccountNotFoundException("Account "+normalized+" not found");
        }
         return account;
    }

    //accepts accountNumber and amount and calls findAccount for validation if fails throws exception or deposits
    //the money and return remaining balance
    public BigDecimal deposit(String accountNumber,BigDecimal amount) throws AccountNotFoundException, InvalidAmountException {
        BankAccount account=findAccount(accountNumber);
        account.deposit(amount);
        return account.getBalance();

    }
    //accepts accountNumber and amount and calls findAccount for validation if fails throws exception or withdraws
    //the money and return remaining balance
    public BigDecimal withdraw(String accountNumber,BigDecimal amount) throws AccountNotFoundException, InvalidAmountException, InsufficientFundsException {
        BankAccount account=findAccount(accountNumber);
        account.withdraw(amount);
        return account.getBalance();
    }

    //(transfer money from one account to another account) accepts both sender and receivers account number performs
    //validation if successful record the transaction deduct and add money in current balance based on sender and receiver
    //otherwise throws exception
    public void transfer(String fromAccountNumber,String toAccountNumber,BigDecimal amount) throws AccountNotFoundException, InvalidAmountException, InsufficientFundsException, AccountDetailsException {

        BankAccount fromAccount = findAccount(fromAccountNumber);
        BankAccount toAccount = findAccount(toAccountNumber);
        if (fromAccount.getAccountNumber().equals(toAccount.getAccountNumber())) {
            throw new AccountDetailsException("Cannot transfer to the same account");
        }
        fromAccount.transferOut(amount);
        try {
            toAccount.transferIn(amount);
        } catch (InvalidAmountException e) {
            fromAccount.transferIn(amount);    // refund the source
            throw e;
        }
    }


    //returns the history/record of transaction of a particular bank account
    public List<Transaction> getTransactionHistory(String accountNumber) throws AccountNotFoundException {
        BankAccount account=findAccount(accountNumber);
        return account.getTransactionHistory();
    }

    //returns the bankAccount based on the accountNumber if unable to find throws exception
   public  BankAccount getAccount(String accountNumber) throws AccountNotFoundException {
       return findAccount(accountNumber);
    }

    //returns all account present in a bankService in list format
    public List<BankAccount> getAllAccounts()  {
        List<BankAccount>accountList=new ArrayList<>(accountMap.values());
        return Collections.unmodifiableList(accountList);

    }

    //applies interest to all saving account first validates then apply
    public int applyInterestToAllSavings()
    {
        int count=0;
        for(BankAccount account:accountMap.values())
        {
            if(account.applyInterest())
            {
                count++;
            }

        }
        return count;

    }
}
