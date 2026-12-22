package dev.lpa;

import java.math.BigDecimal;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        double policyAmount = 10_000_000;
        int beneficiaries = 3;
        float percentageFloat = 1.0f / beneficiaries;
        double percentage = 1.0/beneficiaries;

        System.out.println("payout = " + percentageFloat);
        System.out.println("payout = " + percentage);

        double toTotalUsingFloat = policyAmount -
                ((policyAmount * percentageFloat) * beneficiaries);
        System.out.println("total using float = " + toTotalUsingFloat);

        double total = policyAmount -
                ((policyAmount * percentage) * beneficiaries);
        System.out.println("total = " + total);


        String[] tests = {"15.456", "8", "10000.000000001", ".123"};

        BigDecimal[] bds = new BigDecimal[tests.length];
        Arrays.setAll(bds, i -> new BigDecimal(tests[i]));

        for (BigDecimal bd : bds) {
            System.out.println(bd + " " + bd.unscaledValue() + " " + bd.scale() + " " + bd.precision());
        }


        // for big decimals , it is recommended to use string constructors

    }
}
