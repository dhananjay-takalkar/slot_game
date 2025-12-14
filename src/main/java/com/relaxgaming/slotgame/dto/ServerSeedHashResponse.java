package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response DTO for server seed hash endpoint.
 */
public class ServerSeedHashResponse {
    @JsonProperty("serverSeedHash")
    private String serverSeedHash;

    @JsonProperty("serverSeed")
    private String serverSeed; // For internal use, can be removed in production

    /**
     * Default constructor for Jackson.
     */
    public ServerSeedHashResponse() {
    }

    /**
     * Creates a new server seed hash response.
     * 
     * @param serverSeedHash the hash of the server seed
     * @param serverSeed     the server seed (for internal use)
     */
    public ServerSeedHashResponse(String serverSeedHash, String serverSeed) {
        this.serverSeedHash = serverSeedHash;
        this.serverSeed = serverSeed;
    }

    public String getServerSeedHash() {
        return serverSeedHash;
    }

    public void setServerSeedHash(String serverSeedHash) {
        this.serverSeedHash = serverSeedHash;
    }

    public String getServerSeed() {
        return serverSeed;
    }

    public void setServerSeed(String serverSeed) {
        this.serverSeed = serverSeed;
    }
}
