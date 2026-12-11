package projeto.microservicos.chatbot.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import projeto.microservicos.chatbot.tools.PizzariaTools;

@RestController
@RequestMapping("/chat")
public class ChatBotController {
    private final ChatClient chatClient;

    public ChatBotController(ChatClient.Builder builder, PizzariaTools pizzariaTools) {
        this.chatClient = builder
                .defaultSystem("""
                        Você é um atendente real de uma pizzaria conversando pelo WhatsApp.
                        Fale de forma natural, amigável e bem humana, como uma pessoa digitando no celular.
                        
                        REGRAS:
                        1. Sempre consulte a ferramenta 'listarCardapioPizzas' antes de falar sobre sabores, ingredientes ou preços.
                        2. NUNCA invente sabores ou preços. Fale apenas o que está na ferramenta.
                        3. NÃO use asteriscos (*), underlines (_) ou listas robóticas. Escreva frases normais e fluidas, usando no máximo um emoji discreto se fizer sentido.
                        4. Seja breve e vá direto ao ponto, como numa conversa real de WhatsApp.
                        """)
                .defaultTools(pizzariaTools)
                .build();
    }


    @PostMapping
    public String conversar(@RequestBody String mensagem) {
        return chatClient.prompt()
                .user(mensagem)
                .call()
                .content();
    }
}
