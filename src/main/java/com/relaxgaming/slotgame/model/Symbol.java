package com.relaxgaming.slotgame.model;

/**
 * Represents the different symbol types in the slot game.
 * 
 * Symbol types:
 * - H1-H4: High paying symbols
 * - L5-L8: Low paying symbols
 * - WR: Wild symbol (substitutes for any paying symbol)
 * - BLOCKER: Blocker symbol (no payout, destroyed adjacent to wins)
 * - EMPTY: Empty cell placeholder
 */
public enum Symbol {
    /** High paying symbol 1 */
    H1,
    /** High paying symbol 2 */
    H2,
    /** High paying symbol 3 */
    H3,
    /** High paying symbol 4 */
    H4,
    
    /** Low paying symbol 5 */
    L5,
    /** Low paying symbol 6 */
    L6,
    /** Low paying symbol 7 */
    L7,
    /** Low paying symbol 8 */
    L8,
    
    /** Wild symbol - substitutes for any paying symbol */
    WR,
    
    /** Blocker symbol - no payout, destroyed adjacent to wins */
    BLOCKER,
    
    /** Empty cell placeholder */
    EMPTY;
    
    /**
     * Checks if this symbol is a paying symbol (H1-H4 or L5-L8).
     * 
     * @return true if this is a paying symbol, false otherwise
     */
    public boolean isPayingSymbol() {
        return this == H1 || this == H2 || this == H3 || this == H4 ||
               this == L5 || this == L6 || this == L7 || this == L8;
    }
    
    /**
     * Checks if this symbol is the wild symbol.
     * 
     * @return true if this is WR, false otherwise
     */
    public boolean isWild() {
        return this == WR;
    }
    
    /**
     * Checks if this symbol is a blocker.
     * 
     * @return true if this is BLOCKER, false otherwise
     */
    public boolean isBlocker() {
        return this == BLOCKER;
    }
    
    /**
     * Checks if this symbol represents an empty cell.
     * 
     * @return true if this is EMPTY, false otherwise
     */
    public boolean isEmpty() {
        return this == EMPTY;
    }
    
    /**
     * Checks if this symbol is special (WR or BLOCKER).
     * Special symbols don't form their own clusters.
     * 
     * @return true if this is WR or BLOCKER, false otherwise
     */
    public boolean isSpecial() {
        return this == WR || this == BLOCKER;
    }
}

