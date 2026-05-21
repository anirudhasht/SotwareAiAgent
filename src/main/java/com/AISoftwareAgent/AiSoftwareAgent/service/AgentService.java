package com.AISoftwareAgent.AiSoftwareAgent.service;

import com.AISoftwareAgent.AiSoftwareAgent.tools.CodeGenarationTool;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import org.springframework.stereotype.Service;

@Service
public class AgentService {
    private final ChatLanguageModel model;
    private final ChatMemory memory;
    private final CodeGenarationTool tool1;
    AgentService(ChatLanguageModel model, ChatMemory memory, CodeGenarationTool tool1){
        this.model=model;
        this.memory=memory;
        this.tool1=tool1;
    }

    public String runAgent(String prompt) {

        memory.add(UserMessage.from(prompt));

        AiMessage response = model.generate(memory.messages()).content();

        memory.add(response);

        return response.text();
    }

}
