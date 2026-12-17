package ru.mellon.fammcompanion.ai;

/** Personality is separate from relationship: trust does not erase Famm's character. */
public record CompanionPersonality(double sarcasm, double curiosity, double sociability, double stubbornness, double initiative) {
    public CompanionPersonality {
        sarcasm = clamp(sarcasm);
        curiosity = clamp(curiosity);
        sociability = clamp(sociability);
        stubbornness = clamp(stubbornness);
        initiative = clamp(initiative);
    }
    private static double clamp(double value) { return Math.max(0.0, Math.min(1.0, value)); }
    public static CompanionPersonality defaultFamm() { return new CompanionPersonality(0.8, 0.75, 0.6, 0.7, 0.65); }
}
