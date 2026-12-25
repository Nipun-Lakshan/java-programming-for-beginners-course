class MyRobot {

    private String robotName; // This attribute can be accessed within the MyRobot class only

    public String getRobotName() { // Getter method for RobotName

        return robotName; // Returns current robot name

    }

    public void setRobotName(String newRobotName) { // Setter method for RobotName

        this.robotName = newRobotName; // Sets the robot name to new value

    }

}

class Encapsulation {

    public static void main(String[] args) {

        MyRobot robot = new MyRobot(); // Initialize an object, bot, of the class MyRobot
        robot.setRobotName("Bot-202"); // Sets robotName to "Bot-202"
        System.out.println(robot.getRobotName()); // Gets robotName and prints it

    }

}