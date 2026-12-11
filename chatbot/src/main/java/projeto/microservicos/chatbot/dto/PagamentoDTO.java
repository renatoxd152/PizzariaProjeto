package projeto.microservicos.chatbot.dto;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.math.BigDecimal;

public record PagamentoDTO(
        @JsonPropertyDescription("ID exato do pedido retornado pela ferramenta criarPedido")
        String idPedido,

        @JsonPropertyDescription("Forma de pagamento. Use EXATAMENTE uma destas opções: PIX, CARTAO_CREDITO, DINHEIRO")
        String formaPagamento,

        @JsonPropertyDescription("Valor total exato do pedido a ser pago")
        BigDecimal valorAPagar
) {}