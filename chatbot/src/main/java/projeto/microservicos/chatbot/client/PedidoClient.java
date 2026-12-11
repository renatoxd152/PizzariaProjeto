package projeto.microservicos.chatbot.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import projeto.microservicos.chatbot.dto.AtualizarEntregaPedidoDTO;
import projeto.microservicos.chatbot.dto.EnderecoViaCep;
import projeto.microservicos.chatbot.dto.PedidoCriadoDTO;
import projeto.microservicos.chatbot.dto.PedidoDTO;

import java.util.List;
import java.util.Map;

@Component
public class PedidoClient {
    private final RestClient restClient;

    public PedidoClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8082")
                .build();
    }

    public EnderecoViaCep buscarCep(String cep, String token) {
        return restClient.get()
                .uri("/pedidos/cep/{cep}", cep)
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .body(EnderecoViaCep.class);
    }

    public void atualizarEntrega(
            String idPedido,
            AtualizarEntregaPedidoDTO dto,
            String token
    ) {
        restClient.patch()
                .uri("/pedidos/entrega/{id}", idPedido)
                .body(dto)
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .toBodilessEntity();
    }


    public PedidoCriadoDTO criarPedido(String token, PedidoDTO dto) {
        List<Map<String, Object>> itensFormatados = dto.itens().stream()
                .map(item -> {
                    Map<String, Object> produtoMap = new java.util.HashMap<>();
                    produtoMap.put("id", item.produtoId());
                    produtoMap.put("nome", item.nome());
                    produtoMap.put("preco", item.preco());
                    if (item.tamanho() != null) {
                        produtoMap.put("tamanho", item.tamanho());
                    }

                    return Map.<String, Object>of(
                            "tipo", item.tipo().toUpperCase(),
                            "quantidade", item.quantidade(),
                            "produto", produtoMap
                    );
                })
                .toList();
        Map<String, Object> payload = Map.of(
                "clienteCPF", dto.clienteCPF(),
                "itens", itensFormatados
        );

        return restClient.post()
                .uri("/pedidos")
                .header("Authorization", "Bearer " + token)
                .body(payload)
                .retrieve()
                .body(PedidoCriadoDTO.class);
    }
}
