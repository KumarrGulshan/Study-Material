interface Worker {
    void work();
    void eat();
    void sleep();
}

class HumanWorker implements Worker {
    @Override
    public void work() {
        System.out.println("Human is working.");
    }

    @Override
    public void eat() {
        System.out.println("Human is eating lunch.");
    }

    @Override
    public void sleep() {
        System.out.println("Human is sleeping at night.");
    }
}

class RobotWorker implements Worker {
    @Override
    public void work() {
        System.out.println("Robot is working non-stop.");
    }

    @Override
    public void eat() {
        // Robots don't eat! Forced implementation.
        throw new UnsupportedOperationException("Robots do not eat!");
    }

    @Override
    public void sleep() {
        // Robots don't sleep! Forced implementation.
        throw new UnsupportedOperationException("Robots do not sleep!");
    }
}

public class ISPViolated {
    public static void main(String[] args) {
        Worker human = new HumanWorker();
        human.work();
        human.eat();
        human.sleep();

        Worker robot = new RobotWorker();
        robot.work();
        try {
            robot.eat();
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
