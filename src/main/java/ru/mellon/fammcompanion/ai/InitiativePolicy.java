package ru.mellon.fammcompanion.ai;

import java.util.Random;

/** Lightweight gate for deciding whether an unsolicited interaction is appropriate. */
public final class InitiativePolicy {
    private final Random random = new Random();
    public InitiativeDecision choose(CompanionPersonality personality, RelationshipLevel relationship, boolean notableWorldEvent, boolean conversationRecentlyStarted, boolean playerBusy) {
        if (conversationRecentlyStarted || playerBusy) return InitiativeDecision.STAY_QUIET;
        if (notableWorldEvent && random.nextDouble() < 0.75) return InitiativeDecision.COMMENT_ON_EVENT;
        double chance = 0.08 + personality.initiative() * 0.22;
        chance *= switch (relationship) {
            case HOSTILE -> 0.15;
            case DISLIKE -> 0.4;
            case NEUTRAL -> 0.75;
            case FRIENDSHIP -> 1.0;
            case DEEP_TRUST -> 1.15;
        };
        if (random.nextDouble() > chance) return InitiativeDecision.STAY_QUIET;
        return random.nextBoolean() ? InitiativeDecision.START_CONVERSATION : InitiativeDecision.ASK_QUESTION;
    }
}
