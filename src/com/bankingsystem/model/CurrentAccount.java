package com.bankingsystem.model;

import com.bankingsystem.exception.InsufficientFundsException;
import com.bankingsystem.exception.InvalidAmountException;
import com.bankingsystem.util.Money;

import java.math.BigDecimal;

//Current Account extends BankAccount to reuse existing methods in BankAccount and implement non-abstract methods
public class CurrentAccount  extends BankAccount {
    //field which hold value of OVERDRAFT_LIMIT(10,000)
    public static final BigDecimal OVERDRAFT_LIMIT = new BigDecimal("10000");

    //constructor which takes 3 parameters and pass those value to its parent constructor to initialize them for further use
    public CurrentAccount(String accountNumber, String accountHolderName, BigDecimal openingBalance) throws InvalidAmountException {
        super(accountNumber, accountHolderName, openingBalance);

    }

    //accept amount needed to withdraw gets the available amount using balance+OVERDRAFT_LIMIT checks if available amount
    // is greater than or equal to required if yes does not throw exception if no  gets the shortfall by how much amount
    // it is unable to withdraw
    @Override
    protected void withdrawAllowed(BigDecimal amount) throws InsufficientFundsException {
        BigDecimal available = getBalance().add(OVERDRAFT_LIMIT);
        if (available.compareTo(amount) < 0) {
            BigDecimal shortfall = amount.subtract(available);
            throw new InsufficientFundsException("Overdraft limit of " + Money.format(OVERDRAFT_LIMIT) + " Exceeded", shortfall);
        }


    }

    //return AccountType
    @Override
    public String getAccountType() {
        return "Current";
    }

    //get rule descriptions for saving account
    @Override
    public String getRuleDescriptions() {
        return "Overdraft Limit: "+ Money.format(OVERDRAFT_LIMIT);
    }

    //provides RemainingLimit information for currentAccount
    @Override
    public String getRemainingLimitInfo()
    {
        BigDecimal remaining=getBalance().add(OVERDRAFT_LIMIT).min(OVERDRAFT_LIMIT);
        return "Remaining overdraft: " + Money.format(remaining);
    }
}
