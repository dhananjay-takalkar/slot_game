package com.relaxgaming.slotgame.config;

/**
 * Represents the different cluster size ranges used for payout calculation.
 */
public enum ClusterSizeRange {
    /** 5 to 8 symbols */
    RANGE_5_8(5, 8),
    
    /** 9 to 12 symbols */
    RANGE_9_12(9, 12),
    
    /** 13 to 16 symbols */
    RANGE_13_16(13, 16),
    
    /** 17 to 20 symbols */
    RANGE_17_20(17, 20),
    
    /** 21 or more symbols */
    RANGE_21_PLUS(21, Integer.MAX_VALUE);
    
    private final int min;
    private final int max;
    
    /**
     * Creates a cluster size range.
     * 
     * @param min the minimum cluster size (inclusive)
     * @param max the maximum cluster size (inclusive)
     */
    ClusterSizeRange(int min, int max) {
        this.min = min;
        this.max = max;
    }
    
    /**
     * Gets the minimum cluster size for this range.
     * 
     * @return the minimum size
     */
    public int getMin() {
        return min;
    }
    
    /**
     * Gets the maximum cluster size for this range.
     * 
     * @return the maximum size
     */
    public int getMax() {
        return max;
    }
    
    /**
     * Checks if the given cluster size falls within this range.
     * 
     * @param size the cluster size to check
     * @return true if size is within range, false otherwise
     */
    public boolean contains(int size) {
        return size >= min && size <= max;
    }
    
    /**
     * Finds the cluster size range for the given cluster size.
     * 
     * @param size the cluster size
     * @return the matching ClusterSizeRange
     * @throws IllegalArgumentException if size is less than minimum cluster size (5)
     */
    public static ClusterSizeRange fromSize(int size) {
        if (size < GameConstants.MIN_CLUSTER_SIZE) {
            throw new IllegalArgumentException(
                "Cluster size must be at least " + GameConstants.MIN_CLUSTER_SIZE + ", got: " + size
            );
        }
        
        for (ClusterSizeRange range : values()) {
            if (range.contains(size)) {
                return range;
            }
        }
        
        // Should never reach here if ranges are properly defined
        throw new IllegalStateException("No range found for size: " + size);
    }
    
    @Override
    public String toString() {
        if (max == Integer.MAX_VALUE) {
            return min + "+";
        }
        return min + "-" + max;
    }
}

