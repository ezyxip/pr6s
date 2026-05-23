package ru.omstu.fitprogwork;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;

public class JsonDataExtractor implements DataExtractor {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public String extract(String resourcePath, String dataPath) throws IOException {
        JsonNode root = mapper.readTree(new ClassPathResource(resourcePath).getInputStream());
        return resolve(root, dataPath);
    }

    private String resolve(JsonNode node, String path) {
        return PathResolver.resolve(node, path).asText();
    }
}