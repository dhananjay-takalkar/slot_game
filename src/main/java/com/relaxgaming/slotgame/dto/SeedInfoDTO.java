package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO for provably fair seed information.
 * Allows clients to verify game fairness.
 */
public class SeedInfoDTO {
    @JsonProperty("clientSeed")
    private String clientSeed;
    
    @JsonProperty("serverSeed")
    private String serverSeed;  // Revealed AFTER round completes
    
    @JsonProperty("serverSeedHash")
    private String serverSeedHash;  // Shown BEFORE round starts
    
    @JsonProperty("combinedSeed")
    private long combinedSeed;  // For technical verification
    
    /**
     * Default constructor for Jackson.
     */
    public SeedInfoDTO() {
    }
    
    /**
     * Creates a new seed info DTO.
     * 
     * @param clientSeed the client-provided seed
     * @param serverSeed the server-generated seed
     * @param serverSeedHash the hash of server seed
     * @param combinedSeed the combined seed used for generation
     */
    public SeedInfoDTO(String clientSeed, String serverSeed, 
                       String serverSeedHash, long combinedSeed) {
        this.clientSeed = clientSeed;
        this.serverSeed = serverSeed;
        this.serverSeedHash = serverSeedHash;
        this.combinedSeed = combinedSeed;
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
    
    public String getServerSeedHash() {
        return serverSeedHash;
    }
    
    public void setServerSeedHash(String serverSeedHash) {
        this.serverSeedHash = serverSeedHash;
    }
    
    public long getCombinedSeed() {
        return combinedSeed;
    }
    
    public void setCombinedSeed(long combinedSeed) {
        this.combinedSeed = combinedSeed;
    }
}

