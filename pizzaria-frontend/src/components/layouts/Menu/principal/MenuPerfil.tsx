import * as React from "react";
import { useId, useMemo, useState } from "react";
import { User, KeyRound, LogOut, UserCircle, X } from "lucide-react";
import { decodificarToken } from "../../../../utils/jwt.ts";
import "./perfil.css";
import {useUsuarioService} from "../../../../services/usuario.service.ts";

interface MenuPerfilProps {
    onMeusDados?: () => void;
    onSair?: () => void;
}

type Mensagem = { tipo: "erro" | "ok"; texto: string };

const TAMANHO_MINIMO_SENHA = 6;

const lerUsuario = () => {
    const token = localStorage.getItem("token");
    if (!token) return { nome: "", primeiroNome: "" };

    const dados: any = decodificarToken(token);
    const nome: string = String(dados?.name ?? "");

    return {
        nome,
        primeiroNome: nome.split(" ")[0],
    };
};

export const MenuPerfil: React.FC<MenuPerfilProps> = ({onMeusDados, onSair}) => {
    const [aberto, setAberto] = useState(false);
    const [modalSenha, setModalSenha] = useState(false);
    const [senhaAtual, setSenhaAtual] = useState("");
    const [novaSenha, setNovaSenha] = useState("");
    const [salvando, setSalvando] = useState(false);
    const [mensagem, setMensagem] = useState<Mensagem | null>(null);
    const idSenhaAtual = useId();
    const idNovaSenha = useId();
    const {trocarSenha} = useUsuarioService();
    const token = localStorage.getItem("token");
    const cpfCliente = token ? decodificarToken(token)?.sub : undefined;
    const { nome, primeiroNome } = useMemo(lerUsuario, []);

    console.log("NOME:", nome)

    const fecharMenu = () => setAberto(false);

    const aoPressionarEsc = (e: React.KeyboardEvent, fechar: () => void) => {
        if (e.key === "Escape") {
            e.stopPropagation();
            fechar();
        }
    };

    const sair = () => {
        fecharMenu();
        if (onSair) {
            onSair();
            return;
        }
        localStorage.removeItem("token");
        window.location.href = "/login";
    };

    const abrirModalSenha = () => {
        fecharMenu();
        setModalSenha(true);
    };

    const fecharModal = () => {
        setModalSenha(false);
        setSenhaAtual("");
        setNovaSenha("");
        setMensagem(null);
    };

    const salvarSenha = async (e: React.FormEvent) => {
        e.preventDefault();

        if (novaSenha.length < TAMANHO_MINIMO_SENHA) {
            setMensagem({
                tipo: "erro",
                texto: `A nova senha deve ter pelo menos ${TAMANHO_MINIMO_SENHA} caracteres.`,
            });
            return;
        }
        if (novaSenha === senhaAtual) {
            setMensagem({ tipo: "erro", texto: "A nova senha deve ser diferente da atual." });
            return;
        }

        setSalvando(true);
        setMensagem(null);
        try {
            if (!cpfCliente) {
                setMensagem({
                    tipo: "erro",
                    texto: "Não foi possível identificar o CPF do usuário."
                });
                return;
            }
            await trocarSenha(novaSenha, cpfCliente);
            setMensagem({ tipo: "ok", texto: "Senha alterada com sucesso!" });
            setSenhaAtual("");
            setNovaSenha("");
        } catch (erro) {
            console.error(erro);
            setMensagem({
                tipo: "erro",
                texto:
                    erro instanceof Error && erro.message
                        ? erro.message
                        : "Não foi possível alterar a senha.",
            });
        } finally {
            setSalvando(false);
        }
    };

    return (
        <>
            <div className="perfil" onKeyDown={(e) => aoPressionarEsc(e, fecharMenu)}>
                <span className="perfil-saudacao">
                    {primeiroNome ? `Olá, ${primeiroNome}!` : "Olá!"}
                </span>

                <button
                    type="button"
                    className="perfil-botao"
                    aria-haspopup="menu"
                    aria-expanded={aberto}
                    aria-label="Abrir menu do perfil"
                    onClick={() => setAberto((a) => !a)}
                >
                    <User size={20} />
                </button>

                {aberto && (
                    <>
                        <div className="perfil-backdrop" onClick={fecharMenu} aria-hidden="true" />

                        <div className="perfil-menu" role="menu">
                            <div className="perfil-menu-topo">
                                <strong>{nome || "Minha conta"}</strong>
                                <small>Bem-vindo de volta!</small>
                            </div>

                            <button type="button" role="menuitem" onClick={abrirModalSenha}>
                                <KeyRound size={16} /> Trocar senha
                            </button>

                            {onMeusDados && (
                                <button
                                    type="button"
                                    role="menuitem"
                                    onClick={() => {
                                        fecharMenu();
                                        onMeusDados();
                                    }}
                                >
                                    <UserCircle size={16} /> Meus dados
                                </button>
                            )}

                            <hr />

                            <button
                                type="button"
                                role="menuitem"
                                className="perfil-sair"
                                onClick={sair}
                            >
                                <LogOut size={16} /> Sair
                            </button>
                        </div>
                    </>
                )}
            </div>

            {modalSenha && (
                <div
                    className="perfil-overlay"
                    onClick={fecharModal}
                    onKeyDown={(e) => aoPressionarEsc(e, fecharModal)}
                >
                    <form
                        className="perfil-modal"
                        role="dialog"
                        aria-modal="true"
                        aria-label="Trocar senha"
                        onClick={(e) => e.stopPropagation()}
                        onSubmit={salvarSenha}
                    >
                        <button
                            type="button"
                            className="perfil-fechar"
                            aria-label="Fechar"
                            onClick={fecharModal}
                        >
                            <X size={18} />
                        </button>

                        <h2>Trocar senha</h2>

                        <div className="perfil-campo">
                            <label htmlFor={idSenhaAtual}>Senha atual</label>
                            <input
                                id={idSenhaAtual}
                                type="password"
                                autoComplete="current-password"
                                autoFocus
                                value={senhaAtual}
                                onChange={(e) => setSenhaAtual(e.target.value)}
                            />
                        </div>

                        <div className="perfil-campo">
                            <label htmlFor={idNovaSenha}>Nova senha</label>
                            <input
                                id={idNovaSenha}
                                type="password"
                                autoComplete="new-password"
                                value={novaSenha}
                                onChange={(e) => setNovaSenha(e.target.value)}
                            />
                        </div>

                        {mensagem && (
                            <p
                                role={mensagem.tipo === "erro" ? "alert" : "status"}
                                className={mensagem.tipo === "erro" ? "perfil-erro" : "perfil-ok"}
                            >
                                {mensagem.texto}
                            </p>
                        )}

                        <button
                            type="submit"
                            className="perfil-salvar"
                            disabled={salvando || !senhaAtual || !novaSenha}
                        >
                            {salvando ? "Salvando..." : "Salvar nova senha"}
                        </button>
                    </form>
                </div>
            )}
        </>
    );
};