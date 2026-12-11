package projeto.microservices.pedidos.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import projeto.microservices.pedidos.controller.dto.EnderecoViaCep;

@Service
public class CepService {
    private final RestClient restClient = RestClient.builder()
            .baseUrl("https://viacep.com.br/ws")
            .build();

    public EnderecoViaCep buscarPorCep(String cep) {
        String cepLimpo = cep.replaceAll("\\D", "");
        if (cepLimpo.length() != 8) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CEP inválido");
        }

        EnderecoViaCep endereco = restClient.get()
                .uri("/{cep}/json/", cepLimpo)
                .retrieve()
                .body(EnderecoViaCep.class);

        if (endereco == null || Boolean.TRUE.equals(endereco.erro())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "CEP não encontrado");
        }
        return endereco;
    }
}
