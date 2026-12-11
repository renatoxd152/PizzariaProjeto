package projeto.microservicos.chatbot.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import projeto.microservicos.chatbot.service.JWTService;

@Component
public class PizzariaTools {
    private final RestClient restClient;

    private final JWTService jwtService;

    public PizzariaTools(JWTService jwtService) {
        this.jwtService = jwtService;
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8081")
                .build();
    }

    @Tool(description = "Busca a lista oficial e atualizada de pizzas disponíveis no cardápio da pizzaria, incluindo sabores, ingredientes e preços.")
    public String listarCardapioPizzas() {
        try {
            String token = jwtService.gerarToken();

            return restClient.get()
                    .uri("/pizzas")
                    .header("Authorization", "Bearer " + token)
                    .retrieve()
                    .body(String.class);
        } catch (Exception e) {
            return "Erro ao consultar o cardápio: " + e.getMessage();
        }
    }
}
