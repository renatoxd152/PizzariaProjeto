package projeto.microservices.pedidos.controller.mapper;

import org.mapstruct.Mapper;
import projeto.microservices.pedidos.controller.dto.AtualizarEntregaPedidoDTO;
import projeto.microservices.pedidos.model.Entrega;
@Mapper(componentModel = "spring")
public interface EntregaMapper {
    Entrega map(AtualizarEntregaPedidoDTO dto);
}