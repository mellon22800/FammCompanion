package ru.mellon.fammcompanion.ai;

import java.util.UUID;

/** Relationship values are clamped to 0..100. */
public final class RelationshipState {
    private final UUID playerId;
    private int score;
    public RelationshipState(UUID playerId, int initialScore) { this.playerId = playerId; this.score = clamp(initialScore); }
    public UUID playerId() { return playerId; }
    public int score() { return score; }
    public RelationshipLevel level() { return RelationshipLevel.fromScore(score); }
    public void applyDelta(int delta) { score = clamp(score + delta); }
    private static int clamp(int value) { return Math.max(0, Math.min(100, value)); }
}
