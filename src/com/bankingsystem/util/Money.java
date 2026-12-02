package com.bankingsystem.util;

import java.math.BigDecimal;

//Utility class which has a method that takes amount as parameter which needs to be displayed in proper format
//in simple this method accepts amount and  returns proper format
public final class Money
{
    private Money() { }

    public static String format(BigDecimal amount)
    {
        if(amount.compareTo(BigDecimal.ZERO)<0)
        {
           return  "-" + String.format("\u20b9%.2f", amount.abs());

        }
        return String.format("\u20b9%.2f", amount);
    }
}