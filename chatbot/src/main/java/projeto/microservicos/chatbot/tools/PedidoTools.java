package projeto.microservicos.chatbot.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import projeto.microservicos.chatbot.client.PedidoClient;
import projeto.microservicos.chatbot.dto.AtualizarEntregaPedidoDTO;
import projeto.microservicos.chatbot.dto.EnderecoViaCep;
import projeto.microservicos.chatbot.dto.PedidoCriadoDTO;
import projeto.microservicos.chatbot.dto.PedidoDTO;
import projeto.microservicos.chatbot.service.JWTService;

@Component
public class PedidoTools {
    private final PedidoClient pedidoClient;
    private final JWTService jwtService;

    public PedidoTools(PedidoClient pedidoClient, JWTService jwtService) {
        this.pedidoClient = pedidoClient;
        this.jwtService = jwtService;
    }

    @Tool(description = "Consulta o endereço completo (logradouro, bairro, cidade, UF) a partir de um CEP. " +
            "Use quando o cliente informar um CEP para entrega.")
    public EnderecoViaCep buscarCep(
            @ToolParam(description = "CEP com 8 dígitos, com ou sem hífen. Exemplo: 13560-000") String cep) {
        String token = jwtService.gerarToken();
        return pedidoClient.buscarCep(cep, token);
    }

    @Tool(description = "Atualiza os dados de entrega (endereço) de um pedido existente. " +
            "Só chame depois de confirmar com o cliente o endereço correto e o id do pedido.")
    public String atualizarEntrega(
            @ToolParam(description = "Identificador do pedido a ser atualizado") String idPedido,
            @ToolParam(description = "Novos dados de entrega do pedido") AtualizarEntregaPedidoDTO dto) {
        String token = jwtService.gerarToken();
        try {
            pedidoClient.atualizarEntrega(idPedido,dto,token);
            return "Entrega do pedido " + idPedido + " atualizada com sucesso.";
        } catch (Exception e) {
            return "Não foi possível atualizar a entrega do pedido " + idPedido + ": " + e.getMessage();
        }
    }

    @Tool(description = "Cria e registra um novo pedido na pizzaria após o cliente confirmar todos os itens e informar o CPF.")
    public PedidoCriadoDTO criarPedido(PedidoDTO pedido) {
        String token = jwtService.gerarToken();
        return pedidoClient.criarPedido(token, pedido);
    }

}
