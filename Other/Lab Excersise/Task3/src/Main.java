public class Main {

    public static void main(String[] args) {

        // -----------------------------
        // Using Abstract Class References
        // -----------------------------

        RescueRobot robot1 = new RescueDrone("Sky Drone", 101);
        RescueRobot robot2 = new RescueBoat("Water Boat", 102);
        RescueRobot robot3 = new RescueClimber("Mountain Climber", 103);
        RescueRobot robot4 = new RescueAmphibian("Rescue Master", 104);

        // Store all robots in an array
        RescueRobot[] robots = {robot1, robot2, robot3, robot4};

        // Display robot details using abstract class reference
        for (RescueRobot robot : robots) {

            System.out.println("----------------------------");

            robot.displayRobotDetails();

            robot.startRobot();

            robot.performMission();

            System.out.println();
        }

        // -----------------------------
        // Using Interface References
        // -----------------------------

        System.out.println("===== Flyable Robots =====");

        Flyable flyRobot1 = new RescueDrone("Sky Drone", 101);
        Flyable flyRobot2 = new RescueAmphibian("Rescue Master", 104);

        flyRobot1.fly();
        flyRobot2.fly();

        System.out.println();

        System.out.println("===== Swimmable Robots =====");

        Swimmable swimRobot1 = new RescueBoat("Water Boat", 102);
        Swimmable swimRobot2 = new RescueAmphibian("Rescue Master", 104);

        swimRobot1.swim();
        swimRobot2.swim();

        System.out.println();

        System.out.println("===== Climbable Robots =====");

        Climbable climbRobot1 = new RescueClimber("Mountain Climber", 103);
        Climbable climbRobot2 = new RescueAmphibian("Rescue Master", 104);

        climbRobot1.climb();
        climbRobot2.climb();

    }

}