import * as React from "react";
import { useState } from "react";
import { MenuInicial } from "../principal/LayoutMenu.tsx";
import { itensMenu } from "../../../config/MenuCliente.ts";
import "./index.css";
import {useApiCEP} from "../../../../services/cep.service.ts";
import {usePedidoService} from "../../../../services/pedidos.service.ts";
import type {AtualizarEntregaPedido} from "../../../../models/AtualizarEntregaPedido.ts";
import {useNavigate, useParams} from "react-router";

type TipoEntrega = "retirada" | "entrega";

interface Endereco {
    cep: string;
    rua: string;
    numero: string;
    complemento: string;
    bairro: string;
    cidade: string;
}

const ENDERECO_LOJA = "Rua Exemplo, 123 - Centro, São Carlos - SP";

const enderecoVazio: Endereco = {
    cep: "",
    rua: "",
    numero: "",
    complemento: "",
    bairro: "",
    cidade: "",
};

const mascararCep = (valor: string) => {
    const numeros = valor.replace(/\D/g, "").slice(0, 8);
    return numeros.length > 5 ? `${numeros.slice(0, 5)}-${numeros.slice(5)}` : numeros;
};

const Marcador: React.FC<{ ativo: boolean }> = ({ ativo }) => (
    <span
        aria-hidden="true"
        className={`entrega-marcador ${ativo ? "entrega-marcador--ativo" : ""}`}
    />
);

export const MenuEntrega: React.FC = () => {
    const [tipo, setTipo] = useState<TipoEntrega>("retirada");
    const [endereco, setEndereco] = useState<Endereco>(enderecoVazio);
    const [erros, setErros] = useState<Partial<Record<keyof Endereco, string>>>({});
    const [buscandoCep, setBuscandoCep] = useState(false);
    const { listarLocalPorCEP } = useApiCEP();
    const {atualizarEntregaDoPedido} = usePedidoService();
    const [salvandoEntrega, setSalvandoEntrega] = useState(false);
    const [erroEntrega, setErroEntrega] = useState("");
    const { id } = useParams<{ id: string }>();
    const navigate = useNavigate();
    const alterarCampo =
        (campo: keyof Endereco) => (e: React.ChangeEvent<HTMLInputElement>) => {
            const valor = campo === "cep" ? mascararCep(e.target.value) : e.target.value;
            setEndereco((atual) => ({ ...atual, [campo]: valor }));
            setErros((atual) => ({ ...atual, [campo]: undefined }));
        };

    const buscarCep = async () => {
        const numeros = endereco.cep.replace(/\D/g, "");
        if (numeros.length !== 8) return;

        setBuscandoCep(true);
        try {
            const dados = await listarLocalPorCEP(numeros);

            setEndereco((atual) => ({
                ...atual,
                rua: dados.logradouro || atual.rua,
                bairro: dados.bairro || atual.bairro,
                cidade: dados.localidade || atual.cidade,
            }));
            setErros((atual) => ({
                ...atual,
                cep: undefined,
                rua: undefined,
                bairro: undefined,
                cidade: undefined,
            }));
        } catch {
            setErros((atual) => ({
                ...atual,
                cep: "Não foi possível buscar o CEP. Preencha o endereço manualmente.",
            }));
        } finally {
            setBuscandoCep(false);
        }
    };

    const validar = (): boolean => {
        const novosErros: Partial<Record<keyof Endereco, string>> = {};
        const obrigatorios: (keyof Endereco)[] = ["cep", "rua", "numero", "bairro", "cidade"];

        obrigatorios.forEach((campo) => {
            if (!endereco[campo].trim()) novosErros[campo] = "Campo obrigatório";
        });

        if (endereco.cep && endereco.cep.replace(/\D/g, "").length !== 8) {
            novosErros.cep = "CEP deve ter 8 dígitos";
        }

        setErros(novosErros);
        return Object.keys(novosErros).length === 0;
    };

    const avancar = async () => {
        if (!id) {
            setErroEntrega("ID do pedido não encontrado na URL.");
            return;
        }

        if (tipo === "entrega" && !validar()) return;

        setSalvandoEntrega(true);
        setErroEntrega("");

        try {
            const dadosEntrega: AtualizarEntregaPedido = {
                tipoEntrega: tipo === "entrega" ? "ENTREGA" : "RETIRADA",

                ...(tipo === "entrega" && {
                    cep: endereco.cep.replace(/\D/g, ""),
                    logradouro: endereco.rua,
                    numero: endereco.numero,
                    complemento: endereco.complemento,
                    bairro: endereco.bairro,
                    localidade: endereco.cidade,
                }),
            };

            await atualizarEntregaDoPedido(id, dadosEntrega);

            navigate(`/checkout/${id}`);

        } catch (error) {
            console.error(error);
            setErroEntrega("Erro ao atualizar os dados da entrega.");
        } finally {
            setSalvandoEntrega(false);
        }
    };

    const renderCampo = (
        campo: keyof Endereco,
        rotulo: string,
        opcoes?: {
            tamanho?: 2 | 3;
            placeholder?: string;
            aoSair?: () => void;
            ajuda?: string;
        }
    ) => (
        <div className={`entrega-campo ${opcoes?.tamanho ? `entrega-campo--${opcoes.tamanho}` : ""}`}>
            <label className="entrega-rotulo" htmlFor={`campo-${campo}`}>
                {rotulo}
            </label>
            <input
                id={`campo-${campo}`}
                className={`entrega-input ${erros[campo] ? "entrega-input--erro" : ""}`}
                value={endereco[campo]}
                placeholder={opcoes?.placeholder}
                onChange={alterarCampo(campo)}
                onBlur={opcoes?.aoSair}
                aria-invalid={!!erros[campo]}
            />
            {erros[campo] ? (
                <span className="entrega-erro">{erros[campo]}</span>
            ) : (
                opcoes?.ajuda && <span className="entrega-ajuda">{opcoes.ajuda}</span>
            )}
        </div>
    );

    const classeOpcao = (ativa: boolean) =>
        `entrega-opcao ${ativa ? "entrega-opcao--selecionada" : ""}`;

    return (
        <MenuInicial titulo="Escolha o local de entrega" itensMenu={itensMenu}>
            <div className="entrega">
                <div className="entrega-opcoes" role="radiogroup" aria-label="Forma de recebimento">
                    <button
                        type="button"
                        role="radio"
                        aria-checked={tipo === "retirada"}
                        className={classeOpcao(tipo === "retirada")}
                        onClick={() => setTipo("retirada")}
                    >
                        <Marcador ativo={tipo === "retirada"} />
                        <span>
                            <strong>Retirar no local</strong>
                            <span className="entrega-opcao-descricao">
                                Você busca o pedido na loja
                            </span>
                        </span>
                    </button>

                    <button
                        type="button"
                        role="radio"
                        aria-checked={tipo === "entrega"}
                        className={classeOpcao(tipo === "entrega")}
                        onClick={() => setTipo("entrega")}
                    >
                        <Marcador ativo={tipo === "entrega"} />
                        <span>
                            <strong>Entregar no meu endereço</strong>
                            <span className="entrega-opcao-descricao">
                                Receba no local que você informar
                            </span>
                        </span>
                    </button>
                </div>

                {tipo === "retirada" ? (
                    <div className="entrega-caixa-retirada">
                        <span className="entrega-rotulo">Endereço para retirada</span>
                        <div className="entrega-caixa-retirada-endereco">{ENDERECO_LOJA}</div>
                    </div>
                ) : (
                    <div className="entrega-formulario">
                        <div className="entrega-linha">
                            {renderCampo("cep", "CEP", {
                                placeholder: "00000-000",
                                aoSair: buscarCep,
                                ajuda: buscandoCep ? "Buscando endereço..." : undefined,
                            })}
                            {renderCampo("cidade", "Cidade", { tamanho: 2 })}
                        </div>
                        <div className="entrega-linha">
                            {renderCampo("rua", "Rua", { tamanho: 3 })}
                            {renderCampo("numero", "Número")}
                        </div>
                        <div className="entrega-linha">
                            {renderCampo("bairro", "Bairro")}
                            {renderCampo("complemento", "Complemento (opcional)")}
                        </div>
                    </div>
                )}
                {erroEntrega && (
                    <span className="entrega-erro">{erroEntrega}</span>)}
                <button
                    type="button"
                    className="entrega-botao"
                    onClick={avancar}
                    disabled={buscandoCep || salvandoEntrega}
                >
                    {salvandoEntrega ? "Salvando..." : "Ir para o pagamento"}
                </button>
            </div>
        </MenuInicial>
    );
};