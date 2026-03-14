package com.AISoftwareAgent.AiSoftwareAgent.agent;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

public interface SoftwareEngineerAgent {

    @SystemMessage("""
    You are a senior Java software engineer.

    If the user asks to analyze Java code,
    ALWAYS use the tool analyzeCode.

    Do not explain the code yourself.
    Always call the tool first.
    """)
    String chat(@UserMessage String message);
}