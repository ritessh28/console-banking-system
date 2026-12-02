package com.bankingsystem.model;

import com.bankingsystem.util.Money;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;


//all fields are private and final cause it contains the history of transaction so only setters to know the
//history of transaction not getters so values cannot be changed final so cannot be extended
public final class Transaction {
    private final String transactionId;
    private final TransactionType type;
    private final LocalDateTime timestamp;
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;
    private static final DateTimeFormatter FORMAT =DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


    @Override
    public String toString() {
        return transactionId + " | " + timestamp.format(FORMAT) + " | "
                + type + " | " + amount + " | Balance: " + Money.format(balanceAfter);
    }


    //constructor transactionId and timestamp are not accepted because we need to create them manually and manage them
    public  Transaction(TransactionType type, BigDecimal amount,BigDecimal balanceAfter)
    {
        this.type=type;
        this.amount=amount;
        this.balanceAfter=balanceAfter;
        this.transactionId= UUID.randomUUID().toString();
        this.timestamp=LocalDateTime.now();
    }
    //returns getTransactionId
    public String getTransactionId()
    {
        return transactionId;
    }

    //returns amount
    public BigDecimal getAmount() {
        return amount;
    }

    //returns  balanceAfter transaction
    public BigDecimal getBalanceAfter()
    {
        return balanceAfter;
    }
    //return timestamp
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    //return transActionType
    public TransactionType getType()
    {
        return type;
    }
    //returns time stamp in ("yyyy-MM-dd HH:mm:ss") format
    public String getFormattedTimestamp() {
        return timestamp.format(FORMAT);
    }
}
