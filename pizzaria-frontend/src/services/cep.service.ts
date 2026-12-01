import type {AxiosResponse} from "axios";
import {httpClienteApiCEP} from "../http";
import type {EnderecoViaCep} from "../models/EnderecoCEP.ts";

export const useApiCEP = () =>
{
    const listarLocalPorCEP = async (cep: string): Promise<EnderecoViaCep> => {
        const response: AxiosResponse<EnderecoViaCep> = await httpClienteApiCEP.get(
            `/${cep}/json/`
        );
        return response.data;
    };
    return{listarLocalPorCEP}
}
