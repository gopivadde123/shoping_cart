package springAI.Tool.Calling.Spring.AI.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.RequestBody;
import springAI.Tool.Calling.Spring.AI.entity.dto.AgentRequest;
import springAI.Tool.Calling.Spring.AI.entity.dto.AgentResult;
import springAI.Tool.Calling.Spring.AI.tools.EcommerceAgent;

@RestController
@RequestMapping("/ai")
public class AgentControler {
    @Autowired
    private EcommerceAgent agent;

    @PostMapping("/chat")
    public AgentResult run(@RequestBody AgentRequest agentRequest) {
        return agent.run(agentRequest.userId(), agentRequest.goal());
    }

}
