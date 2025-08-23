package org.example;

import java.math.BigDecimal;

abstract class Investment {
    protected String investCode;
    protected BigDecimal balance;

    Investment(String investCode, BigDecimal balance) {
        this.investCode = investCode;
        this.balance = balance;
    }

    public abstract void deposit(BigDecimal value);
    public abstract void withDrawal(BigDecimal value);

    public void displayBalance() {
        System.out.println("Investido R$" + balance + " em " + investCode);
    }
}
