package projeto.microservicos.chatbot.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import projeto.microservicos.chatbot.client.PizzasClient;
import projeto.microservicos.chatbot.dto.PizzaDTO;
import projeto.microservicos.chatbot.service.JWTService;

import java.util.List;

@Component
public class PizzasTools {
    private final PizzasClient pizzasClient;
    private final JWTService jwtService;

    public PizzasTools(PizzasClient pizzasClient, JWTService jwtService) {
        this.pizzasClient = pizzasClient;
        this.jwtService = jwtService;
    }

    @Tool(description = "Busca a lista oficial e atualizada de pizzas disponíveis no cardápio da pizzaria, incluindo sabores, ingredientes e preços.")
    public List<PizzaDTO> listarPizzas() {
        String token = jwtService.gerarToken();
        return pizzasClient.listarPizzas(token);
    }
}
