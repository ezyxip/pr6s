package ru.omstu.fitprogwork.db;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.omstu.fitprogwork.CacheService;
import ru.omstu.fitprogwork.DataExtractRequest;
import ru.omstu.fitprogwork.DataExtractResponse;

import java.time.LocalDateTime;

@Service("dbCacheService")
public class DbCacheService implements CacheService {

    private static final Logger log = LoggerFactory.getLogger(DbCacheService.class);

    private final CacheRepository repository;

    @Autowired
    public DbCacheService(CacheRepository repository) {
        this.repository = repository;
    }

    @Override
    public DataExtractResponse getOrCompute(DataExtractRequest request, java.util.function.Function<DataExtractRequest, DataExtractResponse> computer) {
        String key = cacheKey(request);
        var cached = repository.findByCacheKey(key);
        if (cached.isPresent()) {
            log.info("Cache HIT for key={}", key);
            return DataExtractResponse.value(cached.get().getResult());
        }
        log.info("Cache MISS for key={}, computing...", key);
        DataExtractResponse result = computer.apply(request);
        if (result.getValue() != null) {
            repository.saveAndFlush(new CacheEntity(key, request.getType(), request.getData(), request.getPath(), result.getValue()));
        }
        return result;
    }

    public void deleteOlderThan(LocalDateTime cutoff) {
        int deleted = repository.deleteByCreatedAtBefore(cutoff);
        log.info("Deleted {} cache entries older than {}", deleted, cutoff);
    }

    public void clearAll() {
        repository.deleteAll();
        log.info("Cleared all cache entries");
    }

    private static String cacheKey(DataExtractRequest request) {
        return String.join("|", request.getType(), request.getData(), request.getPath());
    }
}