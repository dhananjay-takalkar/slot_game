package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.relaxgaming.slotgame.avalanche.AvalancheProcessor;
import com.relaxgaming.slotgame.calculator.PayoutCalculator;
import com.relaxgaming.slotgame.config.ConfigurationFactory;
import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.config.PayoutConfig;
import com.relaxgaming.slotgame.config.SymbolWeightConfig;
import com.relaxgaming.slotgame.destroyer.SymbolDestroyer;
import com.relaxgaming.slotgame.detector.ClusterDetector;
import com.relaxgaming.slotgame.engine.GameRoundEngine;
import com.relaxgaming.slotgame.engine.GameRoundResult;
import com.relaxgaming.slotgame.gamble.GambleChoice;
import com.relaxgaming.slotgame.gamble.GambleEngine;
import com.relaxgaming.slotgame.gamble.GambleManager;
import com.relaxgaming.slotgame.gamble.GambleOutcome;
import com.relaxgaming.slotgame.generator.GridGenerator;
import com.relaxgaming.slotgame.generator.RoundSeeds;
import com.relaxgaming.slotgame.generator.SymbolGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for ResponseBuilder.
 */
class ResponseBuilderTest {
    private GameRoundEngine engine;
    private ObjectMapper objectMapper;
    
    @BeforeEach
    void setUp() {
        PayoutConfig payoutConfig = ConfigurationFactory.createPayoutConfig();
        SymbolWeightConfig symbolWeightConfig = ConfigurationFactory.createSymbolWeightConfig();
        SymbolGenerator symbolGenerator = new SymbolGenerator(symbolWeightConfig, 12345L);
        GridGenerator gridGenerator = new GridGenerator(symbolGenerator, GameConstants.GRID_SIZE);
        ClusterDetector clusterDetector = new ClusterDetector(GameConstants.GRID_SIZE, GameConstants.MIN_CLUSTER_SIZE);
        PayoutCalculator payoutCalculator = new PayoutCalculator(payoutConfig);
        SymbolDestroyer symbolDestroyer = new SymbolDestroyer(GameConstants.GRID_SIZE);
        AvalancheProcessor avalancheProcessor = new AvalancheProcessor(gridGenerator, GameConstants.GRID_SIZE);
        
        engine = new GameRoundEngine(gridGenerator, clusterDetector, payoutCalculator, 
                                     symbolDestroyer, avalancheProcessor);
        objectMapper = new ObjectMapper();
    }
    
    @Test
    void testBuildCompleteResponse() throws Exception {
        // Play a game round
        RoundSeeds roundSeeds = new RoundSeeds("client123", "server456");
        GameRoundResult roundResult = engine.playRound(10.0, roundSeeds);
        
        // Create gamble outcome
        GambleOutcome gambleOutcome = GambleOutcome.collected(roundResult.getTotalWinAmount());
        
        // Build response
        GameResponse response = ResponseBuilder.buildResponse(roundResult, gambleOutcome);
        
        // Verify all fields populated
        assertNotNull(response.getRoundId());
        assertNotNull(response.getSeedInfo());
        assertEquals(10.0, response.getBetAmount());
        assertNotNull(response.getInitialGrid());
        assertNotNull(response.getSpins());
        assertFalse(response.getSpins().isEmpty());
        assertNotNull(response.getGamble());
        assertTrue(response.getTimestamp() > 0);
    }
    
    @Test
    void testJsonSerialization() throws Exception {
        // Play a game round
        RoundSeeds roundSeeds = new RoundSeeds("client123", "server456");
        GameRoundResult roundResult = engine.playRound(10.0, roundSeeds);
        GambleOutcome gambleOutcome = GambleOutcome.collected(roundResult.getTotalWinAmount());
        
        // Build response
        GameResponse response = ResponseBuilder.buildResponse(roundResult, gambleOutcome);
        
        // Serialize to JSON
        String json = objectMapper.writeValueAsString(response);
        assertNotNull(json);
        assertFalse(json.isEmpty());
        
        // Deserialize back
        GameResponse deserialized = objectMapper.readValue(json, GameResponse.class);
        assertNotNull(deserialized);
        
        // Verify key fields
        assertEquals(response.getRoundId(), deserialized.getRoundId());
        assertEquals(response.getBetAmount(), deserialized.getBetAmount());
        assertEquals(response.getTotalWin(), deserialized.getTotalWin());
        assertEquals(response.getFinalAmount(), deserialized.getFinalAmount());
    }
    
    @Test
    void testSeedInfoConversion() {
        RoundSeeds roundSeeds = new RoundSeeds("myClientSeed", "myServerSeed");
        GameRoundResult roundResult = engine.playRound(10.0, roundSeeds);
        GameResponse response = ResponseBuilder.buildResponse(roundResult, null);
        
        SeedInfoDTO seedInfo = response.getSeedInfo();
        assertNotNull(seedInfo);
        assertEquals("myClientSeed", seedInfo.getClientSeed());
        assertEquals("myServerSeed", seedInfo.getServerSeed());
        assertNotNull(seedInfo.getServerSeedHash());
        assertTrue(seedInfo.getCombinedSeed() != 0);
    }
    
    @Test
    void testGridConversion() {
        RoundSeeds roundSeeds = new RoundSeeds("client", "server");
        GameRoundResult roundResult = engine.playRound(10.0, roundSeeds);
        GameResponse response = ResponseBuilder.buildResponse(roundResult, null);
        
        GridStateDTO gridState = response.getInitialGrid();
        assertNotNull(gridState);
        assertEquals(8, gridState.getSize());
        assertNotNull(gridState.getSymbols());
        assertEquals(8, gridState.getSymbols().length);
        assertEquals(8, gridState.getSymbols()[0].length);
    }
    
    @Test
    void testSpinConversion() {
        RoundSeeds roundSeeds = new RoundSeeds("client", "server");
        GameRoundResult roundResult = engine.playRound(10.0, roundSeeds);
        GameResponse response = ResponseBuilder.buildResponse(roundResult, null);
        
        assertNotNull(response.getSpins());
        assertFalse(response.getSpins().isEmpty());
        
        SpinStateDTO firstSpin = response.getSpins().get(0);
        assertEquals(0, firstSpin.getSpinNumber());
        assertNotNull(firstSpin.getGridBefore());
        assertNotNull(firstSpin.getGridAfter());
        assertNotNull(firstSpin.getClusters());
        assertNotNull(firstSpin.getPayouts());
    }
    
    @Test
    void testGambleConversionCollect() {
        RoundSeeds roundSeeds = new RoundSeeds("client", "server");
        GameRoundResult roundResult = engine.playRound(10.0, roundSeeds);
        GambleOutcome gambleOutcome = GambleOutcome.collected(15.0);
        
        GameResponse response = ResponseBuilder.buildResponse(roundResult, gambleOutcome);
        
        GambleOutcomeDTO gambleDTO = response.getGamble();
        assertNotNull(gambleDTO);
        assertEquals("COLLECT", gambleDTO.getChoice());
        assertEquals(15.0, gambleDTO.getOriginalAmount());
        assertEquals(15.0, gambleDTO.getFinalAmount());
        assertNull(gambleDTO.getWon());
    }
    
    @Test
    void testGambleConversionGamble() {
        RoundSeeds roundSeeds = new RoundSeeds("client", "server");
        GameRoundResult roundResult = engine.playRound(10.0, roundSeeds);
        
        // Create a gamble outcome
        GambleEngine gambleEngine = new GambleEngine(new Random(123L), 0.5);
        GambleManager gambleManager = new GambleManager(gambleEngine);
        GambleOutcome gambleOutcome = gambleManager.processGambleChoice(10.0, GambleChoice.GAMBLE);
        
        GameResponse response = ResponseBuilder.buildResponse(roundResult, gambleOutcome);
        
        GambleOutcomeDTO gambleDTO = response.getGamble();
        assertNotNull(gambleDTO);
        assertEquals("GAMBLE", gambleDTO.getChoice());
        assertEquals(10.0, gambleDTO.getOriginalAmount());
        assertNotNull(gambleDTO.getWon());
    }
    
    @Test
    void testNullGambleOutcome() {
        RoundSeeds roundSeeds = new RoundSeeds("client", "server");
        GameRoundResult roundResult = engine.playRound(10.0, roundSeeds);
        GameResponse response = ResponseBuilder.buildResponse(roundResult, null);
        
        assertNull(response.getGamble());
        assertEquals(roundResult.getTotalWinAmount(), response.getFinalAmount());
    }
    
    @Test
    void testJsonContainsAllRequiredFields() throws Exception {
        RoundSeeds roundSeeds = new RoundSeeds("client", "server");
        GameRoundResult roundResult = engine.playRound(10.0, roundSeeds);
        GambleOutcome gambleOutcome = GambleOutcome.collected(roundResult.getTotalWinAmount());
        
        GameResponse response = ResponseBuilder.buildResponse(roundResult, gambleOutcome);
        String json = objectMapper.writeValueAsString(response);
        
        // Verify JSON contains key fields
        assertTrue(json.contains("roundId"));
        assertTrue(json.contains("seedInfo"));
        assertTrue(json.contains("betAmount"));
        assertTrue(json.contains("totalWin"));
        assertTrue(json.contains("initialGrid"));
        assertTrue(json.contains("spins"));
        assertTrue(json.contains("finalAmount"));
        assertTrue(json.contains("timestamp"));
    }
}

