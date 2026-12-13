interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

interface Sleepable {
    void sleep();
}

class HumanWorker implements Workable, Eatable, Sleepable {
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

class RobotWorker implements Workable {
    @Override
    public void work() {
        System.out.println("Robot is working non-stop without needing food or sleep.");
    }
}

public class ISPFollowed {
    public static void main(String[] args) {
        HumanWorker human = new HumanWorker();
        human.work();
        human.eat();
        human.sleep();

        RobotWorker robot = new RobotWorker();
        robot.work();
        // Robot does not implement Eatable or Sleepable, so it cannot be forced to have those methods!
    }
}
