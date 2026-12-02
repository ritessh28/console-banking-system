package com.bankingsystem.app;

import com.bankingsystem.exception.*;
import com.bankingsystem.model.*;
import com.bankingsystem.service.BankService;
import com.bankingsystem.util.Money;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class BankingApp {
    public static void main(String[] args)  {
        Scanner sc=new Scanner(System.in);
        BankService s1=new BankService();
        int  choice = 0;
        do
        {
            int type;
            String accountNumber;
            String amountInput;
            BigDecimal amount;
            BankAccount account;
            BigDecimal balance;
            String inputOpeningBalance;
            BigDecimal openingBalance ;
            String sourceAccountNumber;
            String destinationAccountNumber;
            List<Transaction> transactions;
            int counter=1;
            String info = "";

            System.out.println("1.Create Account\n2.Deposit\n3.Withdraw\n4.Transfer\n5.View Account Details\n" +
                    "6.View Transaction History\n7.List All Account\n8.Apply Interest to All savings account\n" +
                    "9.Exit \n"+"_____________________________________");
            System.out.println("Enter your choice:");
            try {
                choice = Integer.parseInt(sc.nextLine());
            }
            catch (NumberFormatException e)
            {
                System.out.println("Invalid input: choice must be a number");
                choice=0;
            }
            switch (choice)
            {

                case 1:
                    System.out.println("Enter Account Holder Name:");
                    String name=sc.nextLine();
                    System.out.println("Enter Type of Account\n(1.Savings or 2.Current)");
                    try {
                        type = Integer.parseInt(sc.nextLine());
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Invalid account type");
                        break;

                    }
                    AccountType accountType;
                    if(type==1)
                    {
                       accountType=AccountType.SAVINGS;
                    }
                    else if(type==2)
                    {
                        accountType=AccountType.CURRENT;
                    }
                    else
                    {
                        System.out.println("Invalid Account Type");
                        break;
                    }
                    System.out.println("Enter Opening Balance:");
                    inputOpeningBalance=sc.nextLine();
                    try {

                        openingBalance = new BigDecimal(inputOpeningBalance);
                        account=s1.createAccount(name, accountType, openingBalance);
                        System.out.println("Account created successfully with account number "+account.getAccountNumber());

                    }
                    catch (AccountDetailsException|InvalidAmountException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Invalid Balance Amount");
                    }
                    break;
                case 2:
                    System.out.println("Enter Account Number:");
                    accountNumber=sc.nextLine();
                    System.out.println("Enter the Amount for Deposit");
                    amountInput=sc.nextLine();

                    try {

                        amount = new BigDecimal(amountInput);
                         balance=s1.deposit(accountNumber, amount);
                         System.out.println("Updated balance : "+Money.format(balance));
                    }
                    catch (AccountNotFoundException|InvalidAmountException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Please enter a valid number");

                    }
                    break;
                case 3:
                    System.out.println("Enter Account Number:");
                    accountNumber=sc.nextLine();
                    System.out.println("Enter the Amount for withdraw");
                    amountInput=sc.nextLine();
                    try
                    {
                        amount = new BigDecimal(amountInput);
                        balance=s1.withdraw(accountNumber,amount);
                        System.out.println("Updated balance : " + Money.format(balance));
                        account=s1.getAccount(accountNumber);
                        info = account.getRemainingLimitInfo();
                        if(!info.isEmpty())
                        {
                            System.out.println(info);
                        }
                    }
                    catch (InvalidAmountException|AccountNotFoundException e)
                    {
                        System.out.println(e.getMessage());

                    }
                    catch (InsufficientFundsException e)
                    {
                        System.out.println(e.getMessage());
                        System.out.println("Shortfall  :"+Money.format(e.getShortfall()));
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Please enter a valid number");

                    }
                    break;
                case 4:
                    System.out.println("Enter source account number:");
                    sourceAccountNumber=sc.nextLine();
                    System.out.println("Enter destination account number:");
                    destinationAccountNumber=sc.nextLine();
                    System.out.println("Enter amount for transfer:");
                    amountInput=sc.nextLine();
                    try {
                        amount = new BigDecimal(amountInput);
                        s1.transfer(sourceAccountNumber,destinationAccountNumber,amount);
                        System.out.println("Transfer Successful");
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Enter valid amount");

                    }
                    catch (InvalidAmountException|AccountNotFoundException|InsufficientFundsException|AccountDetailsException e)
                    {
                        System.out.println(e.getMessage());


                    }
                    break;
                case 5:
                    System.out.println("Enter account number:");
                    accountNumber=sc.nextLine();
                    try
                    {
                        account=s1.getAccount(accountNumber);
                        System.out.println("Account details are:");
                        System.out.println(account);
                    }
                    catch (AccountNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    System.out.println("Enter account number:");
                    accountNumber=sc.nextLine();
                    try
                    {
                        transactions=s1.getTransactionHistory(accountNumber);
                        if(transactions.isEmpty())
                        {
                            System.out.println("No transactions found");
                        }
                        else
                        {
                            String rowFormat = "%-4s %-10s %-19s %-16s %13s %15s%n";
                            System.out.println("Transaction History:");
                            System.out.printf(rowFormat, "No.", "ID", "Timestamp", "Type", "Amount", "Balance After");
                            System.out.println("-".repeat(82));
                            for(Transaction transaction:transactions)
                            {
                                System.out.printf(rowFormat,
                                        counter,
                                        transaction.getTransactionId().substring(0, 8),
                                        transaction.getFormattedTimestamp(),
                                        transaction.getType().getLabel(),
                                        Money.format(transaction.getAmount()),
                                        Money.format(transaction.getBalanceAfter()));
                                counter++;
                            }
                        }
                    }
                    catch (AccountNotFoundException e)
                    {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 7:
                    List<BankAccount>accounts=s1.getAllAccounts();
                    if(accounts.isEmpty())
                    {
                        System.out.println("No accounts found");
                    }
                    else
                    {
                        System.out.println("All Accounts available are:");
                        for(BankAccount acc:accounts)
                        {
                            System.out.println("Account        : " +counter);
                            System.out.println(acc);
                            System.out.println("----------------------------");
                            counter++;
                        }
                    }
                    break;
                case 8:
                   int count=s1.applyInterestToAllSavings();
                   if(count==0)
                   {
                       System.out.println("No interest applied (already applied this year, or no savings accounts)");
                   }
                   else {
                       System.out.println("Interest applied to " + count + " account");
                   }
                   break;
                case 9:
                    System.out.println("Thank you for using this app");
                    break;

                default:
                     System.out.println("Please enter a valid choice (1-9)");
                     break;
            }



        }while(choice!=9);


        sc.close();
    }
}
