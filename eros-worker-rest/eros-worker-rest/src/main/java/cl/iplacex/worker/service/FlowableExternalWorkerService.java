package cl.iplacex.worker.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import cl.iplacex.worker.config.WorkerProperties;
import cl.iplacex.worker.model.PedidoRequest;

@Service
public class FlowableExternalWorkerService {

    private final RestTemplate restTemplate;
    private final WorkerProperties properties;
    private final PedidoApiService pedidoApiService;

    public FlowableExternalWorkerService(
            RestTemplate restTemplate,
            WorkerProperties properties,
            PedidoApiService pedidoApiService
    ) {
        this.restTemplate = restTemplate;
        this.properties = properties;
        this.pedidoApiService = pedidoApiService;
    }

    @Scheduled(fixedDelay = 10000)
    public void pollExternalJobs() {
        try {
            String acquireUrl = properties.flowableBaseUrl() + "/external-worker-jobs/acquire";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBasicAuth(properties.username(), properties.password());

            Map<String, Object> body = Map.of(
                    "workerId", properties.workerId(),
                    "maxJobs", 1,
                    "topics", List.of(
                            Map.of(
                                    "topicName", properties.topic(),
                                    "lockDuration", 60000
                            )
                    )
            );

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

            ResponseEntity<List> response = restTemplate.exchange(
                    acquireUrl,
                    HttpMethod.POST,
                    request,
                    List.class
            );

            List<Map<String, Object>> jobs = response.getBody();
            if (jobs == null || jobs.isEmpty()) {
                return;
            }

            Map<String, Object> job = jobs.get(0);
            String jobId = String.valueOf(job.get("id"));

            PedidoRequest pedido = new PedidoRequest(
                    "Juan Perez",
                    "WhatsApp",
                    "Impresion de 50 tarjetas",
                    "Media",
                    "2026-04-20"
            );

            boolean ok = pedidoApiService.registrarPedido(pedido);

            if (ok) {
                completarJob(jobId);
            }
        } catch (Exception e) {
            System.out.println("Error en worker: " + e.getMessage());
        }
    }

    private void completarJob(String jobId) {
        String completeUrl = properties.flowableBaseUrl() + "/external-worker-jobs/" + jobId + "/complete";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBasicAuth(properties.username(), properties.password());

        Map<String, Object> body = Map.of(
                "workerId", properties.workerId()
        );

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        restTemplate.exchange(
                completeUrl,
                HttpMethod.POST,
                request,
                String.class
        );

        System.out.println("Job completado: " + jobId);
    }
}