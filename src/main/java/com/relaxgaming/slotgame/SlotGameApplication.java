package com.relaxgaming.slotgame;

import com.relaxgaming.slotgame.config.SymbolWeightConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SlotGameApplication {
    public static void main(String[] args) {
        SpringApplication.run(SlotGameApplication.class, args);
    }

    @Bean
    public GameFactory gameFactory() {
        return new GameFactory(null);
    }

    @Bean
    public GameService gameService(GameFactory factory) {
        return new GameService(factory.getSymbolWeightConfig());
    }

    @Bean
    public com.relaxgaming.slotgame.simulation.SimulationEngine simulationEngine(GameFactory factory) {
        return factory.createSimulationEngine();
    }
}
