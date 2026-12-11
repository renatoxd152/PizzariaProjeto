package projeto.microservicos.chatbot.dto;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.math.BigDecimal;

public record ItemChatbotDTO(
        @JsonPropertyDescription("Tipo do produto: PIZZA ou BEBIDA")
        String tipo,
        @JsonPropertyDescription("ID exato do produto no cardápio")
        String produtoId,
        @JsonPropertyDescription("Nome do produto no cardápio")
        String nome,
        @JsonPropertyDescription("Preço unitário do produto")
        BigDecimal preco,
        @JsonPropertyDescription("Tamanho da pizza conforme o cardápio (ex: PEQUENA, MEDIA, GRANDE, GIGANTE). Deixe nulo para bebidas.")
        String tamanho,
        @JsonPropertyDescription("Quantidade solicitada")
        Integer quantidade
) {}

