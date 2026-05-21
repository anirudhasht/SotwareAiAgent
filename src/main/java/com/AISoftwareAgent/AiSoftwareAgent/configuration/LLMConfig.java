package com.AISoftwareAgent.AiSoftwareAgent.configuration;

import com.AISoftwareAgent.AiSoftwareAgent.agent.SoftwareEngineerAgent;
import com.AISoftwareAgent.AiSoftwareAgent.tools.CodeGenarationTool;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LLMConfig {

    @Bean
    public ChatLanguageModel model() {

        return OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2:3b")
                .temperature(0.2)
                .timeout(java.time.Duration.ofMinutes(3))
                .build();
    }
    @Bean
    public SoftwareEngineerAgent softwareEngineerAgent(ChatLanguageModel model,
                                                       CodeGenarationTool tool) {

        return AiServices.builder(SoftwareEngineerAgent.class)
                .chatLanguageModel(model)
                .tools(tool)
                .build();
    }


}
