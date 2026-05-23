package ru.omstu.fitprogwork.db;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import ru.omstu.fitprogwork.DataExtractRequest;
import ru.omstu.fitprogwork.DataExtractResponse;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class DbCacheServiceTest {

    @Autowired
    private DbCacheService dbCacheService;

    @Autowired
    private CacheRepository repository;

    @Test
    void cacheMissThenHit() {
        var req = new DataExtractRequest();
        req.setType("json");
        req.setData("{\"name\":\"DBtest\"}");
        req.setPath("name");

        var r1 = dbCacheService.getOrCompute(req, r -> DataExtractResponse.value("DBtest"));
        assertEquals("DBtest", r1.getValue());

        var r2 = dbCacheService.getOrCompute(req, r -> DataExtractResponse.value("SHOULD_NOT_RETURN"));
        assertEquals("DBtest", r2.getValue());
    }

    @Test
    void deleteOlderThanRemovesOldEntries() {
        var req = new DataExtractRequest();
        req.setType("xml");
        req.setData("<r><v>val</v></r>");
        req.setPath("v");

        dbCacheService.getOrCompute(req, r -> DataExtractResponse.value("val"));
        assertTrue(repository.findByCacheKey("xml|<r><v>val</v></r>|v").isPresent());

        dbCacheService.deleteOlderThan(LocalDateTime.now().plusSeconds(1));
        assertTrue(repository.findByCacheKey("xml|<r><v>val</v></r>|v").isEmpty());
    }

    @Test
    void clearAllEmptiesTable() {
        var req = new DataExtractRequest();
        req.setType("yaml");
        req.setData("k: v");
        req.setPath("k");

        dbCacheService.getOrCompute(req, r -> DataExtractResponse.value("v"));
        assertTrue(repository.count() > 0);

        dbCacheService.clearAll();
        assertEquals(0, repository.count());
    }
}