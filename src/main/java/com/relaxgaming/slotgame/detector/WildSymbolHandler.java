package com.relaxgaming.slotgame.detector;

import com.relaxgaming.slotgame.model.Symbol;

/**
 * Utility class for handling wild symbol logic in cluster detection.
 */
public class WildSymbolHandler {
    
    /**
     * Private constructor to prevent instantiation.
     */
    private WildSymbolHandler() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    /**
     * Checks if a cell symbol matches the target symbol for cluster formation.
     * A symbol matches if it's the same as the target or if it's a wild symbol.
     * 
     * @param cellSymbol the symbol in the cell being checked
     * @param targetSymbol the target symbol of the cluster
     * @return true if cellSymbol matches targetSymbol or is WR, false otherwise
     */
    public static boolean matches(Symbol cellSymbol, Symbol targetSymbol) {
        return cellSymbol == targetSymbol || cellSymbol == Symbol.WR;
    }
    
    /**
     * Checks if a symbol can be the base (starting point) of a cluster.
     * Only paying symbols can form clusters, not WR or BLOCKER.
     * 
     * @param symbol the symbol to check
     * @return true if symbol is a paying symbol, false otherwise
     */
    public static boolean canFormCluster(Symbol symbol) {
        return symbol.isPayingSymbol();
    }
}

