# Slot Game Server

Backend implementation of an 8x8 cluster-based slot game with avalanche mechanics and provably fair system.

## Features

- 8x8 grid cluster-based slot game
- Horizontal and vertical cluster wins (5+ symbols)
- Wild symbols (WR) that match any symbol
- Blocker symbols that can be destroyed
- Avalanche mechanics (cascading wins)
- Provably fair system with client/server seeds
- REST API endpoints
- RTP (Return to Player) simulation capability
- Command-line interface

## Prerequisites

- Java 17 or higher
- Maven 3.8 or higher

## Building the Project

```bash
mvn clean package
```

This will create a JAR file at `target/slot-game-1.0.0.jar`

## Running the Application

### Option 1: Command-Line Interface (CLI)

Run the CLI application:

```bash
java -cp target/slot-game-1.0.0.jar com.relaxgaming.slotgame.CommandLineApp
```

Or if you've built the JAR with the main class configured:

```bash
java -jar target/slot-game-1.0.0.jar
```

**CLI Menu Options:**

1. **Play Single Round** - Play a single game round with provably fair seeds
2. **Run Simulation** - Run RTP simulations with configurable parameters
3. **Verify Round** - Verify a previous round using seeds (provably fair)
4. **Exit** - Exit the application

### Option 2: REST API Server

Start the Spring Boot REST API server:

```bash
java -cp target/slot-game-1.0.0.jar com.relaxgaming.slotgame.SlotGameApplication
```

Or using Maven:

```bash
mvn spring-boot:run
```

The server will start on `http://localhost:8080`

## Calculating RTP (Return to Player)

### Using CLI

1. Run the CLI application:

   ```bash
   java -cp target/slot-game-1.0.0.jar com.relaxgaming.slotgame.CommandLineApp
   ```

2. Select option **2** (Run Simulation)

3. Enter the number of rounds (recommended: 10,000 - 100,000 for accurate RTP)

4. The simulation will run and display:
   - Total rounds played
   - Total bets
   - Total wins
   - **RTP percentage**
   - Detailed statistics (win frequency, average win, max win, etc.)

**Example:**

```
Number of rounds: 10000
Bet Amount: 10.0 EUR

Results:
  RTP: 94.5%
  Total Bets: 100,000.00 EUR
  Total Wins: 94,500.00 EUR
  Win Frequency: 32.5%
```

### Using REST API

**Endpoint:** `POST /api/simulation/run`

**Request:**

```bash
curl -X POST http://localhost:8080/api/simulation/run \
  -H "Content-Type: application/json" \
  -d '{
    "numberOfRounds": 10000,
    "betAmount": 10.0,
    "collectDetailedStats": true
  }'
```

**Response:**

```json
{
  "totalRounds": 10000,
  "totalBets": 100000.0,
  "totalWins": 94500.0,
  "rtp": 94.5,
  "statistics": {
    "roundsWithWin": 3250,
    "winFrequency": 32.5,
    "averageWin": 29.08,
    "maxWin": 500.0,
    "averageAvalanches": 2.3,
    "maxAvalanches": 8
  }
}
```

### RTP Calculation Formula

RTP is calculated as:

```
RTP = (Total Wins / Total Bets) × 100%
```

For accurate RTP calculation:

- Run at least **10,000 rounds** (recommended: 50,000+)
- Use consistent bet amounts
- The RTP should stabilize around **90-98%** depending on game configuration

## REST API Endpoints

### Base URL

```
http://localhost:8080/api
```

### 1. Get Server Seed Hash

Get a server seed hash before playing a round (for provably fair verification).

**Endpoint:** `GET /api/game/server-seed-hash`

**Request:**

```bash
curl http://localhost:8080/api/game/server-seed-hash
```

**Response:**

```json
{
  "serverSeedHash": "5d41402abc4b2a76b9719d911017c592...",
  "serverSeed": "a1b2c3d4-e5f6-7890-abcd-ef1234567890"
}
```

**Note:** In production, only the hash should be returned. The server seed should be stored securely and revealed after the round.

---

### 2. Play Round

Play a game round with provably fair seeds.

**Endpoint:** `POST /api/game/play`

**Request:**

```bash
curl -X POST http://localhost:8080/api/game/play \
  -H "Content-Type: application/json" \
  -d '{
    "clientSeed": "player_chosen_12345",
    "serverSeed": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "betAmount": 10.0
  }'
```

**Response:**

```json
{
  "roundId": "abc-123-def-456",
  "seedInfo": {
    "clientSeed": "player_chosen_12345",
    "serverSeed": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "serverSeedHash": "5d41402abc4b2a76b9719d911017c592...",
    "combinedSeed": 1234567890123
  },
  "betAmount": 10.0,
  "totalWin": 15.0,
  "finalAmount": 15.0,
  "initialGrid": {
    "size": 8,
    "symbols": [["H1", "L5", "H2", ...], ...]
  },
  "spins": [
    {
      "spinNumber": 0,
      "gridBefore": {...},
      "clusters": [...],
      "payouts": [...],
      "spinWin": 15.0,
      "hasWin": true,
      ...
    }
  ]
}
```

---

### 3. Verify Round

Verify a game round by replaying it with the same seeds (provably fair).

**Endpoint:** `POST /api/game/verify`

**Request:**

```bash
curl -X POST http://localhost:8080/api/game/verify \
  -H "Content-Type: application/json" \
  -d '{
    "clientSeed": "player_chosen_12345",
    "serverSeed": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "betAmount": 10.0
  }'
```

**Response:**

```json
{
  "verified": true,
  "message": "Round verified successfully. Same seeds produce identical results.",
  "replayedRound": {
    "roundId": "verification-xyz",
    "totalWin": 15.0,
    ...
  }
}
```

---

### 4. Run Simulation

Run an RTP simulation with specified parameters.

**Endpoint:** `POST /api/simulation/run`

**Request:**

```bash
curl -X POST http://localhost:8080/api/simulation/run \
  -H "Content-Type: application/json" \
  -d '{
    "numberOfRounds": 10000,
    "betAmount": 10.0,
    "randomSeed": null,
    "collectDetailedStats": true
  }'
```

**Response:**

```json
{
  "totalRounds": 10000,
  "totalBets": 100000.0,
  "totalWins": 94500.0,
  "rtp": 94.5,
  "statistics": {
    "roundsWithWin": 3250,
    "roundsWithoutWin": 6750,
    "winFrequency": 32.5,
    "averageWin": 29.08,
    "maxWin": 500.0,
    "averageAvalanches": 2.3,
    "maxAvalanches": 8
  }
}
```

**Request Parameters:**

- `numberOfRounds` (required): Number of rounds to simulate
- `betAmount` (required): Bet amount per round (must be > 0)
- `randomSeed` (optional): Random seed for deterministic simulation (null for random)
- `collectDetailedStats` (optional): Whether to collect detailed statistics (default: true)

---

## Error Responses

All endpoints return standard HTTP status codes:

- `200 OK`: Success
- `400 Bad Request`: Invalid request parameters
- `500 Internal Server Error`: Server error

**Error Response Format:**

```json
{
  "error": "Bad Request",
  "message": "Client seed is required",
  "status": 400
}
```

---

## Provably Fair System

The game uses a provably fair system to ensure transparency and fairness:

### How It Works

1. **Before Round:**

   - Client requests server seed hash
   - Server generates a random seed and returns its hash
   - Client provides their own seed

2. **During Round:**

   - Server combines client seed + server seed
   - Uses combined seed to generate deterministic game results
   - Same seeds always produce identical results

3. **After Round:**
   - Server reveals the actual server seed
   - Client can verify the hash matches
   - Client can replay the round to verify results

### Verification Flow

```bash
# Step 1: Get server seed hash
curl http://localhost:8080/api/game/server-seed-hash
# Save the serverSeedHash

# Step 2: Play round with your client seed
curl -X POST http://localhost:8080/api/game/play \
  -H "Content-Type: application/json" \
  -d '{
    "clientSeed": "my_seed_123",
    "serverSeed": "from_step_1",
    "betAmount": 10.0
  }'

# Step 3: Verify the round (optional)
curl -X POST http://localhost:8080/api/game/verify \
  -H "Content-Type: application/json" \
  -d '{
    "clientSeed": "my_seed_123",
    "serverSeed": "from_step_1",
    "betAmount": 10.0
  }'
```

---

## Game Mechanics

### Grid

- 8x8 grid (64 cells)
- Symbols: H1-H4 (high value), L5-L8 (low value), WR (wild), BLOCKER

### Winning Clusters

- Minimum 5 connected symbols (horizontal or vertical only)
- Wild symbols (WR) can substitute for any symbol
- Clusters must be connected horizontally or vertically

### Avalanche System

1. Winning clusters are detected
2. Winning symbols are destroyed
3. Adjacent blockers (H/V) are also destroyed
4. Gravity: Symbols fall down to fill empty spaces
5. Refill: Empty top positions are filled with new symbols
6. Process repeats until no more wins

### Payout Calculation

```
Payout = (Multiplier / BASE_BET) × BetAmount
Where BASE_BET = 10 EUR
```

Multipliers vary by symbol type and cluster size (5-8, 9-12, 13-16, 17+).

---

## Testing

Run all tests:

```bash
mvn clean test
```

Expected: All 470 tests should pass.

---

## Project Structure

```
slot_game/
├── src/
│   ├── main/java/com/relaxgaming/slotgame/
│   │   ├── model/          # Domain models (Symbol, Grid, Cluster, etc.)
│   │   ├── config/         # Configuration (payouts, weights, constants)
│   │   ├── generator/      # Grid generation with provably fair seeds
│   │   ├── detector/       # Cluster detection algorithms
│   │   ├── calculator/     # Payout calculations
│   │   ├── destroyer/      # Symbol destruction logic
│   │   ├── avalanche/      # Avalanche mechanics (gravity, refill)
│   │   ├── engine/         # Game round engine
│   │   ├── dto/            # Data transfer objects for API
│   │   ├── controller/     # REST API controllers
│   │   ├── simulation/     # RTP simulation engine
│   │   ├── GameService.java
│   │   ├── GameFactory.java
│   │   ├── CommandLineApp.java
│   │   └── SlotGameApplication.java
│   └── test/               # Unit tests
└── pom.xml
```

---

## Examples

### Example 1: Play a Round via CLI

```bash
$ java -cp target/slot-game-1.0.0.jar com.relaxgaming.slotgame.CommandLineApp

Choose option: 1
Enter bet amount: 10
Enter client seed (or press enter for default): my_seed_123

🔒 Server Seed Hash: 5d41402abc4b2a76b9719d911017c592...

📊 INITIAL GRID
[Grid displayed]

🎰 AVALANCHE #1
[Winning clusters and payouts displayed]

💵 Total Win: 15.00 EUR
```

### Example 2: Calculate RTP via API

```bash
$ curl -X POST http://localhost:8080/api/simulation/run \
  -H "Content-Type: application/json" \
  -d '{"numberOfRounds": 10000, "betAmount": 10.0, "collectDetailedStats": true}'

{
  "rtp": 94.5,
  "totalRounds": 10000,
  "totalBets": 100000.0,
  "totalWins": 94500.0,
  ...
}
```

---

## Notes

- All monetary amounts are in EUR
- Bet amounts must be greater than 0
- Server seed should be kept secret until after the round
- Same seeds always produce identical game results (deterministic)
- RTP calculations require sufficient sample size (10,000+ rounds recommended)

---

## License

This project is part of a coding assignment.
