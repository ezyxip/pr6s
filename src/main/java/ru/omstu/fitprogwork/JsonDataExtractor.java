package ru.omstu.fitprogwork;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component("jsonExtractor")
public class JsonDataExtractor implements DataExtractor {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public String extract(String data, String dataPath) throws IOException {
        JsonNode root = mapper.readTree(data);
        return PathResolver.resolve(root, dataPath).asText();
    }
}