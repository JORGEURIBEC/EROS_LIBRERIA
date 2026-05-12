package cl.iplacex.worker.config;

public record WorkerProperties(
        String flowableBaseUrl,
        String username,
        String password,
        String topic,
        String pedidoApiUrl,
        String workerId
) {}