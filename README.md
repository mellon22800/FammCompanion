# Famm Companion

Minecraft Java Edition 1.21.1 · NeoForge 21.1.x · Java 21

This repository contains the initial code foundation for Famm Companion. The current milestone is a buildable mod framework with relationship, personality, initiative, and memory logic.

## Current implementation
- NeoForge mod entry point and metadata.
- Relationship score model (0–100) with five relationship levels.
- Relationship event rules with diminishing returns for repeated identical actions.
- Personality parameters kept separate from relationship.
- Initiative policy for deciding whether Famm should start a conversation or comment on a notable event.
- In-memory memory-entry model.

## Not implemented yet
- First-world-entry spawn beside the player.
- Registered companion entity, renderer, and converted supplied model.
- Persistent world/player memory and relationship storage.
- Actual language-model inference or model training/adaptation.
- World-event observation, pathfinding, radial menu, animations, and companion actions.

This is a development foundation, not yet a finished playable companion.

## Build
Use JDK 21 and Gradle 8.10.2, then run: gradle build

GitHub Actions builds the JAR on every push to main and on manual workflow dispatch. The output is published as a workflow artifact.
