package com.educafinanzas.application.service;

import com.educafinanzas.application.dto.LoanSimulationApiRequest;
import com.educafinanzas.application.dto.LoanSimulationApiResponse;
import com.educafinanzas.domain.model.LoanRequest;
import com.educafinanzas.domain.model.SimulationResult;
import com.educafinanzas.domain.service.LoanCalculatorService;
import com.educafinanzas.infrastructure.client.BcrpApiClient;
import com.educafinanzas.infrastructure.client.BcrpResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

@ApplicationScoped
public class SimulationUseCase {

    private static final Logger LOG = Logger.getLogger(SimulationUseCase.class);
    private static final double DEFAULT_INFLATION = 3.0; // 3% por defecto

    @Inject
    LoanCalculatorService calculatorService;

    @Inject
    @RestClient
    BcrpApiClient bcrpClient;

    public LoanSimulationApiResponse executeSimulation(LoanSimulationApiRequest apiRequest) {

        double inflationRate = getLatestInflation();

        LoanRequest domainRequest = new LoanRequest(
                apiRequest.principal(),
                apiRequest.annualInterestRate(),
                apiRequest.termInMonths()
        );

        SimulationResult result = calculatorService.calculateFullSimulation(domainRequest, inflationRate);

        String message = String.format("Simulación con inflación anual de %.2f%%", inflationRate);
        return new LoanSimulationApiResponse(message, inflationRate, result);
    }

    private double getLatestInflation() {
        try {
            BcrpResponse response = bcrpClient.getInterannualInflation();
            if (response != null && !response.periods().isEmpty()) {
                String latestInflationStr = response.periods().get(0).values().get(0);
                return Double.parseDouble(latestInflationStr);
            }
        } catch (Exception e) {
            LOG.warn("Fallo al contactar API del BCRP. Usando inflación por defecto.");
        }
        return DEFAULT_INFLATION;
    }
}