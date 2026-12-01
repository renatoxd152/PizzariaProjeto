export interface AtualizarEntregaPedido {
    tipoEntrega: "ENTREGA" | "RETIRADA";
    cep?: string;
    logradouro?: string;
    numero?: string;
    complemento?: string;
    unidade?: string;
    bairro?: string;
    localidade?: string;
    uf?: string;
    estado?: string;
    regiao?: string;
}