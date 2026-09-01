// Abstract class

abstract class RescueRobot {

    // Common data
    String robotName;
    int robotId;

    // Constructor
    public RescueRobot(String robotName, int robotId) {
        this.robotName = robotName;
        this.robotId = robotId;
    }

    // Concrete method
    public void displayRobotDetails() {
        System.out.println("Robot Name : " + robotName);
        System.out.println("Robot ID   : " + robotId);
    }

    // Concrete method
    public void startRobot() {
        System.out.println("Robot Started");
    }

    // Abstract method
    abstract void performMission();
}