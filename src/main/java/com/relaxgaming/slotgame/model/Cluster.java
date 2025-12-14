package com.relaxgaming.slotgame.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

// Immutable cluster of matching symbols (5+ connected)
public final class Cluster {
    private final Symbol symbol;
    private final Set<Position> positions;

    public Cluster(Symbol symbol, Set<Position> positions) {
        if (!symbol.isPayingSymbol()) {
            throw new IllegalArgumentException(
                    "Cluster symbol must be a paying symbol (H1-H4 or L5-L8), got: " + symbol);
        }
        this.symbol = symbol;
        this.positions = new HashSet<>(positions); // defensive copy
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public int getSize() {
        return positions.size();
    }

    public boolean contains(Position pos) {
        return positions.contains(pos);
    }

    public Set<Position> getPositions() {
        return Collections.unmodifiableSet(positions);
    }

    @Override
    public String toString() {
        return "Cluster{symbol=" + symbol + ", size=" + getSize() + ", positions=" + positions + "}";
    }
}
