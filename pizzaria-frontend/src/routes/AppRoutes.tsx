import { Routes, Route, Navigate } from "react-router";
import CadastroUsuario  from "../pages/usuarios/cadastro";
import {LoginUsuario} from "../components/Usuario/login";
import MenuPizzasCliente from "../pages/menu/index.tsx";
import CarrinhoCliente from "../pages/carrinho/index.tsx";
import {MenuBebidas} from "../components/layouts/Menu/bebidas/MenuBebidas.tsx";
import {MenuEditPizza} from "../components/layouts/Menu/pizza/atualizar/EditarPizza.tsx";
import MenuPizzasAdmin from "../pages/menuAdmin/index.tsx"
import {RotaProtegida} from "../components/RotaAutenticada.tsx";
import {MenuListagemPizzasAdmin} from "../components/layouts/MenuAdmin/listagemPizzas";
import MenuBebidasAdmin from "../pages/menuAdmin/bebidas/index.tsx";
import MenuListagemPedidosAdmin from "../pages/menuAdmin/pedidos/index.tsx";
import MenuPedidos from "../pages/menu/pedidos/index.tsx";
import MenuCheckout from "../pages/menu/checkout/index.tsx";
import MenuConfirmacao from "../pages/menu/TelaConfirmacaoPagamento/index.tsx"
import MenuEntrega from "../pages/menu/entrega/index.tsx"
export const AppRoutes = () => {
    return (
        <Routes>
            <Route path="/" element={<Navigate to="/usuarios/cadastro" replace />} />
            <Route path="/usuarios/cadastro" element={<CadastroUsuario />} />
            <Route path="/login" element={<LoginUsuario />} />

            <Route element={<RotaProtegida roleNecessaria="ROLE_CLIENTE" />}>
                <Route path="/pizzas" element={<MenuPizzasCliente />} />
                <Route path="/carrinho" element={<CarrinhoCliente />} />
                <Route path="/bebidas" element={<MenuBebidas />} />
                <Route path="/editar/pizza/:id" element={<MenuEditPizza />} />
                <Route path="/pedidos" element={<MenuPedidos/>}/>
                <Route path="/checkout/:id" element={<MenuCheckout/>}/>
                <Route path="/pedido/confirmado/:id" element={<MenuConfirmacao/>}/>
                <Route path="/entrega/:id" element={<MenuEntrega />} />
            </Route>

            <Route element={<RotaProtegida roleNecessaria="ROLE_ADMIN"/>}>
                <Route path="/editar/pizza/:id" element={<MenuEditPizza />} />
                <Route path="/cadastro/pizzas" element={<MenuPizzasAdmin />} />
                <Route path="/cadastro/bebidas" element={<MenuBebidasAdmin/>}/>
                <Route path="/listar/pizzas" element={<MenuListagemPizzasAdmin />} />
                <Route path="/listar/pedidos" element={<MenuListagemPedidosAdmin/>}/>
            </Route>
        </Routes>
    );
};