package com.educafinanzas.application.dto;

import com.educafinanzas.domain.model.SimulationResult;

public record LoanSimulationApiResponse(
        String message,
        double latestInflationRate,
        SimulationResult simulation
) {}