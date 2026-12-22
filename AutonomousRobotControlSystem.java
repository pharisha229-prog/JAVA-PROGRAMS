
class RobotModule {
    final int moduleId;

    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

    void initialize() {
        System.out.println("Robot module initialized");
    }

    void executeOperation() {
        System.out.println("Module operation started");
    }

    void displayModuleId() {
        System.out.println("Module ID: " + moduleId);
    }
}

class Navigation extends RobotModule {

    Navigation(int moduleId) {
        super(moduleId);
    }

    @Override
    void initialize() {
        System.out.println("Navigation module initialized");
    }

    @Override
    void executeOperation() {
        System.out.println("Navigation module: Robot is moving towards destination");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int moduleId) {
        super(moduleId);
    }

    @Override
    void initialize() {
        System.out.println("Object Detection module initialized");
    }

    @Override
    void executeOperation() {
        System.out.println("Object Detection module: Detecting nearby objects");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int moduleId) {
        super(moduleId);
    }

    @Override
    void initialize() {
        System.out.println("Obstacle Avoidance module initialized");
    }

    @Override
    void executeOperation() {
        System.out.println("Obstacle Avoidance module: Identifying obstacles and planning a safe route");
    }
}

public class AutonomousRobotControlSystem {
    public static void main(String[] args) {

        Navigation navigation = new Navigation(101);

        ObjectDetection detection = new ObjectDetection(102);

        ObstacleAvoidance avoidance = new ObstacleAvoidance(103);

        System.out.println("NAVIGATION MODULE");
        navigation.displayModuleId();
        navigation.initialize();
        navigation.executeOperation();

        System.out.println();

        System.out.println("OBJECT DETECTION MODULE");
        detection.displayModuleId();
        detection.initialize();
        detection.executeOperation();

        System.out.println();

        System.out.println("OBSTACLE AVOIDANCE MODULE");
        avoidance.displayModuleId();
        avoidance.initialize();
        avoidance.executeOperation();
    }
}
