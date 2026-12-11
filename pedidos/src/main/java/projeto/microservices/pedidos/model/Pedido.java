package projeto.microservices.pedidos.model;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import projeto.microservices.pedidos.client.representation.ClienteRepresentation;
import projeto.microservices.pedidos.client.representation.PizzaRepresentation;
import projeto.microservices.pedidos.model.enums.StatusPedido;
import projeto.microservices.pedidos.model.enums.TipoEntrega;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Document("pedidos")
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Pedido {
    @Id
    private String id;
    private ClienteRepresentation clienteRepresentation;
    private List<ItemPedido> itens;
    private BigDecimal total;
    private StatusPedido statusPedido;
    private Entrega entrega;
    private TipoEntrega tipoEntrega;
    @CreatedDate
    private Instant criadoEm;
    @LastModifiedDate
    private Instant atualizadoEm;
}
