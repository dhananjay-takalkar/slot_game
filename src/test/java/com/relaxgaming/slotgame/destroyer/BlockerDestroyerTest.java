package com.relaxgaming.slotgame.destroyer;

import com.relaxgaming.slotgame.config.GameConstants;
import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for BlockerDestroyer utility.
 */
class BlockerDestroyerTest {
    private Grid grid;
    
    @BeforeEach
    void setUp() {
        grid = new Grid(GameConstants.GRID_SIZE);
        fillGrid(Symbol.EMPTY);
    }
    
    private void fillGrid(Symbol symbol) {
        for (int row = 0; row < GameConstants.GRID_SIZE; row++) {
            for (int col = 0; col < GameConstants.GRID_SIZE; col++) {
                grid.setSymbol(new Position(row, col), symbol);
            }
        }
    }
    
    @Test
    void testCannotInstantiate() {
        assertThrows(InvocationTargetException.class, () -> {
            Constructor<BlockerDestroyer> constructor = BlockerDestroyer.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
        
        InvocationTargetException e = assertThrows(InvocationTargetException.class, () -> {
            Constructor<BlockerDestroyer> constructor = BlockerDestroyer.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
        assertTrue(e.getCause() instanceof UnsupportedOperationException);
    }
    
    @Test
    void testNoBlockersInGrid() {
        // Grid with no blockers
        Set<Position> winningPositions = new HashSet<>();
        winningPositions.add(new Position(0, 0));
        
        Set<Position> blockers = BlockerDestroyer.findBlockersToDestroy(grid, winningPositions);
        
        assertEquals(0, blockers.size());
    }
    
    @Test
    void testBlockerAdjacentHorizontally() {
        // H1 H1 H1 H1 H1
        // BL . . . .
        
        for (int col = 0; col < 5; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        grid.setSymbol(new Position(1, 0), Symbol.BLOCKER);
        
        Set<Position> winningPositions = new HashSet<>();
        for (int col = 0; col < 5; col++) {
            winningPositions.add(new Position(0, col));
        }
        
        Set<Position> blockers = BlockerDestroyer.findBlockersToDestroy(grid, winningPositions);
        
        assertEquals(1, blockers.size());
        assertTrue(blockers.contains(new Position(1, 0)));
    }
    
    @Test
    void testBlockerAdjacentVertically() {
        // H1
        // H1
        // H1
        // BL
        
        for (int row = 0; row < 3; row++) {
            grid.setSymbol(new Position(row, 0), Symbol.H1);
        }
        grid.setSymbol(new Position(3, 0), Symbol.BLOCKER);
        
        Set<Position> winningPositions = new HashSet<>();
        for (int row = 0; row < 3; row++) {
            winningPositions.add(new Position(row, 0));
        }
        
        Set<Position> blockers = BlockerDestroyer.findBlockersToDestroy(grid, winningPositions);
        
        assertEquals(1, blockers.size());
        assertTrue(blockers.contains(new Position(3, 0)));
    }
    
    @Test
    void testBlockerDiagonalNotDestroyed() {
        // H1 H1 H1
        // .  .  .
        // .  .  BL
        
        for (int col = 0; col < 3; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        grid.setSymbol(new Position(2, 2), Symbol.BLOCKER);
        
        Set<Position> winningPositions = new HashSet<>();
        for (int col = 0; col < 3; col++) {
            winningPositions.add(new Position(0, col));
        }
        
        Set<Position> blockers = BlockerDestroyer.findBlockersToDestroy(grid, winningPositions);
        
        assertEquals(0, blockers.size(), "Diagonal blocker should not be destroyed");
    }
    
    @Test
    void testMultipleBlockersAdjacent() {
        // BL H1 BL
        //    H1
        //    H1
        //    BL
        
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        grid.setSymbol(new Position(1, 1), Symbol.H1);
        grid.setSymbol(new Position(2, 1), Symbol.H1);
        
        grid.setSymbol(new Position(0, 0), Symbol.BLOCKER);
        grid.setSymbol(new Position(0, 2), Symbol.BLOCKER);
        grid.setSymbol(new Position(3, 1), Symbol.BLOCKER);
        
        Set<Position> winningPositions = new HashSet<>();
        winningPositions.add(new Position(0, 1));
        winningPositions.add(new Position(1, 1));
        winningPositions.add(new Position(2, 1));
        
        Set<Position> blockers = BlockerDestroyer.findBlockersToDestroy(grid, winningPositions);
        
        assertEquals(3, blockers.size());
        assertTrue(blockers.contains(new Position(0, 0)));
        assertTrue(blockers.contains(new Position(0, 2)));
        assertTrue(blockers.contains(new Position(3, 1)));
    }
    
    @Test
    void testBlockerNotAdjacentToWin() {
        // H1 H1 H1 H1 H1 . . .
        // . . . . . . . BL
        
        for (int col = 0; col < 5; col++) {
            grid.setSymbol(new Position(0, col), Symbol.H1);
        }
        grid.setSymbol(new Position(1, 7), Symbol.BLOCKER);
        
        Set<Position> winningPositions = new HashSet<>();
        for (int col = 0; col < 5; col++) {
            winningPositions.add(new Position(0, col));
        }
        
        Set<Position> blockers = BlockerDestroyer.findBlockersToDestroy(grid, winningPositions);
        
        assertEquals(0, blockers.size(), "Blocker far from win should not be destroyed");
    }
    
    @Test
    void testSharedBlockerBetweenClusters() {
        // H1 H1 BL H2 H2
        // H1       H2
        
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        grid.setSymbol(new Position(1, 0), Symbol.H1);
        
        grid.setSymbol(new Position(0, 2), Symbol.BLOCKER);
        
        grid.setSymbol(new Position(0, 3), Symbol.H2);
        grid.setSymbol(new Position(0, 4), Symbol.H2);
        grid.setSymbol(new Position(1, 4), Symbol.H2);
        
        Set<Position> winningPositions = new HashSet<>();
        winningPositions.add(new Position(0, 0));
        winningPositions.add(new Position(0, 1));
        winningPositions.add(new Position(1, 0));
        winningPositions.add(new Position(0, 3));
        winningPositions.add(new Position(0, 4));
        winningPositions.add(new Position(1, 4));
        
        Set<Position> blockers = BlockerDestroyer.findBlockersToDestroy(grid, winningPositions);
        
        // Blocker should be found once, even though it's adjacent to both clusters
        assertEquals(1, blockers.size());
        assertTrue(blockers.contains(new Position(0, 2)));
    }
    
    @Test
    void testEdgePositionBlocker() {
        // H1 at [0,0], BL at [0,1] (edge of row)
        grid.setSymbol(new Position(0, 0), Symbol.H1);
        grid.setSymbol(new Position(0, 1), Symbol.BLOCKER);
        
        Set<Position> winningPositions = new HashSet<>();
        winningPositions.add(new Position(0, 0));
        
        Set<Position> blockers = BlockerDestroyer.findBlockersToDestroy(grid, winningPositions);
        
        assertEquals(1, blockers.size());
        assertTrue(blockers.contains(new Position(0, 1)));
    }
    
    @Test
    void testCornerPositionBlocker() {
        // BL at [0,0] (corner), H1 at [0,1]
        grid.setSymbol(new Position(0, 0), Symbol.BLOCKER);
        grid.setSymbol(new Position(0, 1), Symbol.H1);
        
        Set<Position> winningPositions = new HashSet<>();
        winningPositions.add(new Position(0, 1));
        
        Set<Position> blockers = BlockerDestroyer.findBlockersToDestroy(grid, winningPositions);
        
        assertEquals(1, blockers.size());
        assertTrue(blockers.contains(new Position(0, 0)));
    }
    
    @Test
    void testEmptyWinningPositions() {
        grid.setSymbol(new Position(0, 0), Symbol.BLOCKER);
        
        Set<Position> winningPositions = new HashSet<>();
        Set<Position> blockers = BlockerDestroyer.findBlockersToDestroy(grid, winningPositions);
        
        assertEquals(0, blockers.size());
    }
    
    @Test
    void testIsAdjacentToWinningPositionTrue() {
        Position blockerPos = new Position(1, 0);
        Set<Position> winningPositions = new HashSet<>();
        winningPositions.add(new Position(0, 0)); // Adjacent vertically
        
        boolean isAdjacent = BlockerDestroyer.isAdjacentToWinningPosition(
            blockerPos, 
            winningPositions, 
            GameConstants.GRID_SIZE
        );
        
        assertTrue(isAdjacent);
    }
    
    @Test
    void testIsAdjacentToWinningPositionFalse() {
        Position blockerPos = new Position(5, 5);
        Set<Position> winningPositions = new HashSet<>();
        winningPositions.add(new Position(0, 0)); // Not adjacent
        
        boolean isAdjacent = BlockerDestroyer.isAdjacentToWinningPosition(
            blockerPos, 
            winningPositions, 
            GameConstants.GRID_SIZE
        );
        
        assertFalse(isAdjacent);
    }
    
    @Test
    void testIsAdjacentToWinningPositionDiagonal() {
        Position blockerPos = new Position(1, 1);
        Set<Position> winningPositions = new HashSet<>();
        winningPositions.add(new Position(0, 0)); // Diagonal, should not count
        
        boolean isAdjacent = BlockerDestroyer.isAdjacentToWinningPosition(
            blockerPos, 
            winningPositions, 
            GameConstants.GRID_SIZE
        );
        
        assertFalse(isAdjacent, "Diagonal should not be considered adjacent");
    }
}

