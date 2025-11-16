package com.educafinanzas.domain.model;

public record ProjectedPayment(
        int month,
        double monthlyPayment,
        double projectedValue
) {}