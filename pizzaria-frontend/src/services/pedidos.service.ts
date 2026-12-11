import {httpClientPedidos} from "../http";
import type {Pedido} from "../models/Pedido.ts";
import type {AxiosResponse} from "axios";
import type {PedidoResponse, StatusPedido} from "../models/PedidoResponse.ts";
import type {AtualizarEntregaPedido} from "../models/AtualizarEntregaPedido.ts";
import type {EnderecoViaCep} from "../models/EnderecoCEP.ts";

const resourceURL = "/pedidos";

export const usePedidoService = () => {
    const salvar = async (pedido: Pedido): Promise<Pedido> => {
        const response = await httpClientPedidos.post<Pedido>(resourceURL, pedido);
        return response.data;
    };

    const listar = async ():Promise<PedidoResponse[]> =>
    {
        const response:AxiosResponse<PedidoResponse[]> = await httpClientPedidos.get(resourceURL);
        return response.data;
    }

    const listarPedidosDoCliente = async (clienteId: string): Promise<PedidoResponse[]> => {
        const response: AxiosResponse<PedidoResponse[]> = await httpClientPedidos.get(
            `${resourceURL}/clientes/${clienteId}`
        );
        return response.data;
    };

    const listarPedidoPorId = async (idPedido: string): Promise<PedidoResponse> => {
        const response: AxiosResponse<PedidoResponse> = await httpClientPedidos.get(
            `${resourceURL}/${idPedido}`
        );
        return response.data;
    };

    const atualizarStatusDoPedido = async (id: string, statusPedido: StatusPedido): Promise<Pedido> => {
        const response = await httpClientPedidos.patch<Pedido>(`${resourceURL}/${id}/status`, {statusPedido});
        return response.data;
    };

    const atualizarEntregaDoPedido = async (id: string, entregaPedido: AtualizarEntregaPedido): Promise<Pedido> => {
        const response = await httpClientPedidos.patch<Pedido>(`${resourceURL}/entrega/${id}`, entregaPedido);
        return response.data;
    };

    const listarEnderecoPorCEP = async (cep: string): Promise<EnderecoViaCep> => {
        const response: AxiosResponse<EnderecoViaCep> = await httpClientPedidos.get(
            `${resourceURL}/cep/${cep}`
        );
        return response.data;
    };

    return { salvar, listar, listarPedidosDoCliente,listarPedidoPorId,atualizarStatusDoPedido, atualizarEntregaDoPedido,listarEnderecoPorCEP};
}