package projeto.microservicos.chatbot.dto;

import java.util.List;

public record PedidoDTO(String clienteCPF, List<ItemChatbotDTO> itens) {
}
