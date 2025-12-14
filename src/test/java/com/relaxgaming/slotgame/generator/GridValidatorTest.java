package com.relaxgaming.slotgame.generator;

import com.relaxgaming.slotgame.config.ConfigurationFactory;
import com.relaxgaming.slotgame.config.SymbolWeightConfig;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for GridValidator class.
 */
class GridValidatorTest {
    
    private SymbolWeightConfig weightConfig;
    
    @BeforeEach
    void setUp() {
        weightConfig = ConfigurationFactory.createSymbolWeightConfig();
    }
    
    @Test
    void testIsValidGrid_GeneratedGrid() {
        SymbolGenerator symbolGen = new SymbolGenerator(weightConfig, 12345L);
        GridGenerator gridGen = new GridGenerator(symbolGen, 8);
        Grid grid = gridGen.generateInitialGrid();
        
        assertTrue(GridValidator.isValidGrid(grid));
    }
    
    @Test
    void testIsValidGrid_EmptyGrid() {
        Grid grid = new Grid(8);
        
        // Empty grid is not valid (contains EMPTY cells)
        assertFalse(GridValidator.isValidGrid(grid));
    }
    
    @Test
    void testIsValidGrid_PartiallyFilledGrid() {
        Grid grid = new Grid(8);
        
        // Fill some cells
        for (int i = 0; i < 4; i++) {
            grid.setSymbol(new Position(0, i), Symbol.H1);
        }
        
        // Still has EMPTY cells
        assertFalse(GridValidator.isValidGrid(grid));
    }
    
    @Test
    void testIsValidGrid_FullyFilledGrid() {
        Grid grid = new Grid(8);
        
        // Fill all cells
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                grid.setSymbol(new Position(row, col), Symbol.H1);
            }
        }
        
        assertTrue(GridValidator.isValidGrid(grid));
    }
    
    @Test
    void testIsValidGrid_NullGrid() {
        assertFalse(GridValidator.isValidGrid(null));
    }
    
    @Test
    void testGetSymbolDistribution_GeneratedGrid() {
        SymbolGenerator symbolGen = new SymbolGenerator(weightConfig, 12345L);
        GridGenerator gridGen = new GridGenerator(symbolGen, 8);
        Grid grid = gridGen.generateInitialGrid();
        
        Map<Symbol, Integer> distribution = GridValidator.getSymbolDistribution(grid);
        
        // Should have some symbols
        assertFalse(distribution.isEmpty());
        
        // Total count should be 64 (8x8)
        int totalCount = distribution.values().stream().mapToInt(Integer::intValue).sum();
        assertEquals(64, totalCount);
    }
    
    @Test
    void testGetSymbolDistribution_EmptyGrid() {
        Grid grid = new Grid(8);
        
        Map<Symbol, Integer> distribution = GridValidator.getSymbolDistribution(grid);
        
        // Should have 64 EMPTY symbols
        assertEquals(64, distribution.get(Symbol.EMPTY));
    }
    
    @Test
    void testGetSymbolDistribution_SingleSymbol() {
        Grid grid = new Grid(8);
        
        // Fill entire grid with H1
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                grid.setSymbol(new Position(row, col), Symbol.H1);
            }
        }
        
        Map<Symbol, Integer> distribution = GridValidator.getSymbolDistribution(grid);
        
        assertEquals(64, distribution.get(Symbol.H1));
        assertEquals(1, distribution.size());
    }
    
    @Test
    void testGetSymbolDistribution_MixedSymbols() {
        Grid grid = new Grid(8);
        
        // Fill with alternating symbols
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Symbol symbol = (row + col) % 2 == 0 ? Symbol.H1 : Symbol.L5;
                grid.setSymbol(new Position(row, col), symbol);
            }
        }
        
        Map<Symbol, Integer> distribution = GridValidator.getSymbolDistribution(grid);
        
        assertEquals(32, distribution.get(Symbol.H1));
        assertEquals(32, distribution.get(Symbol.L5));
    }
    
    @Test
    void testGetSymbolDistribution_AllSymbolTypes() {
        SymbolGenerator symbolGen = new SymbolGenerator(weightConfig, 12345L);
        GridGenerator gridGen = new GridGenerator(symbolGen, 8);
        Grid grid = gridGen.generateInitialGrid();
        
        Map<Symbol, Integer> distribution = GridValidator.getSymbolDistribution(grid);
        
        // Should not have BLOCKER or EMPTY
        assertFalse(distribution.containsKey(Symbol.BLOCKER) && distribution.get(Symbol.BLOCKER) > 0);
        assertFalse(distribution.containsKey(Symbol.EMPTY) && distribution.get(Symbol.EMPTY) > 0);
    }
    
    @Test
    void testCannotInstantiate() {
        // Verify that attempting to instantiate throws exception
        try {
            var constructor = GridValidator.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
            fail("Expected an exception to be thrown");
        } catch (Exception e) {
            // Reflection wraps the exception in InvocationTargetException
            assertTrue(e.getCause() instanceof UnsupportedOperationException);
        }
    }
}

