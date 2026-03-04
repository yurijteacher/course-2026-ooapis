package ua.com.kneu.unit7;

public class RobotT1000 extends Robot {

    String name = "black";

    public RobotT1000(String name) {
        this.name = name;
    }

    public RobotT1000(Body body, Hand hand, Leg leg, Head head, String name) {
        super(body, hand, leg, head);
        this.name = name;
    }

    public RobotT1000(Body body) {
        this.body = body;
    }

    @Override
    public String toString() {
        return "RobotT1000{" +
                "name='" + name + '\'' +
                ", body=" + body +
                ", hand=" + hand +
                ", leg=" + leg +
                ", head=" + head +
                '}';
    }

    @Override
    public void update() {
        System.out.println("Update RobotT1000");
    }
}
