package com.bankingsystem.model;

//an enum with fixed set of constants for compile time safety with a string label to represent type of transaction
//by default all enum fields implicitly public static final. and manually we cannon create object of it because class being final
//and implicitly private constructor if we want to add some more constants we can add in this class only
public enum TransactionType {
    DEPOSIT("Deposit"),
    WITHDRAWAL("Withdrawal"),
    TRANSFER_IN("Transfer In"),
    TRANSFER_OUT("Transfer Out"),
    INTEREST_CREDIT("Interest Credit");
    private final String label;
    TransactionType(String label)
    {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
