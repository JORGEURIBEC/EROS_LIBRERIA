package cl.iplacex.worker.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class WorkerConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public WorkerProperties workerProperties(
            @Value("${flowable.base-url}") String flowableBaseUrl,
            @Value("${flowable.username}") String username,
            @Value("${flowable.password}") String password,
            @Value("${flowable.topic}") String topic,
            @Value("${pedido.api.url}") String pedidoApiUrl,
            @Value("${worker.id}") String workerId
    ) {
        return new WorkerProperties(flowableBaseUrl, username, password, topic, pedidoApiUrl, workerId);
    }
}