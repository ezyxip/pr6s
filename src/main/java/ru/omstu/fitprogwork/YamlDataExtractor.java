package ru.omstu.fitprogwork;

import org.springframework.stereotype.Component;
import java.io.IOException;

@Component("yamlExtractor")
public class YamlDataExtractor implements DataExtractor {

    @Override
    public String extract(String data, String dataPath) throws IOException {
        var json = YamlConverter.yamlToJson(data);
        var root = new com.fasterxml.jackson.databind.ObjectMapper().readTree(json);
        return PathResolver.resolve(root, dataPath).asText();
    }
}