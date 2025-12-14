package com.relaxgaming.slotgame.avalanche;

import com.relaxgaming.slotgame.model.Position;
import com.relaxgaming.slotgame.model.Symbol;

/**
 * Immutable DTO representing a new symbol placed during refill.
 * Used for frontend to show new symbols appearing.
 */
public class SymbolPlacement {
    private final Position position;
    private final Symbol symbol;
    
    /**
     * Creates a new symbol placement.
     * 
     * @param position the position where the symbol is placed
     * @param symbol the symbol being placed
     */
    public SymbolPlacement(Position position, Symbol symbol) {
        this.position = position;
        this.symbol = symbol;
    }
    
    /**
     * Gets the position where the symbol is placed.
     * 
     * @return the position
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Gets the symbol being placed.
     * 
     * @return the symbol
     */
    public Symbol getSymbol() {
        return symbol;
    }
    
    @Override
    public String toString() {
        return "SymbolPlacement{" +
                "position=" + position +
                ", symbol=" + symbol +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SymbolPlacement that = (SymbolPlacement) o;
        return position.equals(that.position) && symbol == that.symbol;
    }
    
    @Override
    public int hashCode() {
        int result = position.hashCode();
        result = 31 * result + symbol.hashCode();
        return result;
    }
}

