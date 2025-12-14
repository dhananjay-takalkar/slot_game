package com.relaxgaming.slotgame;

import com.relaxgaming.slotgame.dto.ClusterDTO;
import com.relaxgaming.slotgame.dto.GameResponse;
import com.relaxgaming.slotgame.dto.GridStateDTO;
import com.relaxgaming.slotgame.dto.PayoutDTO;
import com.relaxgaming.slotgame.dto.SpinStateDTO;
import com.relaxgaming.slotgame.generator.SeedManager;
import com.relaxgaming.slotgame.simulation.SimulationConfig;
import com.relaxgaming.slotgame.simulation.SimulationEngine;
import com.relaxgaming.slotgame.simulation.SimulationResult;
import com.relaxgaming.slotgame.simulation.SimulationStatistics;

import java.util.Scanner;

/**
 * Command-line application for the slot game.
 * Provides options to play single rounds or run simulations.
 */
public class CommandLineApp {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   Slot Game Simulator (8x8 Cluster)    ║");
        System.out.println("║      With Provably Fair System         ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        Scanner scanner = new Scanner(System.in);
        GameFactory factory = new GameFactory(null); // Random seed
        GameService gameService = new GameService(factory.getSymbolWeightConfig());

        boolean running = true;
        while (running) {
            System.out.println("\n┌─────────────── MAIN MENU ───────────────┐");
            System.out.println("│ 1. Play Single Round (Provably Fair)      │");
            System.out.println("│ 2. Run Simulation                         │");
            System.out.println("│ 3. Verify Round (Provably Fair)           │");
            System.out.println("│ 4. Exit                                   │");
            System.out.println("└─────────────────────────────────────────-─┘");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    playSingleRound(gameService, scanner);
                    break;
                case 2:
                    runSimulation(factory, scanner);
                    break;
                case 3:
                    verifyRound(gameService, scanner);
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
        System.out.println("\n👋 Thank you for playing! Goodbye!\n");
    }

    private static void playSingleRound(GameService gameService, Scanner scanner) {
        System.out.println("\n═══ PLAY SINGLE ROUND ═══");

        System.out.print("Enter bet amount (default 10): ");
        double bet = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter client seed (or press enter for default): ");
        String clientSeed = scanner.nextLine();
        if (clientSeed.isEmpty()) {
            clientSeed = "player_" + System.currentTimeMillis();
        }

        // Generate server seed (provably fair)
        String serverSeed = SeedManager.generateServerSeed();
        String serverSeedHash = SeedManager.hashServerSeed(serverSeed);

        System.out.println("\n🔒 Server Seed Hash:");
        System.out.println("   " + serverSeedHash);

        // Play round
        GameResponse response = gameService.playRound(clientSeed, serverSeed, bet);

        // Display results
        System.out.println("\n╔════════════ ROUND RESULT ════════════╗");
        System.out.println("  Round ID: " + response.getRoundId());
        System.out.println("  Bet Amount: " + bet + " EUR");
        System.out.println("  Client Seed: " + clientSeed);
        System.out.println("  Server Seed: " + serverSeed);
        System.out.println("  Server Seed Hash: " + serverSeedHash);
        System.out.println("╚══════════════════════════════════════╝\n");

        // Display initial grid
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📊 INITIAL GRID (Before any spins)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        displayGrid(response.getInitialGrid());
        System.out.println("💰 Win: 0.00 EUR (No clusters detected yet)\n");

        // Display each spin/avalanche with grids
        int spinNumber = 0;
        double cumulativeWin = 0.0;
        boolean hasAnyWin = false;

        for (SpinStateDTO spin : response.getSpins()) {
            if (spin.isHasWin()) {
                hasAnyWin = true;
                spinNumber++;
                cumulativeWin += spin.getSpinWin();

                System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                System.out.println("🎰 AVALANCHE #" + spinNumber);
                System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

                // Show grid before this spin (which is gridAfter from previous spin, or initial
                // grid)
                System.out.println("\n📊 Grid BEFORE Avalanche #" + spinNumber + ":");
                displayGrid(spin.getGridBefore());

                // Show winning clusters
                System.out.println("\n✅ WINNING CLUSTERS DETECTED:");
                for (ClusterDTO cluster : spin.getClusters()) {
                    System.out.println("   • " + cluster.getSymbol() + " cluster: " + cluster.getSize() + " symbols");
                }

                // Show payouts
                if (!spin.getPayouts().isEmpty()) {
                    System.out.println("\n💰 PAYOUTS:");
                    for (PayoutDTO payout : spin.getPayouts()) {
                        System.out
                                .println("   • " + payout.getSymbol() + " (" + payout.getClusterSize() + " symbols): " +
                                        String.format("%.2f", payout.getAmount()) + " EUR");
                    }
                }

                System.out
                        .println("\n💵 Win from this Avalanche: " + String.format("%.2f", spin.getSpinWin()) + " EUR");
                System.out.println("💎 Cumulative Win: " + String.format("%.2f", cumulativeWin) + " EUR");

                // Show grid after avalanche (gravity + refill)
                System.out.println("\n📊 Grid AFTER Avalanche #" + spinNumber + " (after gravity & refill):");
                displayGrid(spin.getGridAfter());
                System.out.println();
            } else {
                // Final spin with no win - show final grid
                System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                if (hasAnyWin) {
                    System.out.println("🏁 FINAL GRID (No more wins after Avalanche #" + spinNumber + ")");
                } else {
                    System.out.println("🏁 FINAL GRID (No wins detected in initial grid)");
                }
                System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                displayGrid(spin.getGridAfter());
                System.out.println("💰 Win: 0.00 EUR (No clusters found)\n");
            }
        }

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("╔════════════ FINAL RESULT ════════════╗");
        System.out.println("  Total Win: " + String.format("%.2f", response.getTotalWin()) + " EUR");
        System.out.println("  Final Amount: " + String.format("%.2f", response.getFinalAmount()) + " EUR");
        System.out.println("  Total Avalanches: " + spinNumber);
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    private static void runSimulation(GameFactory factory, Scanner scanner) {
        System.out.println("\n═══ RUN SIMULATION ═══");

        System.out.print("Number of rounds (e.g., 1000, 10000): ");
        int rounds = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        SimulationEngine simEngine = factory.createSimulationEngine();

        SimulationConfig config = SimulationConfig.builder()
                .numberOfRounds(rounds)
                .betAmount(10.0)
                .collectDetailedStats(true)
                .progressReporter((completed, total) -> {
                    if (completed % 1000 == 0) {
                        System.out.println("Progress: " + completed + " / " + total);
                    }
                })
                .build();

        System.out.println("\n🎲 Running simulation...\n");
        long startTime = System.currentTimeMillis();
        SimulationResult result = simEngine.runSimulation(config);
        long duration = System.currentTimeMillis() - startTime;

        // Display results
        System.out.println("\n╔═══════════ SIMULATION RESULTS ═══════════╗");
        System.out.println("  Rounds Played: " + result.getTotalRounds());
        System.out.println("  Total Bets: " + String.format("%.2f", result.getTotalBets()) + " EUR");
        System.out.println("  Total Wins: " +
                String.format("%.2f", result.getTotalWinsBeforeGamble()) + " EUR");
        System.out.println("\n  📊 RTP: " +
                String.format("%.2f%%", result.getRtpBeforeGamble()));
        System.out.println("\n  ⏱️  Execution Time: " + duration + " ms");
        System.out.println("  ⚡ Rounds/Second: " +
                String.format("%.0f", result.getTotalRounds() / (duration / 1000.0)));
        System.out.println("╚═══════════════════════════════════════════╝");

        if (result.getStatistics() != null) {
            SimulationStatistics stats = result.getStatistics();
            System.out.println("\n╔═══════════ DETAILED STATISTICS ══════════╗");
            System.out.println("  Rounds with Win: " + stats.getRoundsWithWin() +
                    " (" + String.format("%.1f%%", stats.getWinFrequency()) + ")");
            System.out.println("  Rounds without Win: " + stats.getRoundsWithoutWin());
            System.out.println("  Average Win: " + String.format("%.2f", stats.getAverageWin()) + " EUR");
            System.out.println("  Max Win: " + String.format("%.2f", stats.getMaxWin()) + " EUR");
            System.out.println("  Average Avalanches: " + String.format("%.2f", stats.getAverageAvalanches()));
            System.out.println("  Max Avalanches: " + stats.getMaxAvalanches());
            System.out.println("╚═══════════════════════════════════════════╝");
        }
    }

    private static void verifyRound(GameService gameService, Scanner scanner) {
        System.out.println("\n═══ VERIFY ROUND (Provably Fair) ═══");

        System.out.print("Enter client seed: ");
        String clientSeed = scanner.nextLine();

        System.out.print("Enter server seed: ");
        String serverSeed = scanner.nextLine();

        System.out.print("Enter bet amount: ");
        double bet = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        // Verify hash
        String computedHash = SeedManager.hashServerSeed(serverSeed);
        System.out.println("\n🔍 Computed Server Seed Hash:");
        System.out.println("   " + computedHash);
        System.out.println("\n(Compare this with the hash you saved before the round)");

        // Replay round
        System.out.println("\n🔄 Replaying round with same seeds...");
        GameResponse replayResponse = gameService.playRound(clientSeed, serverSeed, bet);

        System.out.println("\n╔════════════ VERIFICATION RESULT ════════════╗");
        System.out.println("  ✅ Round replayed successfully!");
        System.out.println("  Round ID: " + replayResponse.getRoundId());
        System.out.println("  Total Win: " + String.format("%.2f", replayResponse.getTotalWin()) + " EUR");
        System.out.println("\n  (Compare this with your original round result)");
        System.out.println("╚═════════════════════════════════════════════╝");
    }

    private static void displayGrid(GridStateDTO grid) {
        String[][] symbols = grid.getSymbols();
        int size = grid.getSize();

        // Column headers
        System.out.print("     ");
        for (int col = 0; col < size; col++) {
            System.out.print(String.format("%5d ", col));
        }
        System.out.println();

        // Top border
        System.out.print("     ┌");
        for (int col = 0; col < size; col++) {
            System.out.print("──────");
            if (col < size - 1)
                System.out.print("┬");
        }
        System.out.println("┐");

        // Grid rows
        for (int row = 0; row < size; row++) {
            System.out.print(String.format("  %2d │ ", row));
            for (int col = 0; col < size; col++) {
                String symbol = symbols[row][col];
                System.out.print(String.format("%-5s", symbol));
                if (col < size - 1)
                    System.out.print("│ ");
            }
            System.out.println("│");

            // Row separator (except last row)
            if (row < size - 1) {
                System.out.print("     ├");
                for (int col = 0; col < size; col++) {
                    System.out.print("──────");
                    if (col < size - 1)
                        System.out.print("┼");
                }
                System.out.println("┤");
            }
        }

        // Bottom border
        System.out.print("     └");
        for (int col = 0; col < size; col++) {
            System.out.print("──────");
            if (col < size - 1)
                System.out.print("┴");
        }
        System.out.println("┘");
    }
}
