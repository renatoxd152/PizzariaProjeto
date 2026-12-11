package projeto.microservicos.chatbot.client;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import projeto.microservicos.chatbot.dto.PizzaDTO;

import java.util.List;

@Component
public class PizzasClient {
    private final RestClient restClient;
    public PizzasClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8081")
                .build();
    }

    public List<PizzaDTO> listarPizzas(String token) {
        return restClient.get()
                .uri("/pizzas")
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .body(new ParameterizedTypeReference<List<PizzaDTO>>() {});
    }
}
