package com.ubsblast.resources;

import com.ubsblast.UbsBlastClient;
import com.ubsblast.http.HttpMethod;
import com.ubsblast.model.HealthReadyResponse;
import com.ubsblast.model.HealthResponse;

/** Health resource — connectivity and readiness probes. */
public final class HealthResource {
    private final UbsBlastClient client;

    public HealthResource(UbsBlastClient client) {
        this.client = client;
    }

    /** General health (also returns the running version). */
    public HealthResponse check() {
        return client.request(HttpMethod.GET, "/api/health", null, null, HealthResponse.class);
    }

    /** Kubernetes liveness probe. */
    public HealthResponse live() {
        return client.request(HttpMethod.GET, "/api/health/live", null, null, HealthResponse.class);
    }

    /** Kubernetes readiness probe — checks both DB connections. */
    public HealthReadyResponse ready() {
        return client.request(HttpMethod.GET, "/api/health/ready", null, null, HealthReadyResponse.class);
    }
}
