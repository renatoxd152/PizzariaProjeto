package projeto.microservicos.chatbot.client;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import projeto.microservicos.chatbot.dto.PagamentoDTO;

@Component
public class PagamentoClient {
    private final RestClient restClient;

    public PagamentoClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8083")
                .build();
    }

    public String fazerPagamento(PagamentoDTO pagamentoDTO, String token) {
        return restClient.post()
                .uri("/pagamentos")
                .contentType(MediaType.APPLICATION_JSON)
                .body(pagamentoDTO)
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .body(String.class);
    }
}