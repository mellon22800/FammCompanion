package ru.mellon.fammcompanion.ai;

import java.util.EnumMap;
import java.util.Map;

/** Deterministic relationship rules; repeated identical events have diminishing impact. */
public final class RelationshipEngine {
    private final Map<PlayerAction, Integer> eventCounts = new EnumMap<>(PlayerAction.class);
    public int evaluate(PlayerAction action) {
        int seen = eventCounts.getOrDefault(action, 0);
        eventCounts.put(action, seen + 1);
        int base = action.relationshipDelta();
        if (seen == 0) return base;
        if (seen < 4) return base > 0 ? Math.max(1, base / 2) : Math.min(-1, base / 2);
        return 0;
    }
    public void apply(RelationshipState state, PlayerAction action) { state.applyDelta(evaluate(action)); }
}
