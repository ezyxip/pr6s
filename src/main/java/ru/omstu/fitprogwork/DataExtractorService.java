package ru.omstu.fitprogwork;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DataExtractorService {

    private final Map<String, DataExtractor> extractors;
    private final CacheService cacheService;

    @Autowired
    public DataExtractorService(
            @Qualifier("jsonExtractor") DataExtractor json,
            @Qualifier("xmlExtractor") DataExtractor xml,
            @Qualifier("yamlExtractor") DataExtractor yaml,
            @Qualifier("dbCacheService") CacheService cacheService
    ) {
        extractors = Map.of(
                "json", json,
                "xml", xml,
                "yaml", yaml
        );
        this.cacheService = cacheService;
    }

    public DataExtractResponse extract(DataExtractRequest request) {
        return cacheService.getOrCompute(request, req -> {
            DataExtractor extractor = extractors.get(req.getType().toLowerCase());
            if (extractor == null) {
                return DataExtractResponse.error("Unsupported type: " + req.getType());
            }
            try {
                String value = extractor.extract(req.getData(), req.getPath());
                return DataExtractResponse.value(value);
            } catch (Exception e) {
                return DataExtractResponse.error(e.getMessage());
            }
        });
    }
}