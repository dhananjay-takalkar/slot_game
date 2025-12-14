package com.relaxgaming.slotgame;

import com.relaxgaming.slotgame.avalanche.AvalancheProcessor;
import com.relaxgaming.slotgame.calculator.PayoutCalculator;
import com.relaxgaming.slotgame.config.ConfigurationFactory;
import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.config.SymbolWeightConfig;
import com.relaxgaming.slotgame.destroyer.SymbolDestroyer;
import com.relaxgaming.slotgame.detector.ClusterDetector;
import com.relaxgaming.slotgame.dto.GameResponse;
import com.relaxgaming.slotgame.dto.ResponseBuilder;
import com.relaxgaming.slotgame.engine.GameRoundEngine;
import com.relaxgaming.slotgame.engine.GameRoundResult;
import com.relaxgaming.slotgame.generator.GridGenerator;
import com.relaxgaming.slotgame.generator.RoundSeeds;
import com.relaxgaming.slotgame.generator.SymbolGenerator;

// Service layer for game operations
public class GameService {
        private final SymbolWeightConfig symbolWeightConfig;

        public GameService(SymbolWeightConfig symbolWeightConfig) {
                this.symbolWeightConfig = symbolWeightConfig;
        }

        // Plays a game round with provably fair seeds
        public GameResponse playRound(String clientSeed, String serverSeed, double betAmount) {
                RoundSeeds roundSeeds = new RoundSeeds(clientSeed, serverSeed);
                GameRoundEngine gameEngine = createSeededGameEngine(roundSeeds.getCombinedSeed());
                GameRoundResult roundResult = gameEngine.playRound(betAmount, roundSeeds);
                return ResponseBuilder.buildResponse(roundResult, null);
        }

        // TODO: Maybe cache engines for same seed? Probably not worth it
        private GameRoundEngine createSeededGameEngine(long seed) {
                SymbolGenerator symbolGenerator = new SymbolGenerator(symbolWeightConfig, seed);
                GridGenerator gridGenerator = new GridGenerator(symbolGenerator, GameConstants.GRID_SIZE);

                // Could optimize by reusing detectors, but keeping it simple for now

                ClusterDetector clusterDetector = new ClusterDetector(
                                GameConstants.GRID_SIZE,
                                GameConstants.MIN_CLUSTER_SIZE);

                PayoutCalculator payoutCalculator = new PayoutCalculator(
                                ConfigurationFactory.createPayoutConfig());

                SymbolDestroyer symbolDestroyer = new SymbolDestroyer(GameConstants.GRID_SIZE);

                AvalancheProcessor avalancheProcessor = new AvalancheProcessor(
                                gridGenerator,
                                GameConstants.GRID_SIZE);

                return new GameRoundEngine(
                                gridGenerator,
                                clusterDetector,
                                payoutCalculator,
                                symbolDestroyer,
                                avalancheProcessor);
        }
}
