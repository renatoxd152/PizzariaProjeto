package projeto.microservicos.chatbot.dto;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

public record IngredientePizzaDTO(
        @JsonPropertyDescription("Identificador único (ID) do ingrediente")
        String id,

        @JsonPropertyDescription("Nome do ingrediente (ex: Queijo Mussarela, Calabresa, Cebola)")
        String nomeIngrediente,

        @JsonPropertyDescription("Quantidade numérica do ingrediente utilizada na pizza")
        Integer quantidade,

        @JsonPropertyDescription("Unidade de medida da quantidade (ex: gramas, fatias, unidades, ml)")
        String unidadeMedida
) {}