public class Spinner
{
    private int sections;
    private int lastSpin;
    private int spins;
    private int sum;

    public Spinner(int sections) { this.sections = sections; }

    public void spin()
    {
        lastSpin = (int) (Math.random() * sections + 1);
        spins++;
        sum += lastSpin;
    }
    public int getSpinValue() { return lastSpin; }
    public int getSpinSum() { return sum; }
    public int getSpinCount() { return spins; }
    public double averageSpin() { return (double) sum / spins; }
}
