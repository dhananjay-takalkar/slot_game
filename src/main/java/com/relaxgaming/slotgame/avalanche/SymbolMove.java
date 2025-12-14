package com.relaxgaming.slotgame.avalanche;

import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;

/**
 * Immutable DTO representing a symbol moving from one position to another during gravity.
 * Used for frontend animation.
 */
public class SymbolMove {
    private final Position from;
    private final Position to;
    private final Symbol symbol;
    
    /**
     * Creates a new symbol move.
     * 
     * @param from the starting position
     * @param to the ending position
     * @param symbol the symbol being moved
     */
    public SymbolMove(Position from, Position to, Symbol symbol) {
        this.from = from;
        this.to = to;
        this.symbol = symbol;
    }
    
    /**
     * Gets the starting position.
     * 
     * @return the from position
     */
    public Position getFrom() {
        return from;
    }
    
    /**
     * Gets the ending position.
     * 
     * @return the to position
     */
    public Position getTo() {
        return to;
    }
    
    /**
     * Gets the symbol being moved.
     * 
     * @return the symbol
     */
    public Symbol getSymbol() {
        return symbol;
    }
    
    /**
     * Calculates the distance of the move (in rows).
     * 
     * @return the number of rows moved
     */
    public int getDistance() {
        return to.getRow() - from.getRow();
    }
    
    @Override
    public String toString() {
        return "SymbolMove{" +
                "symbol=" + symbol +
                ", from=" + from +
                ", to=" + to +
                ", distance=" + getDistance() +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SymbolMove that = (SymbolMove) o;
        return from.equals(that.from) && to.equals(that.to) && symbol == that.symbol;
    }
    
    @Override
    public int hashCode() {
        int result = from.hashCode();
        result = 31 * result + to.hashCode();
        result = 31 * result + symbol.hashCode();
        return result;
    }
}

