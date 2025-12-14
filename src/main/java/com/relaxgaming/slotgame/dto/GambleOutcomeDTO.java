package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO for gamble outcome.
 * Represents the player's choice and result.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GambleOutcomeDTO {
    @JsonProperty("choice")
    private String choice;  // "GAMBLE" or "COLLECT"
    
    @JsonProperty("originalAmount")
    private double originalAmount;
    
    @JsonProperty("finalAmount")
    private double finalAmount;
    
    @JsonProperty("won")
    private Boolean won;  // null if not gambled
    
    /**
     * Default constructor for Jackson.
     */
    public GambleOutcomeDTO() {
    }
    
    /**
     * Creates a new gamble outcome DTO.
     * 
     * @param choice the player's choice ("GAMBLE" or "COLLECT")
     * @param originalAmount the original win amount
     * @param finalAmount the final amount after gamble/collect
     * @param won true if won, false if lost, null if didn't gamble
     */
    public GambleOutcomeDTO(String choice, double originalAmount, 
                            double finalAmount, Boolean won) {
        this.choice = choice;
        this.originalAmount = originalAmount;
        this.finalAmount = finalAmount;
        this.won = won;
    }
    
    public String getChoice() {
        return choice;
    }
    
    public void setChoice(String choice) {
        this.choice = choice;
    }
    
    public double getOriginalAmount() {
        return originalAmount;
    }
    
    public void setOriginalAmount(double originalAmount) {
        this.originalAmount = originalAmount;
    }
    
    public double getFinalAmount() {
        return finalAmount;
    }
    
    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }
    
    public Boolean getWon() {
        return won;
    }
    
    public void setWon(Boolean won) {
        this.won = won;
    }
}

