package com.relaxgaming.slotgame.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test JSON serialization/deserialization for all DTOs.
 */
class JsonSerializationTest {
    private ObjectMapper objectMapper;
    
    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
    }
    
    @Test
    void testPositionDTO() throws Exception {
        PositionDTO pos = new PositionDTO(3, 5);
        
        String json = objectMapper.writeValueAsString(pos);
        PositionDTO deserialized = objectMapper.readValue(json, PositionDTO.class);
        
        assertEquals(3, deserialized.getRow());
        assertEquals(5, deserialized.getColumn());
    }
    
    @Test
    void testClusterDTO() throws Exception {
        ClusterDTO cluster = new ClusterDTO("H1", 7, 
            Arrays.asList(new PositionDTO(0, 0), new PositionDTO(1, 0)));
        
        String json = objectMapper.writeValueAsString(cluster);
        ClusterDTO deserialized = objectMapper.readValue(json, ClusterDTO.class);
        
        assertEquals("H1", deserialized.getSymbol());
        assertEquals(7, deserialized.getSize());
        assertEquals(2, deserialized.getPositions().size());
    }
    
    @Test
    void testPayoutDTO() throws Exception {
        PayoutDTO payout = new PayoutDTO("H1", 7, "5-8", 5.0, 5.0);
        
        String json = objectMapper.writeValueAsString(payout);
        PayoutDTO deserialized = objectMapper.readValue(json, PayoutDTO.class);
        
        assertEquals("H1", deserialized.getSymbol());
        assertEquals(7, deserialized.getClusterSize());
        assertEquals("5-8", deserialized.getSizeRange());
        assertEquals(5.0, deserialized.getMultiplier());
        assertEquals(5.0, deserialized.getAmount());
    }
    
    @Test
    void testSeedInfoDTO() throws Exception {
        SeedInfoDTO seedInfo = new SeedInfoDTO("client123", "server456", "hash789", 123456789L);
        
        String json = objectMapper.writeValueAsString(seedInfo);
        SeedInfoDTO deserialized = objectMapper.readValue(json, SeedInfoDTO.class);
        
        assertEquals("client123", deserialized.getClientSeed());
        assertEquals("server456", deserialized.getServerSeed());
        assertEquals("hash789", deserialized.getServerSeedHash());
        assertEquals(123456789L, deserialized.getCombinedSeed());
    }
    
    @Test
    void testGridStateDTO() throws Exception {
        String[][] symbols = {{"H1", "H2"}, {"L5", "L6"}};
        GridStateDTO grid = new GridStateDTO(2, symbols);
        
        String json = objectMapper.writeValueAsString(grid);
        GridStateDTO deserialized = objectMapper.readValue(json, GridStateDTO.class);
        
        assertEquals(2, deserialized.getSize());
        assertEquals("H1", deserialized.getSymbols()[0][0]);
        assertEquals("L6", deserialized.getSymbols()[1][1]);
    }
    
    @Test
    void testSymbolMoveDTO() throws Exception {
        SymbolMoveDTO move = new SymbolMoveDTO(
            new PositionDTO(0, 0),
            new PositionDTO(5, 0),
            "H1"
        );
        
        String json = objectMapper.writeValueAsString(move);
        SymbolMoveDTO deserialized = objectMapper.readValue(json, SymbolMoveDTO.class);
        
        assertEquals(0, deserialized.getFrom().getRow());
        assertEquals(5, deserialized.getTo().getRow());
        assertEquals("H1", deserialized.getSymbol());
    }
    
    @Test
    void testSymbolPlacementDTO() throws Exception {
        SymbolPlacementDTO placement = new SymbolPlacementDTO(
            new PositionDTO(0, 3),
            "L7"
        );
        
        String json = objectMapper.writeValueAsString(placement);
        SymbolPlacementDTO deserialized = objectMapper.readValue(json, SymbolPlacementDTO.class);
        
        assertEquals(0, deserialized.getPosition().getRow());
        assertEquals(3, deserialized.getPosition().getColumn());
        assertEquals("L7", deserialized.getSymbol());
    }
    
    @Test
    void testDestructionDTO() throws Exception {
        DestructionDTO destruction = new DestructionDTO(
            Arrays.asList(new PositionDTO(0, 0)),
            Arrays.asList(new PositionDTO(1, 0)),
            Arrays.asList(new PositionDTO(0, 0), new PositionDTO(1, 0))
        );
        
        String json = objectMapper.writeValueAsString(destruction);
        DestructionDTO deserialized = objectMapper.readValue(json, DestructionDTO.class);
        
        assertEquals(1, deserialized.getClusterPositions().size());
        assertEquals(1, deserialized.getBlockerPositions().size());
        assertEquals(2, deserialized.getAllDestroyed().size());
    }
    
    @Test
    void testAvalancheDTO() throws Exception {
        AvalancheDTO avalanche = new AvalancheDTO(
            Arrays.asList(new SymbolMoveDTO(new PositionDTO(0, 0), new PositionDTO(1, 0), "H1")),
            Arrays.asList(new SymbolPlacementDTO(new PositionDTO(0, 0), "L5"))
        );
        
        String json = objectMapper.writeValueAsString(avalanche);
        AvalancheDTO deserialized = objectMapper.readValue(json, AvalancheDTO.class);
        
        assertEquals(1, deserialized.getMoves().size());
        assertEquals(1, deserialized.getPlacements().size());
    }
    
    @Test
    void testGambleOutcomeDTO() throws Exception {
        GambleOutcomeDTO gamble = new GambleOutcomeDTO("GAMBLE", 10.0, 20.0, true);
        
        String json = objectMapper.writeValueAsString(gamble);
        GambleOutcomeDTO deserialized = objectMapper.readValue(json, GambleOutcomeDTO.class);
        
        assertEquals("GAMBLE", deserialized.getChoice());
        assertEquals(10.0, deserialized.getOriginalAmount());
        assertEquals(20.0, deserialized.getFinalAmount());
        assertTrue(deserialized.getWon());
    }
    
    @Test
    void testGambleOutcomeDTOWithNull() throws Exception {
        GambleOutcomeDTO gamble = new GambleOutcomeDTO("COLLECT", 10.0, 10.0, null);
        
        String json = objectMapper.writeValueAsString(gamble);
        GambleOutcomeDTO deserialized = objectMapper.readValue(json, GambleOutcomeDTO.class);
        
        assertEquals("COLLECT", deserialized.getChoice());
        assertNull(deserialized.getWon());
    }
    
    @Test
    void testSpinStateDTO() throws Exception {
        SpinStateDTO spin = new SpinStateDTO();
        spin.setSpinNumber(0);
        spin.setGridBefore(new GridStateDTO(8, new String[8][8]));
        spin.setClusters(Collections.emptyList());
        spin.setPayouts(Collections.emptyList());
        spin.setSpinWin(0.0);
        spin.setGridAfter(new GridStateDTO(8, new String[8][8]));
        spin.setHasWin(false);
        
        String json = objectMapper.writeValueAsString(spin);
        SpinStateDTO deserialized = objectMapper.readValue(json, SpinStateDTO.class);
        
        assertEquals(0, deserialized.getSpinNumber());
        assertFalse(deserialized.isHasWin());
    }
    
    @Test
    void testGameResponse() throws Exception {
        GameResponse response = new GameResponse();
        response.setRoundId("test-123");
        response.setSeedInfo(new SeedInfoDTO("c", "s", "h", 123L));
        response.setBetAmount(10.0);
        response.setTotalWin(15.0);
        response.setInitialGrid(new GridStateDTO(8, new String[8][8]));
        response.setSpins(Collections.emptyList());
        response.setFinalAmount(15.0);
        response.setTimestamp(System.currentTimeMillis());
        
        String json = objectMapper.writeValueAsString(response);
        GameResponse deserialized = objectMapper.readValue(json, GameResponse.class);
        
        assertEquals("test-123", deserialized.getRoundId());
        assertEquals(10.0, deserialized.getBetAmount());
        assertEquals(15.0, deserialized.getTotalWin());
    }
}

