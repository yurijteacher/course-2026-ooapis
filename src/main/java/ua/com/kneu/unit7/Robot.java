package ua.com.kneu.unit7;

public abstract class Robot {

    Body body;
    Hand hand;
    Leg leg;
    Head head;

    public Robot() {
    }

    public Robot(Body body, Hand hand, Leg leg, Head head) {
        this.body = body;
        this.hand = hand;
        this.leg = leg;
        this.head = head;
    }

    public abstract void update();

}
