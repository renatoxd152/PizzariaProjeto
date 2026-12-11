package projeto.microservicos.chatbot.tools;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.ai.tool.method.MethodToolCallback;
import org.springframework.ai.tool.support.ToolDefinitions;
import org.springframework.util.ReflectionUtils;
import projeto.microservicos.chatbot.service.JWTService;

import java.lang.reflect.Method;
import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PizzariaToolsTest {

//    private MethodToolCallback toolCallback;
//
//    @BeforeEach
//    void setUp() {
//        JWTService jwtService = mock(JWTService.class);
//        when(jwtService.gerarToken()).thenReturn("token-falso");
//        PizzariaTools pizzariaTools = new PizzariaTools(jwtService);
//
//        Method metodo = ReflectionUtils.findMethod(
//                PizzariaTools.class,
//                "fazerPedido",
//                String.class,
//                String.class
//        );
//
//        toolCallback = MethodToolCallback.builder()
//                .toolDefinition(ToolDefinitions.from(metodo))
//                .toolMethod(metodo)
//                .toolObject(pizzariaTools)
//                .build();
//    }
//
//    @ParameterizedTest(name = "Cenário {index}")
//    @ValueSource(strings = {
//            // 1. IA mandou objeto único {} em vez de array []
//            """
//            {"clienteCPF": "12345678900", "itens": {"tipo": "PIZZA", "produtoId": 1, "quantidade": 2}}
//            """,
//            // 2. IA mandou produtoId como texto (ex: ID do Mongo ou nome) em um campo Long
//            """
//            {"clienteCPF": "12345678900", "itens": [{"tipo": "PIZZA", "produtoId": "6b0f385c", "quantidade": 2}]}
//            """,
//            // 3. IA mandou quantidade por extenso em vez de número
//            """
//            {"clienteCPF": "12345678900", "itens": [{"tipo": "PIZZA", "produtoId": 1, "quantidade": "duas"}]}
//            """,
//            // 4. IA mandou itens como texto vazio ou null malformado
//            """
//            {"clienteCPF": "12345678900", "itens": "nenhum"}
//            """,
//            // 5. IA mandou um array de Strings em vez de array de objetos
//            """
//            {"clienteCPF": "12345678900", "itens": ["1 pizza de calabresa"]}
//            """
//    })
//    void deveTestarCenariosQueQuebramConversao(String jsonDaIa) {
//        try {
//            toolCallback.call(jsonDaIa);
//            System.out.println("PASSOU SEM ERRO DE CONVERSÃO: " + jsonDaIa.trim());
//        } catch (IllegalStateException e) {
//            System.err.println("REPRODUZIU O ERRO! Causa: " + e.getCause().getMessage());
//            throw e;
//        }
//    }
}