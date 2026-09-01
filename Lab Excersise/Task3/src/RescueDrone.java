// Rescue Drone class

class RescueDrone extends RescueRobot implements Flyable {

    // Constructor
    public RescueDrone(String robotName, int robotId) {
        super(robotName, robotId);
    }

    // Implement Flyable interface
    @Override
    public void fly() {
        System.out.println("Drone is flying.");
    }

    // Implement abstract method
    @Override
    void performMission() {
        System.out.println("Mission: Searching missing people from the air.");
    }
}