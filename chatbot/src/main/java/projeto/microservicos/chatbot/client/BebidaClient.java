package projeto.microservicos.chatbot.client;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import projeto.microservicos.chatbot.dto.BebidaDTO;

import java.util.List;

@Component
public class BebidaClient {
    private final RestClient restClient;
    public BebidaClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8081")
                .build();
    }
    public List<BebidaDTO> listarBebidas(String token) {
        return restClient.get()
                .uri("/bebidas")
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .body(new ParameterizedTypeReference<List<BebidaDTO>>() {});
    }
}
