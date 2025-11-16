package com.educafinanzas.infrastructure.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BcrpPeriod(
        String name,
        List<String> values
) {}