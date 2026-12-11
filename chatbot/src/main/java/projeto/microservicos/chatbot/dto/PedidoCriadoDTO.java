package projeto.microservicos.chatbot.dto;

import java.math.BigDecimal;

public record PedidoCriadoDTO(String id,
                              BigDecimal total,
                              String statusPedido) {
}
