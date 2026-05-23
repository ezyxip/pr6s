package ru.omstu.fitprogwork;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.yaml.snakeyaml.Yaml;

import java.util.Map;

public final class YamlConverter {

    private static final Yaml YAML = new Yaml();
    private static final ObjectMapper JSON = new ObjectMapper();

    public static String yamlToJson(String yamlString) {
        Map<String, Object> map = YAML.load(yamlString);
        try {
            return JSON.writeValueAsString(map);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert YAML to JSON", e);
        }
    }
}