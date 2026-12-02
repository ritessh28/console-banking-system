package com.bankingsystem.model;

import com.bankingsystem.exception.InsufficientFundsException;
import com.bankingsystem.exception.InvalidAmountException;
import com.bankingsystem.util.Money;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

//SavingsAccount extends BankAccount to reuse existing methods in BankAccount and implement non-abstract methods
public class SavingsAccount extends BankAccount {

    //field which contain value of minimum balance
    private static final BigDecimal MINIMUM_BALANCE=new BigDecimal("1000");
    private Integer lastInterestYear=null;
    private static final BigDecimal INTEREST_RATE=new BigDecimal("4");
    //constructor which takes 3 parameters and pass those value to its parent constructor to initialize them for further use
    public SavingsAccount(String accountNumber, String accountHolderName,  BigDecimal openingBalance)
            throws InvalidAmountException
    {
        super(accountNumber, accountHolderName, openingBalance);
        //check is opening balance is greater than minimum balance
        if(getBalance().compareTo(MINIMUM_BALANCE)<0)
        {
            throw new InvalidAmountException("savings account requires a minimum opening deposit of "
                    +"\u20b9"+MINIMUM_BALANCE);

        }
    }

    //override which applies interest according to saving account rules
    @Override
    public boolean applyInterest()
    {
        return calculateAndApplyInterest();
    }


    //checks for some validation if successful apply interest to savings account and if not then return false
    public boolean calculateAndApplyInterest()
    {
         int  currentYear= LocalDateTime.now().getYear();
         if(lastInterestYear!=null&&lastInterestYear.equals(currentYear))
         {
             return false;
         }

              BigDecimal interest=getBalance().multiply(INTEREST_RATE).divide(new BigDecimal("100"),2, RoundingMode.HALF_UP);
              credit(interest,TransactionType.INTEREST_CREDIT);
              lastInterestYear=currentYear;
              return true;

    }

    //accept amount and checks if available amount is greater than or equal to required if yes then does not throw any exception
    // if no then gets the shortfall by how much amount  it is unable to withdraw and throws exception
    @Override
    protected void withdrawAllowed(BigDecimal amount) throws  InsufficientFundsException
    {
        BigDecimal available=getBalance().subtract(MINIMUM_BALANCE);
        if(available.compareTo(amount)<0)
        {
            BigDecimal shortfall=amount.subtract(available);
            throw new InsufficientFundsException("Minimum balance of \u20b9%.2f" + MINIMUM_BALANCE + " must be maintained",shortfall);
        }
    }

    //return AccountType
    @Override
    public String getAccountType() {
        return "Savings";
    }

    //get rule descriptions for saving account
    @Override
    public String getRuleDescriptions() {
        return "Minimum Balance: " +Money.format(MINIMUM_BALANCE);
    }
}
