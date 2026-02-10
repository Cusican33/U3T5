public class ActivityTracker
{
    private int goal;
    private int time;
    private int maxTime;
    private int sessions;

    public ActivityTracker(int goal)
    {
        this.goal = goal;
    }

    public void logMinutes(int mins)
    {
        time += mins;
        sessions++;
        if (maxTime < mins) maxTime = mins;
    }

    public boolean goalAchieved()
    {
        return time >= goal;
    }

    public int getTime()
    {
        return time;
    }

    public int getMaxTime()
    {
        return maxTime;
    }

    public int getSessions()
    {
        return sessions;
    }
}
