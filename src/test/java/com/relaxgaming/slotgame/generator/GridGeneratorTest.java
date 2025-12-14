package com.relaxgaming.slotgame.generator;

import com.relaxgaming.slotgame.config.ConfigurationFactory;
import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.config.SymbolWeightConfig;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for GridGenerator class.
 */
class GridGeneratorTest {
    
    private SymbolWeightConfig weightConfig;
    
    @BeforeEach
    void setUp() {
        weightConfig = ConfigurationFactory.createSymbolWeightConfig();
    }
    
    @Test
    void testGenerateInitialGrid_CorrectSize() {
        SymbolGenerator symbolGen = new SymbolGenerator(weightConfig, 12345L);
        GridGenerator gridGen = new GridGenerator(symbolGen, GameConstants.GRID_SIZE);
        
        Grid grid = gridGen.generateInitialGrid();
        
        assertEquals(8, grid.getSize());
    }
    
    @Test
    void testGenerateInitialGrid_FullyPopulated() {
        SymbolGenerator symbolGen = new SymbolGenerator(weightConfig, 12345L);
        GridGenerator gridGen = new GridGenerator(symbolGen, GameConstants.GRID_SIZE);
        
        Grid grid = gridGen.generateInitialGrid();
        
        // Verify no EMPTY cells
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Position pos = new Position(row, col);
                Symbol symbol = grid.getSymbol(pos);
                assertNotEquals(Symbol.EMPTY, symbol,
                    "Position " + pos + " should not be EMPTY");
            }
        }
    }
    
    @Test
    void testGenerateInitialGrid_NoBlockers() {
        SymbolGenerator symbolGen = new SymbolGenerator(weightConfig, 12345L);
        GridGenerator gridGen = new GridGenerator(symbolGen, GameConstants.GRID_SIZE);
        
        Grid grid = gridGen.generateInitialGrid();
        
        // Verify no BLOCKER symbols
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Position pos = new Position(row, col);
                Symbol symbol = grid.getSymbol(pos);
                assertNotEquals(Symbol.BLOCKER, symbol,
                    "Position " + pos + " should not be BLOCKER");
            }
        }
    }
    
    @Test
    void testGenerateInitialGrid_Deterministic() {
        long seed = 54321L;
        
        // Generate grid 1
        SymbolGenerator symbolGen1 = new SymbolGenerator(weightConfig, seed);
        GridGenerator gridGen1 = new GridGenerator(symbolGen1, 8);
        Grid grid1 = gridGen1.generateInitialGrid();
        
        // Generate grid 2 with same seed
        SymbolGenerator symbolGen2 = new SymbolGenerator(weightConfig, seed);
        GridGenerator gridGen2 = new GridGenerator(symbolGen2, 8);
        Grid grid2 = gridGen2.generateInitialGrid();
        
        // Grids should be identical
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Position pos = new Position(row, col);
                assertEquals(grid1.getSymbol(pos), grid2.getSymbol(pos),
                    "Mismatch at position " + pos);
            }
        }
    }
    
    @Test
    void testGenerateInitialGrid_DifferentSeedsDifferentGrids() {
        SymbolGenerator symbolGen1 = new SymbolGenerator(weightConfig, 111L);
        GridGenerator gridGen1 = new GridGenerator(symbolGen1, 8);
        Grid grid1 = gridGen1.generateInitialGrid();
        
        SymbolGenerator symbolGen2 = new SymbolGenerator(weightConfig, 222L);
        GridGenerator gridGen2 = new GridGenerator(symbolGen2, 8);
        Grid grid2 = gridGen2.generateInitialGrid();
        
        // Grids should be different
        boolean foundDifference = false;
        for (int row = 0; row < 8 && !foundDifference; row++) {
            for (int col = 0; col < 8 && !foundDifference; col++) {
                Position pos = new Position(row, col);
                if (grid1.getSymbol(pos) != grid2.getSymbol(pos)) {
                    foundDifference = true;
                }
            }
        }
        
        assertTrue(foundDifference, "Different seeds should produce different grids");
    }
    
    @Test
    void testGenerateAvalancheSymbol_ReturnsValidSymbol() {
        SymbolGenerator symbolGen = new SymbolGenerator(weightConfig, 12345L);
        GridGenerator gridGen = new GridGenerator(symbolGen, 8);
        
        Symbol symbol = gridGen.generateAvalancheSymbol();
        
        assertNotNull(symbol);
        assertNotEquals(Symbol.BLOCKER, symbol);
        assertNotEquals(Symbol.EMPTY, symbol);
    }
    
    @Test
    void testGenerateAvalancheSymbol_CanGenerateAllSymbols() {
        SymbolGenerator symbolGen = new SymbolGenerator(weightConfig, 12345L);
        GridGenerator gridGen = new GridGenerator(symbolGen, 8);
        
        Set<Symbol> generatedSymbols = new HashSet<>();
        
        // Generate many symbols
        for (int i = 0; i < 1000; i++) {
            Symbol symbol = gridGen.generateAvalancheSymbol();
            generatedSymbols.add(symbol);
        }
        
        // Should include paying symbols and WR
        assertTrue(generatedSymbols.size() >= 8, 
            "Should generate at least 8 different symbol types");
    }
    
    @Test
    void testGenerateInitialGrid_UsesGridSize() {
        SymbolGenerator symbolGen = new SymbolGenerator(weightConfig, 12345L);
        GridGenerator gridGen = new GridGenerator(symbolGen, 5);
        
        Grid grid = gridGen.generateInitialGrid();
        
        assertEquals(5, grid.getSize());
        
        // Verify all positions filled
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                Position pos = new Position(row, col);
                assertNotEquals(Symbol.EMPTY, grid.getSymbol(pos));
            }
        }
    }
    
    @Test
    void testDeterministicGeneration_WithRoundSeeds() {
        // Test provably fair: same RoundSeeds produce same grid
        RoundSeeds roundSeeds1 = new RoundSeeds("client123", "server456");
        RoundSeeds roundSeeds2 = new RoundSeeds("client123", "server456");
        
        // Generate grid 1
        SymbolGenerator symbolGen1 = new SymbolGenerator(weightConfig, roundSeeds1.getCombinedSeed());
        GridGenerator gridGen1 = new GridGenerator(symbolGen1, 8);
        Grid grid1 = gridGen1.generateInitialGrid();
        
        // Generate grid 2
        SymbolGenerator symbolGen2 = new SymbolGenerator(weightConfig, roundSeeds2.getCombinedSeed());
        GridGenerator gridGen2 = new GridGenerator(symbolGen2, 8);
        Grid grid2 = gridGen2.generateInitialGrid();
        
        // Should be identical
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Position pos = new Position(row, col);
                assertEquals(grid1.getSymbol(pos), grid2.getSymbol(pos),
                    "Provably fair test failed at position " + pos);
            }
        }
    }
    
    @Test
    void testStatisticalDistribution() {
        // Generate multiple grids and verify distribution
        SymbolGenerator symbolGen = new SymbolGenerator(weightConfig, 77777L);
        GridGenerator gridGen = new GridGenerator(symbolGen, 8);
        
        Map<Symbol, Integer> totalCounts = new EnumMap<>(Symbol.class);
        
        int numGrids = 100; // 100 grids * 64 symbols = 6400 symbols
        for (int i = 0; i < numGrids; i++) {
            // Need new generator for each grid to get independent grids
            symbolGen = new SymbolGenerator(weightConfig, 77777L + i);
            gridGen = new GridGenerator(symbolGen, 8);
            Grid grid = gridGen.generateInitialGrid();
            
            Map<Symbol, Integer> gridCounts = GridValidator.getSymbolDistribution(grid);
            for (Map.Entry<Symbol, Integer> entry : gridCounts.entrySet()) {
                totalCounts.put(entry.getKey(), 
                    totalCounts.getOrDefault(entry.getKey(), 0) + entry.getValue());
            }
        }
        
        int totalSymbols = numGrids * 64;
        int expectedPerSymbol = totalSymbols / 9; // 9 symbols
        
        // Allow 25% variance for statistical tests
        int tolerance = (int) (expectedPerSymbol * 0.25);
        
        for (Symbol symbol : Arrays.asList(Symbol.H1, Symbol.H2, Symbol.H3, Symbol.H4,
                                            Symbol.L5, Symbol.L6, Symbol.L7, Symbol.L8, Symbol.WR)) {
            int count = totalCounts.getOrDefault(symbol, 0);
            assertTrue(count >= expectedPerSymbol - tolerance && count <= expectedPerSymbol + tolerance,
                "Symbol " + symbol + " count " + count + " outside expected range");
        }
    }
}

