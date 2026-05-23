package ru.omstu.fitprogwork.db;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "cache_entries")
public class CacheEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String cacheKey;

    @Column(nullable = false, length = 4096)
    private String type;

    @Column(nullable = false, length = 65535)
    private String data;

    @Column(nullable = false)
    private String path;

    @Column(nullable = false, length = 65535)
    private String result;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    public CacheEntity() {}

    public CacheEntity(String cacheKey, String type, String data, String path, String result) {
        this.cacheKey = cacheKey;
        this.type = type;
        this.data = data;
        this.path = path;
        this.result = result;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getCacheKey() { return cacheKey; }
    public String getResult() { return result; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}