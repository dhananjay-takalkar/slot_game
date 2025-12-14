package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Complete game response for a round.
 * Contains all data needed for frontend display and animation.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GameResponse {
    @JsonProperty("roundId")
    private String roundId;
    
    @JsonProperty("seedInfo")
    private SeedInfoDTO seedInfo;  // Provably fair seed information
    
    @JsonProperty("betAmount")
    private double betAmount;
    
    @JsonProperty("totalWin")
    private double totalWin;
    
    @JsonProperty("initialGrid")
    private GridStateDTO initialGrid;
    
    @JsonProperty("spins")
    private List<SpinStateDTO> spins;
    
    @JsonProperty("gamble")
    private GambleOutcomeDTO gamble;
    
    @JsonProperty("finalAmount")
    private double finalAmount;
    
    @JsonProperty("timestamp")
    private long timestamp;
    
    /**
     * Default constructor for Jackson.
     */
    public GameResponse() {
    }
    
    public String getRoundId() {
        return roundId;
    }
    
    public void setRoundId(String roundId) {
        this.roundId = roundId;
    }
    
    public SeedInfoDTO getSeedInfo() {
        return seedInfo;
    }
    
    public void setSeedInfo(SeedInfoDTO seedInfo) {
        this.seedInfo = seedInfo;
    }
    
    public double getBetAmount() {
        return betAmount;
    }
    
    public void setBetAmount(double betAmount) {
        this.betAmount = betAmount;
    }
    
    public double getTotalWin() {
        return totalWin;
    }
    
    public void setTotalWin(double totalWin) {
        this.totalWin = totalWin;
    }
    
    public GridStateDTO getInitialGrid() {
        return initialGrid;
    }
    
    public void setInitialGrid(GridStateDTO initialGrid) {
        this.initialGrid = initialGrid;
    }
    
    public List<SpinStateDTO> getSpins() {
        return spins;
    }
    
    public void setSpins(List<SpinStateDTO> spins) {
        this.spins = spins;
    }
    
    public GambleOutcomeDTO getGamble() {
        return gamble;
    }
    
    public void setGamble(GambleOutcomeDTO gamble) {
        this.gamble = gamble;
    }
    
    public double getFinalAmount() {
        return finalAmount;
    }
    
    public void setFinalAmount(double finalAmount) {
        this.finalAmount = finalAmount;
    }
    
    public long getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}

