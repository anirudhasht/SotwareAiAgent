package com.AISoftwareAgent.AiSoftwareAgent.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

@Component
public class CodeAnalysisTool {
    @Tool("""
       Analyze Java code for syntax problems.
       Use this tool whenever the user asks to analyze, debug,
       or check Java code for errors.
          """)
    public String analyseCode(@P("Java code to analyze") String code){
        System.out.println("CODE ANALYSIS TOOL EXECUTED");

        if(code.contains("System.out.println") && !code.contains(";")) {
            return "Possible missing semicolon after println statement!!";
        }

        if(code.contains("public static void main") && !code.contains("String[] args")) {
            return "Main method signature might be incorrect!!";
        }

        return "No obvious syntax issues detected.!!";


    }

}
