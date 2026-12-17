package ru.mellon.fammcompanion.ai;

public enum PlayerAction {
    KEPT_PROMISE(3), HELPED_FAMM(4), RESPECTED_PREFERENCE(2), DEFENDED_FAMM(3),
    IGNORED_REQUEST(-2), INSULTED_FAMM(-3), BROKE_PROMISE(-5), ATTACKED_FAMM(-12);
    private final int relationshipDelta;
    PlayerAction(int relationshipDelta) { this.relationshipDelta = relationshipDelta; }
    public int relationshipDelta() { return relationshipDelta; }
}
