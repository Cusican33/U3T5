public class Main
{
    public static void main(String[] args)
    {
        Dice dice1 = new Dice(6);
        System.out.println("--- CREATING A DICE OBJECT WITH " + dice1.getSides() + " SIDES ---");
        System.out.println("initial roll count = " + dice1.getRolls());
        System.out.println("initial roll value = " + dice1.getLastRoll());
        System.out.println();
        System.out.println("dice rolled: " + dice1.roll());
        System.out.println("roll count = " + dice1.getRolls());
        System.out.println("most recent roll = " + dice1.getLastRoll());
        System.out.println();
        System.out.println("dice rolled: " + dice1.roll());
        System.out.println("roll count = " + dice1.getRolls());
        System.out.println("most recent roll = " + dice1.getLastRoll());
        System.out.println();
        System.out.println("dice rolled: " + dice1.roll());
        System.out.println("dice rolled: " + dice1.roll());
        System.out.println("dice rolled: " + dice1.roll());
        System.out.println("roll count = " + dice1.getRolls());
        System.out.println("most recent roll = " + dice1.getLastRoll());
        System.out.println();
        System.out.println("--- number of sides updated to 20 ---");
        dice1.setSides(20);
        System.out.println("dice rolled: " + dice1.roll());
        System.out.println("roll count = " + dice1.getRolls());
        System.out.println("most recent roll = " + dice1.getLastRoll());
        System.out.println();
        System.out.println("dice rolled: " + dice1.roll());
        System.out.println("roll count = " + dice1.getRolls());
        System.out.println("most recent roll = " + dice1.getLastRoll());
        System.out.println();
        System.out.println("dice rolled: " + dice1.roll());
        System.out.println("dice rolled: " + dice1.roll());
        int roll = dice1.roll();
        System.out.println("dice rolled: " + roll);
        System.out.println("roll count = " + dice1.getRolls());
        System.out.println("most recent roll = " + dice1.getLastRoll());
        System.out.println();
        if (roll == dice1.getLastRoll()) {
            System.out.println("PASS");
        } else {
            System.out.println("!!!!!! FAIL: most recent roll not being tracked correctly ");
        }
        System.out.println();
        System.out.println("--- CREATING A SECOND DICE OBJECT WITH 10 SIDES ---");
        Dice dice2 = new Dice(10);
        System.out.println("dice 2 rolled: " + dice2.roll());
        System.out.println("dice 2 rolled: " + dice2.roll());
        System.out.println("dice 2 rolled: " + dice2.roll());
        System.out.println("dice 2 rolled: " + dice2.roll());
        System.out.println("dice 2 rolled: " + dice2.roll());
        System.out.println("dice 2 rolled: " + dice2.roll());
        System.out.println("dice 2 rolled: " + dice2.roll());
        roll = dice2.roll();
        System.out.println("dice 2 rolled: " + roll);
        System.out.println("dice 2 roll count = " + dice2.getRolls());
        System.out.println("dice 1 roll count = " + dice1.getRolls());
        System.out.println();
        if (roll == dice2.getLastRoll()) {
            System.out.println("PASS");
        } else {
            System.out.println("!!!!!! FAIL: most recent roll not being tracked correctly ");
        }
        if (dice1.getRolls() == 10 && dice2.getRolls() == 8) {
            System.out.println("PASS");
        } else {
            System.out.println("!!!!!! FAIL: roll count not being tracked correctly ");
        }

        Prism prism = new Prism(5, 6, 10);
        System.out.println(prism.dimensions());
        System.out.println();

// test volume and surfaceArea methods
        int vol = prism.volume();
        int surfaceArea = prism.surfaceArea();
        System.out.println(vol);
        System.out.println(surfaceArea);
        System.out.println();

// test setter methods
        prism.setLength(8);
        prism.setWidth(15);
        prism.setHeight(20);
        System.out.println(prism.dimensions());
        System.out.println();

// retest volume and surfaceArea methods after setting new dimensions
        vol = prism.volume();
        surfaceArea = prism.surfaceArea();
        System.out.println(vol);
        System.out.println(surfaceArea);
        System.out.println();

        Spinner spinner = new Spinner(10);
        spinner.spin();  System.out.println(spinner.getSpinValue());
        System.out.println(spinner.getSpinCount());
        System.out.println(spinner.getSpinSum());
        System.out.println(spinner.averageSpin() + "\n");

        spinner.spin();
        System.out.println(spinner.getSpinValue());
        System.out.println(spinner.getSpinCount());
        System.out.println(spinner.getSpinSum());
        System.out.println(spinner.averageSpin() + "\n");

        spinner.spin();
        System.out.println(spinner.getSpinValue());
        System.out.println(spinner.getSpinCount());
        System.out.println(spinner.getSpinSum());
        System.out.println(spinner.averageSpin() + "\n");

        spinner.spin();
        System.out.println(spinner.getSpinValue());
        System.out.println(spinner.getSpinCount());
        System.out.println(spinner.getSpinSum());
        System.out.println(spinner.averageSpin() + "\n");

        ActivityTracker tracker = new ActivityTracker(320);
        tracker.logMinutes(60);
        System.out.println(tracker.getTime());
        System.out.println(tracker.getSessions());
        System.out.println(tracker.getMaxTime());
        System.out.println(tracker.goalAchieved() + "\n");

        tracker.logMinutes(90);
        System.out.println(tracker.getTime());
        System.out.println(tracker.getSessions());
        System.out.println(tracker.getMaxTime());
        System.out.println(tracker.goalAchieved() + "\n");

        tracker.logMinutes(100);
        System.out.println(tracker.getTime());
        System.out.println(tracker.getSessions());
        System.out.println(tracker.getMaxTime());
        System.out.println(tracker.goalAchieved() + "\n");

        tracker.logMinutes(30);
        System.out.println(tracker.getTime());
        System.out.println(tracker.getSessions());
        System.out.println(tracker.getMaxTime());
        System.out.println(tracker.goalAchieved() + "\n");

        tracker.logMinutes(20);
        System.out.println(tracker.getTime());
        System.out.println(tracker.getSessions());
        System.out.println(tracker.getMaxTime());
        System.out.println(tracker.goalAchieved() + "\n");

        tracker.logMinutes(45);
        System.out.println(tracker.getTime());
        System.out.println(tracker.getSessions());
        System.out.println(tracker.getMaxTime());
        System.out.println(tracker.goalAchieved() + "\n");

        tracker.logMinutes(80);
        System.out.println(tracker.getTime());
        System.out.println(tracker.getSessions());
        System.out.println(tracker.getMaxTime());
        System.out.println(tracker.goalAchieved() + "\n");
    }
}
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!
//Our purpose is to create beauty!