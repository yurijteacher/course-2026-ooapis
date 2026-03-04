package ua.com.kneu.unit10.structural.composite;

public class Main {

    public static void main(String[] args) {

        Robot1 robot1 = new Robot1();
        Robot2 robot2 = new Robot2();
        Robot3 robot3 = new Robot3();

        RobotComposite robotComposite = new RobotComposite();
        robotComposite.addComponent(new Robot1());
        robotComposite.addComponent(new Robot2());


        RobotComposite robotComposite2 = new RobotComposite();
        robotComposite2.addComponent(new Robot3());

        RobotComposite robotComposite3 = new RobotComposite();
        robotComposite3.addComponent(robotComposite2);
        robotComposite3.addComponent(robotComposite);
        robotComposite2.addComponent(robot1);

        robotComposite3.active();



    }

}
