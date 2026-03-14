package com.AISoftwareAgent.AiSoftwareAgent.service;

import org.springframework.stereotype.Service;

@Service
public class PromptService {

    public String buildPrompt(String userPrompt) {

        return """
                You are a conversational AI assistant.

                Instructions:
                - Remember information shared by the user earlier in the conversation.
                - Use previous messages to answer follow-up questions.
                - If the user refers to earlier information, respond using the stored context.
                - Answer clearly and concisely.

                User message:
                """ + userPrompt;
    }
}