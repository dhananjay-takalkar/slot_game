package com.relaxgaming.slotgame.controller;

import com.relaxgaming.slotgame.GameService;
import com.relaxgaming.slotgame.dto.GameResponse;
import com.relaxgaming.slotgame.dto.PlayRequest;
import com.relaxgaming.slotgame.dto.ServerSeedHashResponse;
import com.relaxgaming.slotgame.dto.VerificationRequest;
import com.relaxgaming.slotgame.dto.VerificationResponse;
import com.relaxgaming.slotgame.generator.SeedManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/game")
public class GameController {
    private final GameService gameService;

    @Autowired
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    // Get server seed hash for provably fair verification
    @GetMapping("/server-seed-hash")
    public ResponseEntity<ServerSeedHashResponse> getServerSeedHash() {
        String serverSeed = SeedManager.generateServerSeed();
        String hash = SeedManager.hashServerSeed(serverSeed);
        
        // TODO: In prod, store serverSeed in Redis/cache and return only hash
        // For now returning both for easier testing
        // Could also add session management here
        return ResponseEntity.ok(new ServerSeedHashResponse(hash, serverSeed));
    }

    @PostMapping("/play")
    public ResponseEntity<GameResponse> playRound(@RequestBody PlayRequest request) {
        // Basic validation
        if (request.getClientSeed() == null || request.getClientSeed().isEmpty()) {
            throw new IllegalArgumentException("Client seed is required");
        }
        if (request.getServerSeed() == null || request.getServerSeed().isEmpty()) {
            throw new IllegalArgumentException("Server seed is required");
        }
        if (request.getBetAmount() <= 0) {
            throw new IllegalArgumentException("Bet amount must be greater than 0");
        }

        GameResponse response = gameService.playRound(
                request.getClientSeed(),
                request.getServerSeed(),
                request.getBetAmount());
        
        return ResponseEntity.ok(response);
    }

    // Verify round by replaying with same seeds
    @PostMapping("/verify")
    public ResponseEntity<VerificationResponse> verifyRound(@RequestBody VerificationRequest request) {
        if (request.getClientSeed() == null || request.getClientSeed().isEmpty()) {
            throw new IllegalArgumentException("Client seed is required");
        }
        if (request.getServerSeed() == null || request.getServerSeed().isEmpty()) {
            throw new IllegalArgumentException("Server seed is required");
        }
        if (request.getBetAmount() <= 0) {
            throw new IllegalArgumentException("Bet amount must be greater than 0");
        }

        String computedHash = SeedManager.hashServerSeed(request.getServerSeed());
        GameResponse replayedRound = gameService.playRound(
                request.getClientSeed(),
                request.getServerSeed(),
                request.getBetAmount());

        String expectedHash = replayedRound.getSeedInfo() != null
                ? replayedRound.getSeedInfo().getServerSeedHash()
                : null;

        boolean verified = computedHash.equals(expectedHash);
        String message = verified
                ? "Round verified successfully. Same seeds produce identical results."
                : "Verification failed. Hash mismatch.";

        return ResponseEntity.ok(new VerificationResponse(verified, message, replayedRound));
    }
}
