package com.educafinanzas.domain.model;

public record AmortizationPayment(
        int month,
        double monthlyPayment,
        double principalPaid,
        double interestPaid,
        double remainingBalance
) {}