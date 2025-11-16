package com.educafinanzas.domain.model;

public record LoanRequest(
        double principal,
        double annualInterestRate,
        int termInMonths
) {}