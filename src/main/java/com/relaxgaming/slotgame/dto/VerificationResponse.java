package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response DTO for round verification.
 */
public class VerificationResponse {
    @JsonProperty("verified")
    private boolean verified;

    @JsonProperty("message")
    private String message;

    @JsonProperty("replayedRound")
    private GameResponse replayedRound;

    /**
     * Default constructor for Jackson.
     */
    public VerificationResponse() {
    }

    /**
     * Creates a new verification response.
     * 
     * @param verified      whether the round was verified
     * @param message       verification message
     * @param replayedRound the replayed round result
     */
    public VerificationResponse(boolean verified, String message, GameResponse replayedRound) {
        this.verified = verified;
        this.message = message;
        this.replayedRound = replayedRound;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public GameResponse getReplayedRound() {
        return replayedRound;
    }

    public void setReplayedRound(GameResponse replayedRound) {
        this.replayedRound = replayedRound;
    }
}
