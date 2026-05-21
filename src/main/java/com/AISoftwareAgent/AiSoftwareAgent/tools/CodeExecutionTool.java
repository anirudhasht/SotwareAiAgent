package com.AISoftwareAgent.AiSoftwareAgent.tools;

import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.TimeUnit;

@Component
public class CodeExecutionTool {


    private static final String BASE_PATH = "agent_workspace/code/";

    @Tool("Compile and execute a Java file created by the agent. Provide filePath like 'Main.java'")
    public String executeJavaFile(String filePath) {
        try {
            Path base = Paths.get(BASE_PATH).toAbsolutePath().normalize();
            Path targetPath = base.resolve(filePath).normalize();


            if (!targetPath.startsWith(base)) {
                return "Error: Invalid file path.";
            }


            if (!filePath.endsWith(".java")) {
                return "Error: Only Java files are allowed.";
            }


            if (!Files.exists(targetPath)) {
                return "Error: File not found.";
            }


            ProcessBuilder compileProcess = new ProcessBuilder(
                    "javac",
                    targetPath.getFileName().toString()
            );
            compileProcess.directory(targetPath.getParent().toFile());

            Process compile = compileProcess.start();

            String compileError = readStream(compile.getErrorStream());
            if (!compileError.isEmpty()) {
                return "Compilation Error:\n" + compileError;
            }


            String className = targetPath.getFileName().toString().replace(".java", "");


            ProcessBuilder runProcess = new ProcessBuilder(
                    "java",
                    "-cp",
                    targetPath.getParent().toString(),
                    className
            );
            runProcess.directory(targetPath.getParent().toFile());

            Process run = runProcess.start();


            boolean finished = run.waitFor(5, TimeUnit.SECONDS);
            if (!finished) {
                run.destroyForcibly();
                return "Error: Execution timed out.";
            }

            String output = readStream(run.getInputStream());
            String error = readStream(run.getErrorStream());

            if (!error.isEmpty()) {
                return "Runtime Error:\n" + error;
            }

            return "Output:\n" + output;

        } catch (Exception e) {
            return "Execution failed: " + e.getMessage();
        }
    }

    private String readStream(InputStream inputStream) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder result = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            result.append(line).append("\n");
        }

        return result.toString();
    }
}
