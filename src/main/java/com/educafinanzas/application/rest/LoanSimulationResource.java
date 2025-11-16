package com.educafinanzas.application.rest;

import com.educafinanzas.application.dto.LoanSimulationApiRequest;
import com.educafinanzas.application.dto.LoanSimulationApiResponse;
import com.educafinanzas.application.service.SimulationUseCase;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/v1/simulate")
public class LoanSimulationResource {

    @Inject
    SimulationUseCase simulationUseCase;

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response simulateLoan(LoanSimulationApiRequest request) {
        if (request == null || request.principal() <= 0 || request.termInMonths() <= 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\":\"Datos de entrada inválidos\"}")
                    .build();
        }
        LoanSimulationApiResponse response = simulationUseCase.executeSimulation(request);
        return Response.ok(response).build();
    }
}