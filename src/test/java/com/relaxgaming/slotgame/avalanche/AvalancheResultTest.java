package com.relaxgaming.slotgame.avalanche;

import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for AvalancheResult DTO.
 */
class AvalancheResultTest {
    
    @Test
    void testConstructorAndGetters() {
        List<SymbolMove> moves = Arrays.asList(
            new SymbolMove(new Position(0, 0), new Position(3, 0), Symbol.H1)
        );
        
        List<SymbolPlacement> placements = Arrays.asList(
            new SymbolPlacement(new Position(0, 0), Symbol.L5)
        );
        
        Grid grid = new Grid(GameConstants.GRID_SIZE);
        
        AvalancheResult result = new AvalancheResult(moves, placements, grid);
        
        assertEquals(1, result.getMoveCount());
        assertEquals(1, result.getPlacementCount());
        assertNotNull(result.getGridAfterAvalanche());
        assertEquals(moves.size(), result.getMoves().size());
        assertEquals(placements.size(), result.getPlacements().size());
    }
    
    @Test
    void testMovesImmutable() {
        List<SymbolMove> moves = new ArrayList<>();
        moves.add(new SymbolMove(new Position(0, 0), new Position(3, 0), Symbol.H1));
        
        AvalancheResult result = new AvalancheResult(moves, new ArrayList<>(), new Grid(8));
        
        assertThrows(UnsupportedOperationException.class, () -> {
            result.getMoves().add(new SymbolMove(new Position(1, 0), new Position(4, 0), Symbol.H2));
        });
    }
    
    @Test
    void testPlacementsImmutable() {
        List<SymbolPlacement> placements = new ArrayList<>();
        placements.add(new SymbolPlacement(new Position(0, 0), Symbol.H1));
        
        AvalancheResult result = new AvalancheResult(new ArrayList<>(), placements, new Grid(8));
        
        assertThrows(UnsupportedOperationException.class, () -> {
            result.getPlacements().add(new SymbolPlacement(new Position(1, 0), Symbol.H2));
        });
    }
    
    @Test
    void testEmptyMovesAndPlacements() {
        AvalancheResult result = new AvalancheResult(
            new ArrayList<>(), 
            new ArrayList<>(), 
            new Grid(8)
        );
        
        assertEquals(0, result.getMoveCount());
        assertEquals(0, result.getPlacementCount());
    }
    
    @Test
    void testMultipleMovesAndPlacements() {
        List<SymbolMove> moves = Arrays.asList(
            new SymbolMove(new Position(0, 0), new Position(5, 0), Symbol.H1),
            new SymbolMove(new Position(0, 1), new Position(4, 1), Symbol.H2),
            new SymbolMove(new Position(1, 1), new Position(5, 1), Symbol.H3)
        );
        
        List<SymbolPlacement> placements = Arrays.asList(
            new SymbolPlacement(new Position(0, 0), Symbol.L5),
            new SymbolPlacement(new Position(0, 1), Symbol.L6)
        );
        
        AvalancheResult result = new AvalancheResult(moves, placements, new Grid(8));
        
        assertEquals(3, result.getMoveCount());
        assertEquals(2, result.getPlacementCount());
    }
    
    @Test
    void testToString() {
        AvalancheResult result = new AvalancheResult(
            new ArrayList<>(), 
            new ArrayList<>(), 
            new Grid(8)
        );
        
        String toString = result.toString();
        assertTrue(toString.contains("AvalancheResult"));
        assertTrue(toString.contains("0")); // move and placement counts
    }
}

