package uk.ac.mmu.game.domain.dice;

import java.util.Random;

/**
 * Single die implementation for the Single Die variation.
 * Always uses a single 6-sided die.
 * 
 * This variation implements the requirement for running the game with either
 * two dice (standard) or a single die (variation).
 */
public class SingleDie implements DiceRoller {
    
    private final Random random = new Random();
    
    @Override
    public int roll() {
        // Single 6-sided die - returns value between 1 and 6 inclusive
        return random.nextInt(6) + 1;
    }
}
