package com.educafinanzas.domain.model;

import java.util.List;

public record SimulationResult(
        List<AmortizationPayment> amortizationTable,
        List<ProjectedPayment> projectedPayments,
        double tcea
) {}