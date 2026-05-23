package ru.omstu.fitprogwork.db;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface CacheRepository extends JpaRepository<CacheEntity, Long> {
    Optional<CacheEntity> findByCacheKey(String cacheKey);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("delete from CacheEntity c where c.createdAt < :cutoff")
    int deleteByCreatedAtBefore(LocalDateTime cutoff);
}