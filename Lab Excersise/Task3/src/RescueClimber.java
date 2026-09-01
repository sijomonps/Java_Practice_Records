// Rescue Climber class

class RescueClimber extends RescueRobot implements Climbable {

    // Constructor
    public RescueClimber(String robotName, int robotId) {
        super(robotName, robotId);
    }

    // Implement Climbable interface
    @Override
    public void climb() {
        System.out.println("Robot is climbing the mountain.");
    }

    // Implement abstract method
    @Override
    void performMission() {
        System.out.println("Mission: Mountain rescue operation.");
    }
}