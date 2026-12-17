package ru.mellon.fammcompanion.memory;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record MemoryEntry(UUID id, MemoryType type, String summary, long createdAtEpochMillis, int importance) {
    public MemoryEntry {
        Objects.requireNonNull(id);
        Objects.requireNonNull(type);
        summary = Objects.requireNonNull(summary).trim();
        if (summary.isEmpty()) throw new IllegalArgumentException("Memory summary cannot be empty");
        importance = Math.max(1, Math.min(5, importance));
    }
    public static MemoryEntry create(MemoryType type, String summary, int importance) {
        return new MemoryEntry(UUID.randomUUID(), type, summary, Instant.now().toEpochMilli(), importance);
    }
}
