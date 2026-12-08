package projeto.microservices.usuarios.controller.dto;

import jakarta.validation.constraints.NotBlank;

public record AtualizarSenhaDTO(@NotBlank(message = "O CPF não pode ser vazio!") String cpf,
                                @NotBlank(message = "A senha deve ter no mínimo 8 caracteres") String senha) {
}
