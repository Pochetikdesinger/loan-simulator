package com.educafinanzas.application.dto;

public record LoanSimulationApiRequest(
        double principal,
        double annualInterestRate,
        int termInMonths
) {}