// Rescue Boat class

class RescueBoat extends RescueRobot implements Swimmable {

    // Constructor
    public RescueBoat(String robotName, int robotId) {
        super(robotName, robotId);
    }

    // Implement Swimmable interface
    @Override
    public void swim() {
        System.out.println("Boat is moving through water.");
    }

    // Implement abstract method
    @Override
    void performMission() {
        System.out.println("Mission: Rescuing people in floods.");
    }
}