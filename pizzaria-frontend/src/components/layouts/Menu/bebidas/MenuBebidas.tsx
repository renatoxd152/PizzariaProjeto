import * as React from "react";
import {MenuInicial} from "../principal/LayoutMenu.tsx";
import {useEffect, useMemo, useState} from "react";
import {useNavigate} from "react-router";
import {useCarrinho} from "../../../../contexts/CarrinhoContext.tsx";
import type {Bebida} from "../../../../models/Bebida.ts";
import {BebidaItem} from "../../../bebidas/BebidaItem.tsx";
import {itensMenu} from "../../../config/MenuCliente.ts";
import {useCadastroBebidaService} from "../../../../services/cadastro.bebidas.service.ts";

export const MenuBebidas: React.FC = () =>
{
    const [busca, setBusca] = useState("");
    const [bebidas, setBebidas] = useState<Bebida[]>([]);
    const [carregando, setCarregando] = useState(true);
    const [erro, setErro] = useState<string | null>(null);

    const navigate = useNavigate();
    const {totalItens, adicionar} = useCarrinho();
    const {listar} = useCadastroBebidaService();
    const url = import.meta.env.VITE_SERVICO_PIZZA_URL;
    useEffect(() => {
        let ativo = true;

        const carregarBebidas = async () => {
            try {
                const dados = await listar();
                if (ativo) setBebidas(dados);
            } catch {
                if (ativo) setErro("Não foi possível carregar as bebidas.");
            } finally {
                if (ativo) setCarregando(false);
            }
        };

        carregarBebidas();

        return () => {
            ativo = false;
        };
    }, []);

    const bebidasFiltradas = useMemo(() => {
        const termo = busca.trim().toLowerCase();
        return bebidas.filter((p) => p.nome.toLowerCase().includes(termo));
    }, [busca, bebidas]);

    const handleAdicionarBebida = (bebida: Bebida) =>
    {
        adicionar("bebida", bebida);
    };

    return (
        <MenuInicial
            titulo="Cardápio de Bebidas"
            subtitulo="Escolha sua bebida favorita"
            acoes={
                <button
                    type="button"
                    className="btn btn-success rounded-circle position-relative d-flex align-items-center justify-content-center"
                    style={{ width: 48, height: 48 }}
                    aria-label={`Carrinho, ${totalItens} itens`}
                    onClick={() => navigate("/carrinho")}
                >
                    <i className="bi bi-cart3 fs-5"></i>
                    {totalItens > 0 && (
                        <span className="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
                            {totalItens}
                        </span>
                    )}
                </button>
            }
            itensMenu={itensMenu}
        >
            <div className="d-flex flex-wrap gap-3 align-items-center mb-4">
                <input
                    type="search"
                    className="form-control"
                    style={{ maxWidth: 320 }}
                    placeholder="Buscar bebida..."
                    value={busca}
                    onChange={(e) => setBusca(e.target.value)}
                    aria-label="Buscar bebida"
                />
            </div>

            {carregando ? (
                <div className="text-center py-5">
                    <div className="spinner-border" role="status" />
                </div>
            ) : erro ? (
                <div className="alert alert-danger">{erro}</div>
            ) : bebidasFiltradas.length === 0 ? (
                <div className="text-center text-muted py-5">
                    <p className="fs-5 mb-1">Nenhuma bebida encontrada</p>
                </div>
            ) : (
                <div className="row row-cols-1 row-cols-sm-2 row-cols-lg-3 row-cols-xxl-4 g-4">
                    {bebidasFiltradas.map((p) => (
                        <div key={p.id} className="col">
                            <BebidaItem
                                nome={p.nome}
                                preco={p.preco}
                                imagem={`${url}${p.imagem}`}
                                onAdicionar={() => handleAdicionarBebida(p)}
                            />
                        </div>
                    ))}
                </div>
            )}
        </MenuInicial>
    );
}