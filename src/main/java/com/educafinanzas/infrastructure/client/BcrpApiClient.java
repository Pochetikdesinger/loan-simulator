package com.educafinanzas.infrastructure.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/")
// CAMBIO AQUÍ: Usamos guion en lugar de punto para evitar errores
@RegisterRestClient(configKey = "bcrp-api")
public interface BcrpApiClient {

    @GET
    @Path("/series/mensual/PN01270PM")
    @Produces(MediaType.APPLICATION_JSON)
    BcrpResponse getInterannualInflation();
}