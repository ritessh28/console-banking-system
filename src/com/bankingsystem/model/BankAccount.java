package com.bankingsystem.model;

import com.bankingsystem.exception.InsufficientFundsException;
import com.bankingsystem.exception.InvalidAmountException;
import com.bankingsystem.util.Money;

import java.math.BigDecimal;
import java.util.*;


//abstract because withdraw() and accountType  getRuleDescriptions() differs based on account. type balance is private so it is changed only
//through debit and credit and some common non-abstract methods which works same  for  different account type can change also
//using @Override
public abstract class BankAccount {
    private final  String accountNumber;
    private final String accountHolderName;
    private final List<Transaction> transactions=new ArrayList<>();
    private  BigDecimal balance=BigDecimal.ZERO;
    //constructor which takes 3 parameters and throws InvalidAmountException if opening balance is null or lower than 0
    //and even records a transaction in list as deposit if amount >0 when opening an account
    public BankAccount(String accountNumber, String accountHolderName,  BigDecimal openingBalance) throws InvalidAmountException {
        this.accountNumber=accountNumber;
        this.accountHolderName=accountHolderName;
        if(openingBalance==null||openingBalance.compareTo(BigDecimal.ZERO)<0)
        {
            throw new InvalidAmountException("opening balance can not be negative or null");

        }
        if(openingBalance.compareTo(BigDecimal.ZERO)>0) {
            credit(openingBalance, TransactionType.DEPOSIT);
        }
    }

    @Override
    public String toString() {
        return "Account Number : " + accountNumber + "\n" +
                "Holder Name    : " + accountHolderName + "\n" +
                "Balance        : " + Money.format(balance)+"\n"+
                "Account Type   : " + getAccountType() + "\n"+
                "Rule           : " + getRuleDescriptions();
    }

    //accepts amount validates amount and even add/credits the opening balance amount in currentBalance
    public void deposit(BigDecimal amount) throws InvalidAmountException {
        validateAmount(amount);
        credit(amount,TransactionType.DEPOSIT);

    }

    //protected because only subclass account type should be able to call this method
    //checks if the amount is greater than zero and is not null otherwise throws InvalidAmountException
    protected void validateAmount(BigDecimal amount) throws InvalidAmountException
    {
        if((amount==null)||(amount.compareTo(BigDecimal.ZERO)<=0))
        {
            throw new InvalidAmountException("Amount should be greater than zero");

        }

    }

    //takes amount to maintain balance by deducting balance=balance-amt and Transaction type to record
    // a transaction is list

    protected final void debit(BigDecimal amount,TransactionType type)
    {
        this.balance=this.balance.subtract(amount);
        transactions.add(new Transaction(type,amount,this.balance));
    }

    //takes amount to maintain balance by adding balance=balance+amt and Transaction type to record
    // a transaction is list
    protected final void credit(BigDecimal amount,TransactionType type)
    {
        this.balance=this.balance.add(amount);
        transactions.add(new Transaction(type,amount,this.balance));
    }

    //return balance
    public BigDecimal getBalance() {
        return balance;
    }

    //return AccountHolderName
    public String getAccountHolderName() {
        return accountHolderName;
    }

    //return accountNumber
    public String getAccountNumber() {
        return accountNumber;
    }

    //return a Unmodifiable list of transactions stored in them
    public List<Transaction> getTransactionHistory()
    {
        return Collections.unmodifiableList(transactions);
    }

    // accepts amount performs validation in amount through validateAmount and based on the specific accountType calls it
    //withdrawAllowed method for validation if successful deduct the balance based on amount using debit
    public  void withdraw(BigDecimal amount) throws InsufficientFundsException, InvalidAmountException {
        validateAmount(amount);
        withdrawAllowed(amount);
        debit(amount,TransactionType.WITHDRAWAL);
    }
    //accepts amount performs validation in amount through validateAmount if successful adds the amount in
    //the current balance(credit)
    public void transferIn(BigDecimal amount) throws InvalidAmountException {
        validateAmount(amount);
        credit(amount,TransactionType.TRANSFER_IN);
    }

    // accepts amount performs validation in amount through validateAmount and based on the specific accountType calls it
    //withdrawAllowed method for validation if successful deduct the balance based on amount using (debit)
    public void transferOut(BigDecimal amount) throws InvalidAmountException, InsufficientFundsException {
        validateAmount(amount);
        withdrawAllowed(amount);
        debit(amount,TransactionType.TRANSFER_OUT);
    }

    //abstract method which defines different account types (subclasses)should define its owm specific way to allow withdrawal of money
    protected abstract void withdrawAllowed(BigDecimal amount) throws  InsufficientFundsException;

    //return accountType
    public abstract String getAccountType();

    //by default returns false because in current account interest is not applied
    //override available in savings account for its interest specific needs
    public boolean applyInterest()
    {
        return false;
    }

    public abstract String getRuleDescriptions();


    //by default returns empty string because in savings  account there is no remaining limit information
    //override available in current account which returns a string with remaining limit information
    public String getRemainingLimitInfo()
    {
        return "";
    }
}
