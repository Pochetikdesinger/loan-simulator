package com.educafinanzas.domain.service;

import com.educafinanzas.domain.model.AmortizationPayment;
import com.educafinanzas.domain.model.LoanRequest;
import com.educafinanzas.domain.model.ProjectedPayment;
import com.educafinanzas.domain.model.SimulationResult;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class LoanCalculatorService {

    public SimulationResult calculateFullSimulation(LoanRequest request, double annualInflationRate) {
        List<AmortizationPayment> amortizationTable = calculateAmortization(request);
        double tcea = calculateTCEA(request.annualInterestRate());
        List<ProjectedPayment> projectedPayments = calculateProjectedValues(amortizationTable, annualInflationRate);

        return new SimulationResult(amortizationTable, projectedPayments, tcea);
    }

    private List<AmortizationPayment> calculateAmortization(LoanRequest request) {
        List<AmortizationPayment> table = new ArrayList<>();
        double monthlyRate = (request.annualInterestRate() / 100) / 12;
        double monthlyPayment = calculateMonthlyPayment(request.principal(), monthlyRate, request.termInMonths());
        double remainingBalance = request.principal();

        for (int month = 1; month <= request.termInMonths(); month++) {
            double interestPaid = remainingBalance * monthlyRate;
            double principalPaid = monthlyPayment - interestPaid;
            remainingBalance = remainingBalance - principalPaid;
            if (remainingBalance < 0) remainingBalance = 0;
            table.add(new AmortizationPayment(month, monthlyPayment, principalPaid, interestPaid, remainingBalance));
        }
        return table;
    }

    private double calculateMonthlyPayment(double principal, double monthlyRate, int termInMonths) {
        if (monthlyRate == 0) return principal / termInMonths;
        double factor = Math.pow(1 + monthlyRate, termInMonths);
        return principal * (monthlyRate * factor) / (factor - 1);
    }

    private double calculateTCEA(double annualInterestRate) {
        double monthlyRate = (annualInterestRate / 100) / 12;
        return (Math.pow(1 + monthlyRate, 12) - 1) * 100;
    }

    private List<ProjectedPayment> calculateProjectedValues(List<AmortizationPayment> amortizationTable, double annualInflationRate) {
        List<ProjectedPayment> projections = new ArrayList<>();
        double inflation = annualInflationRate / 100;
        for (AmortizationPayment payment : amortizationTable) {
            double timeInYears = (double) payment.month() / 12.0;
            double projectedValue = payment.monthlyPayment() / Math.pow(1 + inflation, timeInYears);
            projections.add(new ProjectedPayment(payment.month(), payment.monthlyPayment(), projectedValue));
        }
        return projections;
    }
}