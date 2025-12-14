package com.relaxgaming.slotgame.controller;

import com.relaxgaming.slotgame.dto.SimulationRequest;
import com.relaxgaming.slotgame.simulation.SimulationConfig;
import com.relaxgaming.slotgame.simulation.SimulationEngine;
import com.relaxgaming.slotgame.simulation.SimulationResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/simulation")
public class SimulationController {
    private final SimulationEngine simulationEngine;

    @Autowired
    public SimulationController(SimulationEngine simulationEngine) {
        this.simulationEngine = simulationEngine;
    }

    @PostMapping("/run")
    public ResponseEntity<SimulationResult> runSimulation(@RequestBody SimulationRequest request) {
        if (request.getNumberOfRounds() <= 0) {
            throw new IllegalArgumentException("Number of rounds must be greater than 0");
        }
        if (request.getBetAmount() <= 0) {
            throw new IllegalArgumentException("Bet amount must be greater than 0");
        }

        SimulationConfig config = SimulationConfig.builder()
                .numberOfRounds(request.getNumberOfRounds())
                .betAmount(request.getBetAmount())
                .randomSeed(request.getRandomSeed())
                .collectDetailedStats(request.isCollectDetailedStats())
                .build();

        SimulationResult result = simulationEngine.runSimulation(config);
        return ResponseEntity.ok(result);
    }
}
