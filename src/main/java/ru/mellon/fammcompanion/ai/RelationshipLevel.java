package ru.mellon.fammcompanion.ai;

public enum RelationshipLevel {
    HOSTILE, DISLIKE, NEUTRAL, FRIENDSHIP, DEEP_TRUST;
    public static RelationshipLevel fromScore(int score) {
        if (score < 20) return HOSTILE;
        if (score < 40) return DISLIKE;
        if (score < 60) return NEUTRAL;
        if (score < 80) return FRIENDSHIP;
        return DEEP_TRUST;
    }
}
