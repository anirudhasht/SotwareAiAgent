package com.AISoftwareAgent.AiSoftwareAgent.controller;

import com.AISoftwareAgent.AiSoftwareAgent.dto.RequestDTO;
import com.AISoftwareAgent.AiSoftwareAgent.service.AgentService;
import com.AISoftwareAgent.AiSoftwareAgent.service.PromptService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AgentController {
    private final AgentService service;
    private final PromptService promptservice;
    AgentController(AgentService service, PromptService promptservice){
        this.service=service;
        this.promptservice=promptservice;
    }


    @PostMapping("/prompt")
    public String runAgent(@RequestBody RequestDTO dto){
//        String prompt=promptservice.buildPrompt(dto.getPrompt());
        return service.runAgent(dto.getPrompt());

    }
}

