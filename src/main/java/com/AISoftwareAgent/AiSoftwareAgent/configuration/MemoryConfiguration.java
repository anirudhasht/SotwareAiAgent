package com.AISoftwareAgent.AiSoftwareAgent.configuration;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class MemoryConfiguration {
    @Bean
    public ChatMemory chatMemory() {

        return MessageWindowChatMemory.withMaxMessages(10);
    }
}
