package projeto.microservicos.chatbot.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientResponseException;
import projeto.microservicos.chatbot.client.PagamentoClient;
import projeto.microservicos.chatbot.dto.PagamentoDTO;
import projeto.microservicos.chatbot.service.JWTService;

@Component
public class PagamentoTools {
    private final PagamentoClient pagamentoClient;
    private final JWTService jwtService;

    public PagamentoTools(PagamentoClient pagamentoClient, JWTService jwtService) {
        this.pagamentoClient = pagamentoClient;
        this.jwtService = jwtService;
    }

    @Tool(description = "Processa o pagamento de um pedido já finalizado após o cliente confirmar a forma de pagamento.")
    public String fazerPagamento(PagamentoDTO pagamentoDTO) {
        try {
            String token = jwtService.gerarToken();
            return pagamentoClient.fazerPagamento(pagamentoDTO, token);
        } catch (RestClientResponseException e) {
            return "ERRO_TECNICO (" + e.getStatusCode() + "): " + e.getResponseBodyAsString();
        } catch (Exception e) {
            e.printStackTrace();
            return "ERRO_TECNICO: " + e.getMessage();
        }
    }


}
