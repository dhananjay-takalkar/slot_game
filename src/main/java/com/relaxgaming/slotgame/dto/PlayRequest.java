package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request DTO for playing a game round.
 */
public class PlayRequest {
    @JsonProperty("clientSeed")
    private String clientSeed;

    @JsonProperty("serverSeed")
    private String serverSeed;

    @JsonProperty("betAmount")
    private double betAmount;

    /**
     * Default constructor for Jackson.
     */
    public PlayRequest() {
    }

    /**
     * Creates a new play request.
     * 
     * @param clientSeed the client-provided seed
     * @param serverSeed the server seed
     * @param betAmount  the bet amount
     */
    public PlayRequest(String clientSeed, String serverSeed, double betAmount) {
        this.clientSeed = clientSeed;
        this.serverSeed = serverSeed;
        this.betAmount = betAmount;
    }

    public String getClientSeed() {
        return clientSeed;
    }

    public void setClientSeed(String clientSeed) {
        this.clientSeed = clientSeed;
    }

    public String getServerSeed() {
        return serverSeed;
    }

    public void setServerSeed(String serverSeed) {
        this.serverSeed = serverSeed;
    }

    public double getBetAmount() {
        return betAmount;
    }

    public void setBetAmount(double betAmount) {
        this.betAmount = betAmount;
    }
}
