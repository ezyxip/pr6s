package ru.omstu.fitprogwork;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DataExtractorService {

    private final Map<String, DataExtractor> extractors;

    @Autowired
    public DataExtractorService(
            @Qualifier("jsonExtractor") DataExtractor json,
            @Qualifier("xmlExtractor") DataExtractor xml,
            @Qualifier("yamlExtractor") DataExtractor yaml
    ) {
        extractors = Map.of(
                "json", json,
                "xml", xml,
                "yaml", yaml
        );
    }

    public DataExtractResponse extract(DataExtractRequest request) {
        DataExtractor extractor = extractors.get(request.getType().toLowerCase());
        if (extractor == null) {
            return DataExtractResponse.error("Unsupported type: " + request.getType());
        }
        try {
            String value = extractor.extract(request.getData(), request.getPath());
            return DataExtractResponse.value(value);
        } catch (Exception e) {
            return DataExtractResponse.error(e.getMessage());
        }
    }
}