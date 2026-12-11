package projeto.microservicos.chatbot.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import projeto.microservicos.chatbot.client.BebidaClient;
import projeto.microservicos.chatbot.dto.BebidaDTO;
import projeto.microservicos.chatbot.service.JWTService;

import java.util.List;

@Component
public class BebidaTools {
    private final BebidaClient bebidaClient;
    private final JWTService jwtService;

    public BebidaTools(BebidaClient bebidaClient, JWTService jwtService) {
        this.bebidaClient = bebidaClient;
        this.jwtService = jwtService;
    }

    @Tool(description = "Lista todas as bebidas disponíveis no cardápio da pizzaria, com nome, preço e demais informações.")
    public List<BebidaDTO> listarBebidas() {
        String token = jwtService.gerarToken();
        return bebidaClient.listarBebidas(token);
    }
}
