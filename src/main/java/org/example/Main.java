package org.example;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        // HGLG11
        RealEstateFund realEstateFundHG = new RealEstateFund("HGLG11", new BigDecimal("200"));
        realEstateFundHG.deposit(new BigDecimal("10.0"));
        System.out.println(realEstateFundHG.balance);

        realEstateFundHG.withDrawal(new BigDecimal("210"));
        System.out.println(realEstateFundHG.balance);

        // APEX
        RealEstateFund realEstateFundAP = new RealEstateFund("APEX", new BigDecimal("0"));
        realEstateFundAP.deposit(new BigDecimal("100"));
        System.out.println(realEstateFundAP.balance);

        realEstateFundAP.withDrawal(new BigDecimal("10"));
        System.out.println(realEstateFundAP.balance);
    }
}