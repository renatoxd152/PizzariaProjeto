package projeto.microservices.pedidos.controller.dto;

public record AtualizarEntregaPedidoDTO(String tipoEntrega,
                                        String cep,
                                        String logradouro,
                                        String numero,
                                        String complemento,
                                        String unidade,
                                        String bairro,
                                        String localidade,
                                        String uf,
                                        String estado,
                                        String regiao) {
}
