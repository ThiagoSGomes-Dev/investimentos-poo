package org.example;

import java.math.BigDecimal;

class RealEstateFund extends Investment {
    RealEstateFund(String investCode, BigDecimal balance) {
        super(investCode, balance);
    }

    @Override
    public void deposit(BigDecimal value) {
        balance = balance.add(value); // O mesmo que somar o balance += value.
        System.out.println("Investido R$" + value + " em " + investCode);
    }

    @Override
    public void withDrawal(BigDecimal value) {
        // Saldo disponível é maior ou igual ao valor solicitado para resgate.
        if(balance.compareTo(value) >= 0) {
            if (balance.compareTo(value) == 0) {
                balance = balance.subtract(value); // saldo = saldo - valor;
                System.out.println("Resgatado R$" + value + " de " + investCode);
            } else {
                System.out.println("So é permitido sacar todo o valor do fundo!");
            }
        } else {
            System.out.println("Saldo insuficiente para resgate!");
        }
    }
}
