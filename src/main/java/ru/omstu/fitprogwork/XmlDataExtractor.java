package ru.omstu.fitprogwork;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;

public class XmlDataExtractor implements DataExtractor {

    private final XmlMapper mapper = new XmlMapper();

    @Override
    public String extract(String resourcePath, String dataPath) throws IOException {
        var root = mapper.readTree(new ClassPathResource(resourcePath).getInputStream());
        return PathResolver.resolve(root, dataPath).asText();
    }
}