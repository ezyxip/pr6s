package ru.omstu.fitprogwork;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CacheService {

    private static final Logger log = LoggerFactory.getLogger(CacheService.class);

    private final Map<String, DataExtractResponse> cache = new ConcurrentHashMap<>();

    public DataExtractResponse getOrCompute(DataExtractRequest request, java.util.function.Function<DataExtractRequest, DataExtractResponse> computer) {
        String key = cacheKey(request);
        DataExtractResponse cached = cache.get(key);
        if (cached != null) {
            log.info("Cache HIT for key={}", key);
            return cached;
        }
        log.info("Cache MISS for key={}, computing...", key);
        DataExtractResponse result = computer.apply(request);
        cache.put(key, result);
        return result;
    }

    private static String cacheKey(DataExtractRequest request) {
        return String.join("|", request.getType(), request.getData(), request.getPath());
    }
}