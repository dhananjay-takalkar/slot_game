package com.relaxgaming.slotgame.gamble;

/**
 * Manages gamble choices and processes outcomes.
 * Coordinates between player choice and gamble engine.
 */
public class GambleManager {
    private final GambleEngine engine;

    /**
     * Creates a new gamble manager.
     *
     * @param engine the gamble engine
     */
    public GambleManager(GambleEngine engine) {
        this.engine = engine;
    }

    /**
     * Processes a player's gamble choice.
     *
     * @param winAmount the amount won in the round
     * @param choice    the player's choice (GAMBLE or COLLECT)
     * @return the gamble outcome
     */
    public GambleOutcome processGambleChoice(double winAmount, GambleChoice choice) {
        if (choice == GambleChoice.COLLECT) {
            return GambleOutcome.collected(winAmount);
        } else {
            GambleResult result = engine.performGamble(winAmount);
            return GambleOutcome.fromGambleResult(result);
        }
    }

    /**
     * Gets the gamble engine.
     *
     * @return the engine
     */
    public GambleEngine getEngine() {
        return engine;
    }
}
