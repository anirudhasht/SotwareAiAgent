package com.AISoftwareAgent.AiSoftwareAgent.tools;

import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class FileCreationTool {

    private static final String BASE_PATH = "agent_workspace/code/";

    @Tool("Create or overwrite a file with provided code. " +
            "Argument 'filePath' should include folders")
    public String writeToFile(String content, String filePath) {
        try {
            Path base = Paths.get(BASE_PATH).toAbsolutePath().normalize();
            Path targetPath = base.resolve(filePath).normalize();


            if (!targetPath.startsWith(base)) {
                return "Error: Security violation. Cannot write outside " + BASE_PATH;
            }


            if (targetPath.getParent() != null) {
                Files.createDirectories(targetPath.getParent());
            }


            Files.writeString(targetPath, content);

            return "File created successfully at: " + targetPath;

        } catch (IOException e) {
            return "Error: Failed to write file. " + e.getMessage();
        } catch (Exception e) {
            return "Error: Unexpected error: " + e.getMessage();
        }
    }
}