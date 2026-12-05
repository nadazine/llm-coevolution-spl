package jab.movement;

import robocode.AdvancedRobot;
import java.util.Random;

public class BasicRandomMovement extends Movement {

    private Random random = new Random();

    public BasicRandomMovement(AdvancedRobot bot) {
        super(bot);
    }

    @Override
    public void move() {
        // Implement basic random movement logic
        bot.turnRight(random.nextInt(360));
        bot.ahead(random.nextInt(200));
    }
}