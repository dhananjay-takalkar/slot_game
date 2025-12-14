package com.relaxgaming.slotgame.gamble;

/**
 * Immutable outcome of a gamble decision.
 * Represents the final result including the player's choice.
 */
public class GambleOutcome {
    private final GambleChoice choice;
    private final double originalAmount;
    private final double finalAmount;
    private final boolean gambled;
    private final Boolean won;  // null if not gambled
    
    /**
     * Creates a new gamble outcome.
     * 
     * @param choice the player's choice
     * @param originalAmount the original win amount
     * @param finalAmount the final amount after gamble/collect
     * @param gambled true if player gambled, false if collected
     * @param won true if won gamble, false if lost, null if didn't gamble
     */
    private GambleOutcome(GambleChoice choice, 
                         double originalAmount, 
                         double finalAmount, 
                         boolean gambled, 
                         Boolean won) {
        this.choice = choice;
        this.originalAmount = originalAmount;
        this.finalAmount = finalAmount;
        this.gambled = gambled;
        this.won = won;
    }
    
    /**
     * Factory method for when player collects without gambling.
     * 
     * @param amount the amount collected
     * @return gamble outcome for collect choice
     */
    public static GambleOutcome collected(double amount) {
        return new GambleOutcome(
            GambleChoice.COLLECT,
            amount,
            amount,
            false,
            null
        );
    }
    
    /**
     * Factory method for creating outcome from a gamble result.
     * 
     * @param result the gamble result
     * @return gamble outcome for gamble choice
     */
    public static GambleOutcome fromGambleResult(GambleResult result) {
        return new GambleOutcome(
            GambleChoice.GAMBLE,
            result.getOriginalAmount(),
            result.getFinalAmount(),
            true,
            result.isWon()
        );
    }
    
    /**
     * Gets the player's choice.
     * 
     * @return the choice
     */
    public GambleChoice getChoice() {
        return choice;
    }
    
    /**
     * Gets the original win amount.
     * 
     * @return the original amount
     */
    public double getOriginalAmount() {
        return originalAmount;
    }
    
    /**
     * Gets the final amount after gamble/collect.
     * 
     * @return the final amount
     */
    public double getFinalAmount() {
        return finalAmount;
    }
    
    /**
     * Checks if the player gambled.
     * 
     * @return true if gambled, false if collected
     */
    public boolean isGambled() {
        return gambled;
    }
    
    /**
     * Gets the gamble result (win/loss).
     * 
     * @return true if won, false if lost, null if didn't gamble
     */
    public Boolean getWon() {
        return won;
    }
    
    @Override
    public String toString() {
        return "GambleOutcome{" +
                "choice=" + choice +
                ", originalAmount=" + originalAmount +
                ", finalAmount=" + finalAmount +
                ", gambled=" + gambled +
                ", won=" + won +
                '}';
    }
}

