package ru.omstu.fitprogwork;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component("xmlExtractor")
public class XmlDataExtractor implements DataExtractor {

    private final XmlMapper mapper = new XmlMapper();

    @Override
    public String extract(String data, String dataPath) throws IOException {
        var root = mapper.readTree(data);
        return PathResolver.resolve(root, dataPath).asText();
    }
}