package targeting;
import java.util.Random;

public class GuessFactorTargeting {
  private Random random;
  private double factor;

  public GuessFactorTargeting() {
    random = new Random();
    factor = 0.5;
  }

  public void setFactor(double f) {
    factor = f;
  }

  public double getFactor() {
    return factor;
  }

  public double guessFactor() {
    return factor * random.nextDouble();
  }
}