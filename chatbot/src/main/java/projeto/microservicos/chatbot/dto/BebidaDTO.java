package projeto.microservicos.chatbot.dto;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.math.BigDecimal;

public record BebidaDTO(
        @JsonPropertyDescription("Identificador único (ID) da bebida no cardápio")
        String id,

        @JsonPropertyDescription("Nome e volume da bebida (ex: Coca-Cola 2L, Guaraná Lata 350ml, Água sem gás)")
        String nome,

        @JsonPropertyDescription("Preço unitário da bebida em reais")
        BigDecimal preco
) {}