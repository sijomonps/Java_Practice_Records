// Rescue Amphibian Robot

class RescueAmphibian extends RescueRobot
        implements Flyable, Swimmable, Climbable {

    // Constructor
    public RescueAmphibian(String robotName, int robotId) {
        super(robotName, robotId);
    }

    // Fly
    @Override
    public void fly() {
        System.out.println("Robot is flying.");
    }

    // Swim
    @Override
    public void swim() {
        System.out.println("Robot is swimming.");
    }

    // Climb
    @Override
    public void climb() {
        System.out.println("Robot is climbing.");
    }

    // Mission
    @Override
    void performMission() {
        System.out.println("Mission: Multi-purpose rescue operation.");
    }
}