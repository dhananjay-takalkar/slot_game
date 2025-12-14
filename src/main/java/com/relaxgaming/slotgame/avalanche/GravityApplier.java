package com.relaxgaming.slotgame.avalanche;

import com.relaxgaming.slotgame.model.Grid;
import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;
import java.util.ArrayList;
import java.util.List;

// Applies gravity - symbols fall down column by column
public class GravityApplier {
    
    private GravityApplier() {
        throw new UnsupportedOperationException("Utility class");
    }
    
    // Apply gravity to entire grid, return moves for animation
    public static List<SymbolMove> applyGravity(Grid grid) {
        List<SymbolMove> allMoves = new ArrayList<>();
        
        // Process each column independently
        for (int col = 0; col < grid.getSize(); col++) {
            List<SymbolMove> columnMoves = processColumn(grid, col);
            allMoves.addAll(columnMoves);
        }
        
        return allMoves;
    }
    
    // Process one column - move symbols down, fill top with EMPTY
    private static List<SymbolMove> processColumn(Grid grid, int col) {
        List<SymbolMove> moves = new ArrayList<>();
        int gridSize = grid.getSize();
        
        // Step 1: Extract non-EMPTY symbols with their current positions
        List<SymbolWithPosition> nonEmptySymbols = new ArrayList<>();
        for (int row = 0; row < gridSize; row++) {
            Position pos = new Position(row, col);
            Symbol symbol = grid.getSymbol(pos);
            if (symbol != Symbol.EMPTY) {
                nonEmptySymbols.add(new SymbolWithPosition(symbol, pos));
            }
        }
        
        // Step 2: Calculate target positions (fill from bottom)
        int targetRow = gridSize - 1; // Start from bottom
        
        // Step 3: Move symbols to target positions (from bottom to top of non-empty list)
        for (int i = nonEmptySymbols.size() - 1; i >= 0; i--) {
            SymbolWithPosition symbolWithPos = nonEmptySymbols.get(i);
            Position fromPos = symbolWithPos.position;
            Position toPos = new Position(targetRow, col);
            Symbol symbol = symbolWithPos.symbol;
            
            // Move symbol to target position
            grid.setSymbol(toPos, symbol);
            
            // Record move (even if position doesn't change, for consistency)
            if (!fromPos.equals(toPos)) {
                moves.add(new SymbolMove(fromPos, toPos, symbol));
            }
            
            targetRow--; // Move up for next symbol
        }
        
        // Step 4: Fill remaining top positions with EMPTY
        for (int row = targetRow; row >= 0; row--) {
            grid.setSymbol(new Position(row, col), Symbol.EMPTY);
        }
        
        return moves;
    }
    
    /**
     * Helper class to store a symbol with its position.
     */
    private static class SymbolWithPosition {
        final Symbol symbol;
        final Position position;
        
        SymbolWithPosition(Symbol symbol, Position position) {
            this.symbol = symbol;
            this.position = position;
        }
    }
}

