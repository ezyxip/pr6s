package ru.omstu.fitprogwork.db;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CacheCleanupScheduler {

    private static final Logger log = LoggerFactory.getLogger(CacheCleanupScheduler.class);

    private final DbCacheService dbCacheService;

    @Autowired
    public CacheCleanupScheduler(DbCacheService dbCacheService) {
        this.dbCacheService = dbCacheService;
    }

    @Scheduled(fixedRate = 30000)
    public void deleteOldEntries() {
        try {
            log.info("Running scheduled cleanup: delete entries older than 60 seconds");
            dbCacheService.deleteOlderThan(LocalDateTime.now().minusSeconds(60));
        } catch (Exception e) {
            log.error("Error during scheduled cleanup, closing connection", e);
        }
    }

    @Scheduled(cron = "0 0 0 * * SUN")
    public void clearAllEntries() {
        try {
            log.info("Running scheduled full cache cleanup (Sunday)");
            dbCacheService.clearAll();
        } catch (Exception e) {
            log.error("Error during full cache cleanup, closing connection", e);
        }
    }
}