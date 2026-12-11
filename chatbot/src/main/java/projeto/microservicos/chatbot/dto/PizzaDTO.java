package projeto.microservicos.chatbot.dto;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import projeto.microservicos.chatbot.enums.TamanhoPizza;

import java.math.BigDecimal;
import java.util.List;

public record PizzaDTO(
        @JsonPropertyDescription("Identificador único (ID) da pizza no cardápio")
        String id,

        @JsonPropertyDescription("Nome do sabor da pizza (ex: Calabresa, Mussarela, Portuguesa)")
        String nome,

        @JsonPropertyDescription("Preço unitário da pizza em reais")
        BigDecimal preco,

        @JsonPropertyDescription("Tamanho da pizza (ex: PEQUENA, MEDIA, GRANDE, GIGANTE)")
        TamanhoPizza tamanhoPizza,

        @JsonPropertyDescription("Lista de ingredientes que compõem este sabor de pizza")
        List<IngredientePizzaDTO> itens
) {
}
