package ru.mellon.fammcompanion.memory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** In-memory prototype; persistent Minecraft storage is a later milestone. */
public final class MemoryStore {
    private final List<MemoryEntry> entries = new ArrayList<>();
    public void remember(MemoryEntry entry) { entries.add(entry); }
    public List<MemoryEntry> recent(int limit) {
        return entries.stream().sorted(Comparator.comparingLong(MemoryEntry::createdAtEpochMillis).reversed()).limit(Math.max(0, limit)).toList();
    }
    public List<MemoryEntry> important(int limit) {
        return entries.stream().sorted(Comparator.comparingInt(MemoryEntry::importance).reversed().thenComparing(Comparator.comparingLong(MemoryEntry::createdAtEpochMillis).reversed())).limit(Math.max(0, limit)).toList();
    }
}
