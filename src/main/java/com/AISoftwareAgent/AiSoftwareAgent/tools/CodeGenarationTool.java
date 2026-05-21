package com.AISoftwareAgent.AiSoftwareAgent.tools;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.model.chat.ChatLanguageModel;
import org.springframework.stereotype.Component;

@Component
public class CodeGenarationTool {

    private final ChatLanguageModel model;

    public CodeGenarationTool(ChatLanguageModel model) {
        this.model = model;
    }

    @Tool("Generate a complete Java program. Output ONLY code. No explanation.")
    public String generateJavaCode(String requirement) {

        String prompt = """
                You are a Java code generator.

                Generate a complete, compilable Java program.

                Requirements:
                %s

                Rules:
                - Class name MUST be Main
                - Include public static void main(String[] args)
                - No comments
                - No explanations
                - Return ONLY code
                """.formatted(requirement);

        return model.generate(prompt);
    }
}