public class Spinner
{
    private int sections;

    public Spinner(int sections) { this.sections = sections; }

    public int getSpinValue()
    {
        int spin = (int) (Math.random() * sections + 1);

    }

}
