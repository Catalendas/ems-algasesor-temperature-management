package com.algaworks.algasensors.device.management.api.client.impl;

import com.algaworks.algasensors.device.management.api.client.SensorMonitoringClient;
import com.algaworks.algasensors.device.management.api.client.SensorMonitoringClientBadGetewayException;
import io.hypersistence.tsid.TSID;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class SensorMonitoringClientImpl implements SensorMonitoringClient {

    private final RestClient restClient;

    public SensorMonitoringClientImpl(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.baseUrl("http://localhost:8082")
                .defaultStatusHandler(HttpStatusCode::isError, ((request, response) -> {
                    throw new SensorMonitoringClientBadGetewayException();
                }))
                .build();
    }

    @Override
    public void enableMonitoring(TSID id) {
        restClient.put()
                .uri("/api/sensors/{sensoriId}/monitoring/enable", id)
                .retrieve()
                .toBodilessEntity();
    }

    @Override
    public void disableMonitoring(TSID id) {
        restClient.delete()
                .uri("/api/sensors/{sensoriId}/monitoring/enable", id)
                .retrieve()
                .toBodilessEntity();
    }
}
