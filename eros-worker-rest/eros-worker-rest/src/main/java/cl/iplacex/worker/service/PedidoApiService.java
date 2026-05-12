package cl.iplacex.worker.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import cl.iplacex.worker.config.WorkerProperties;
import cl.iplacex.worker.model.PedidoRequest;

@Service
public class PedidoApiService {

    private final RestTemplate restTemplate;
    private final WorkerProperties properties;

    public PedidoApiService(RestTemplate restTemplate, WorkerProperties properties) {
        this.restTemplate = restTemplate;
        this.properties = properties;
    }

    public boolean registrarPedido(PedidoRequest pedido) {
        ResponseEntity<String> response = restTemplate.postForEntity(
                properties.pedidoApiUrl(),
                pedido,
                String.class
        );
        return response.getStatusCode().is2xxSuccessful();
    }
}