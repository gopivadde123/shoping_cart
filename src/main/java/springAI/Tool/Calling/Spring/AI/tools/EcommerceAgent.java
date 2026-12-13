package springAI.Tool.Calling.Spring.AI.tools;

import org.springframework.ai.chat.client.ChatClient;
import springAI.Tool.Calling.Spring.AI.entity.dto.AgentResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.core.io.Resource;

@Service
public class EcommerceAgent {
    private final ChatClient chatClient;
    private final EcommerceTools tools;

    public EcommerceAgent(ChatClient.Builder builder, EcommerceTools tools,
            @Value("classpath:prompts/ecommerce-system.st") Resource systemPrompt) {
        this.chatClient = builder
                .defaultSystem(systemPrompt)
                .build();
        this.tools = tools;
    }

    public AgentResult run(Long userId, String goal) {
        String userPrompt = """
                  Logged-in UserId: %d
                  User Goal: %s
                  Achieve the goal using the available ecommerce tools.
                  Do not invent information.
                """.formatted(userId, goal);
        String answer = chatClient.prompt()
                .user(userPrompt)
                .tools(tools)
                .call()
                .content();
        return new AgentResult(userId, goal, answer);
    }

}
