package projeto.microservices.pedidos.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import projeto.microservices.pedidos.controller.dto.AtualizarEntregaPedidoDTO;
import projeto.microservices.pedidos.controller.dto.AtualizarStatusPedidoDTO;
import projeto.microservices.pedidos.controller.dto.EnderecoViaCep;
import projeto.microservices.pedidos.controller.dto.PedidoDTO;
import projeto.microservices.pedidos.controller.mapper.EntregaMapper;
import projeto.microservices.pedidos.model.Pedido;
import projeto.microservices.pedidos.service.CepService;
import projeto.microservices.pedidos.service.PedidoService;

import java.util.List;
import java.util.Objects;

@Slf4j
@RestController
@RequestMapping("pedidos")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoService pedidoService;
    private final CepService cepService;
    @Operation(summary = "Cadastrar pedido")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pedido criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    @PostMapping
    public ResponseEntity<Pedido> criarPedido(@RequestBody PedidoDTO pedidoDTO, @AuthenticationPrincipal Jwt jwt) {
        log.info("Recebida requisição para criar pedido do cliente {}", pedidoDTO.clienteCPF());
        Pedido pedido = pedidoService.adicionarPedido(pedidoDTO);

        log.info("Pedido criado com sucesso. id={}, total={}, status={}, criadoEm={}",
                pedido.getId(), pedido.getTotal(), pedido.getStatusPedido(), pedido.getCriadoEm());

        return ResponseEntity.ok(pedido);
    }
    @Operation(summary = "Listar todas as pizzas")
    @ApiResponse(responseCode = "200", description = "Lista de pizzas")
    @GetMapping
    public ResponseEntity<List<Pedido>> listarPedidos()
    {
        return ResponseEntity.ok(pedidoService.listarPedidos());
    }
    @Operation(summary = "Buscar pizza por ID")
    @GetMapping("/clientes/{id}")
    public ResponseEntity<List<Pedido>> listarPedidosPorIdCliente(@PathVariable String id)
    {
        return ResponseEntity.ok(pedidoService.listarPedidosPorIdCliente(id));
    }

    @Operation(summary = "Buscar pedido por ID")
    @GetMapping("{id}")
    public ResponseEntity<Pedido> listarPedidosPorId(@PathVariable String id)
    {
        return ResponseEntity.ok(pedidoService.listarPedidoPorId(id));
    }

    @Operation(summary = "Atualizar status de pedidos por ID")
    @PatchMapping("{id}/status")
    public ResponseEntity<Pedido> atualizarPedidoPorId(@PathVariable String id, @RequestBody AtualizarStatusPedidoDTO dto)
    {
        log.info("O status do pedido {} foi alterado para {}", id, dto.statusPedido());
        return ResponseEntity.ok(pedidoService.atualizarStatusDoPedido(id, dto.statusPedido()));
    }

    @Operation(summary = "Atualizar entrega do pedido por ID")
    @PatchMapping("entrega/{id}")
    public ResponseEntity<Pedido> atualizarEntregaDoPedidoPorId(@PathVariable String id, @RequestBody AtualizarEntregaPedidoDTO dto)
    {
        log.info("A entrega do pedido foi cadastrado com sucesso!");
        return ResponseEntity.ok(pedidoService.atualizarEntregaDoPedido(id, dto));
    }

    @GetMapping("cep/{cep}")
    public ResponseEntity<EnderecoViaCep> buscarCep(@PathVariable String cep) {
        return ResponseEntity.ok(cepService.buscarPorCep(cep));
    }
}
