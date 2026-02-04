public class Dice
{
    private int sides;
    private int lastRoll;
    private int rolls;

    public Dice(int sides) { this.sides = sides; }
    public Dice() { sides = 6; }

    public int roll()
    {
        lastRoll = (int) (Math.random() * (sides + 1));
        rolls++;
        return lastRoll;
    }

    public void setSides(int sides) { this.sides = sides; }
    public int getSides() { return sides; }
    public int getLastRoll() { return lastRoll; }
    public int getRolls() { return rolls; }
}
