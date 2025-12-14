package com.relaxgaming.slotgame.dto;

import com.relaxgaming.slotgame.avalanche.AvalancheResult;
import com.relaxgaming.slotgame.avalanche.SymbolMove;
import com.relaxgaming.slotgame.avalanche.SymbolPlacement;
import com.relaxgaming.slotgame.config.ClusterSizeRange;
import com.relaxgaming.slotgame.destroyer.DestructionResult;
import com.relaxgaming.slotgame.engine.GameRoundResult;
import com.relaxgaming.slotgame.engine.SpinResult;
import com.relaxgaming.slotgame.gamble.GambleOutcome;
import com.relaxgaming.slotgame.generator.RoundSeeds;
import com.relaxgaming.slotgame.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

// Converts domain models to DTOs for JSON responses
public final class ResponseBuilder {
    
    private ResponseBuilder() {
        throw new UnsupportedOperationException("Utility class");
    }
    
    // Build complete game response
    public static GameResponse buildResponse(GameRoundResult roundResult, 
                                             GambleOutcome gambleOutcome) {
        GameResponse response = new GameResponse();
        
        // Generate round ID
        response.setRoundId(UUID.randomUUID().toString());
        
        // Convert seed info
        response.setSeedInfo(convertSeedInfo(roundResult.getRoundSeeds()));
        
        // Basic amounts
        response.setBetAmount(roundResult.getBetAmount());
        response.setTotalWin(roundResult.getTotalWinAmount());
        
        // Convert initial grid
        response.setInitialGrid(convertGrid(roundResult.getInitialGrid()));
        
        // Convert all spins
        List<SpinStateDTO> spins = new ArrayList<>();
        List<SpinResult> spinResults = roundResult.getSpins();
        Grid previousGrid = roundResult.getInitialGrid();
        
        for (int i = 0; i < spinResults.size(); i++) {
            SpinResult spinResult = spinResults.get(i);
            spins.add(convertSpin(spinResult, i, previousGrid, spinResult.getGrid()));
            previousGrid = spinResult.getGrid();
        }
        response.setSpins(spins);
        
        // Convert gamble outcome if present
        if (gambleOutcome != null) {
            response.setGamble(convertGambleOutcome(gambleOutcome));
            response.setFinalAmount(gambleOutcome.getFinalAmount());
        } else {
            response.setFinalAmount(roundResult.getTotalWinAmount());
        }
        
        // Timestamp
        response.setTimestamp(System.currentTimeMillis());
        
        return response;
    }
    
    /**
     * Converts RoundSeeds to SeedInfoDTO.
     */
    public static SeedInfoDTO convertSeedInfo(RoundSeeds roundSeeds) {
        return new SeedInfoDTO(
            roundSeeds.getClientSeed(),
            roundSeeds.getServerSeed(),
            roundSeeds.getServerSeedHash(),
            roundSeeds.getCombinedSeed()
        );
    }
    
    /**
     * Converts Grid to GridStateDTO.
     */
    public static GridStateDTO convertGrid(Grid grid) {
        int size = grid.getSize();
        String[][] symbols = new String[size][size];
        
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                symbols[row][col] = grid.getCell(new Position(row, col)).getSymbol().name();
            }
        }
        
        return new GridStateDTO(size, symbols);
    }
    
    /**
     * Converts SpinResult to SpinStateDTO.
     * 
     * @param spin the spin result
     * @param spinNumber the spin number (0 = initial, 1+ = avalanches)
     * @param gridBefore the grid before this spin
     * @param gridAfter the grid after this spin (with avalanche applied)
     * @return the spin state DTO
     */
    public static SpinStateDTO convertSpin(SpinResult spin, int spinNumber, 
                                          Grid gridBefore, Grid gridAfter) {
        SpinStateDTO dto = new SpinStateDTO();
        
        dto.setSpinNumber(spinNumber);
        dto.setGridBefore(convertGrid(gridBefore));
        dto.setClusters(convertClusters(spin.getClusters()));
        dto.setPayouts(convertPayouts(spin.getPayouts()));
        dto.setSpinWin(spin.getTotalPayout());
        dto.setHasWin(spin.hasWin());
        
        // Only set destruction and avalanche if there was a win
        if (spin.hasWin()) {
            dto.setDestruction(convertDestruction(spin.getDestruction()));
            dto.setAvalanche(convertAvalanche(spin.getAvalanche()));
        }
        
        dto.setGridAfter(convertGrid(gridAfter));
        
        return dto;
    }
    
    /**
     * Converts list of Clusters to ClusterDTOs.
     */
    public static List<ClusterDTO> convertClusters(List<Cluster> clusters) {
        return clusters.stream()
            .map(ResponseBuilder::convertCluster)
            .collect(Collectors.toList());
    }
    
    /**
     * Converts Cluster to ClusterDTO.
     */
    public static ClusterDTO convertCluster(Cluster cluster) {
        List<PositionDTO> positions = cluster.getPositions().stream()
            .map(ResponseBuilder::convertPosition)
            .collect(Collectors.toList());
        
        return new ClusterDTO(
            cluster.getSymbol().name(),
            cluster.getSize(),
            positions
        );
    }
    
    /**
     * Converts Position to PositionDTO.
     */
    public static PositionDTO convertPosition(Position position) {
        return new PositionDTO(position.getRow(), position.getColumn());
    }
    
    /**
     * Converts list of Payouts to PayoutDTOs.
     */
    public static List<PayoutDTO> convertPayouts(List<Payout> payouts) {
        return payouts.stream()
            .map(ResponseBuilder::convertPayout)
            .collect(Collectors.toList());
    }
    
    /**
     * Converts Payout to PayoutDTO.
     */
    public static PayoutDTO convertPayout(Payout payout) {
        ClusterSizeRange range = ClusterSizeRange.fromSize(payout.getClusterSize());
        String sizeRange = range.getMin() + "-" + range.getMax();
        
        return new PayoutDTO(
            payout.getSymbol().name(),
            payout.getClusterSize(),
            sizeRange,
            payout.getMultiplier(),
            payout.getAmount()
        );
    }
    
    /**
     * Converts DestructionResult to DestructionDTO.
     */
    public static DestructionDTO convertDestruction(DestructionResult destruction) {
        if (destruction == null) {
            return null;
        }
        
        List<PositionDTO> clusterPos = destruction.getClusterPositions().stream()
            .map(ResponseBuilder::convertPosition)
            .collect(Collectors.toList());
        
        List<PositionDTO> blockerPos = destruction.getBlockerPositions().stream()
            .map(ResponseBuilder::convertPosition)
            .collect(Collectors.toList());
        
        List<PositionDTO> allDestroyed = destruction.getAllDestroyedPositions().stream()
            .map(ResponseBuilder::convertPosition)
            .collect(Collectors.toList());
        
        return new DestructionDTO(clusterPos, blockerPos, allDestroyed);
    }
    
    /**
     * Converts AvalancheResult to AvalancheDTO.
     */
    public static AvalancheDTO convertAvalanche(AvalancheResult avalanche) {
        if (avalanche == null) {
            return null;
        }
        
        List<SymbolMoveDTO> moves = avalanche.getMoves().stream()
            .map(ResponseBuilder::convertSymbolMove)
            .collect(Collectors.toList());
        
        List<SymbolPlacementDTO> placements = avalanche.getPlacements().stream()
            .map(ResponseBuilder::convertSymbolPlacement)
            .collect(Collectors.toList());
        
        return new AvalancheDTO(moves, placements);
    }
    
    /**
     * Converts SymbolMove to SymbolMoveDTO.
     */
    public static SymbolMoveDTO convertSymbolMove(SymbolMove move) {
        return new SymbolMoveDTO(
            convertPosition(move.getFrom()),
            convertPosition(move.getTo()),
            move.getSymbol().name()
        );
    }
    
    /**
     * Converts SymbolPlacement to SymbolPlacementDTO.
     */
    public static SymbolPlacementDTO convertSymbolPlacement(SymbolPlacement placement) {
        return new SymbolPlacementDTO(
            convertPosition(placement.getPosition()),
            placement.getSymbol().name()
        );
    }
    
    /**
     * Converts GambleOutcome to GambleOutcomeDTO.
     */
    public static GambleOutcomeDTO convertGambleOutcome(GambleOutcome outcome) {
        return new GambleOutcomeDTO(
            outcome.getChoice().name(),
            outcome.getOriginalAmount(),
            outcome.getFinalAmount(),
            outcome.getWon()
        );
    }
}

