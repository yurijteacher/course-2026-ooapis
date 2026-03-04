package ua.com.kneu.unit10.creational.abst_factory;

public class Robot {

    private Body body;
    private Head head;

    public Robot() {
    }

    public Robot(Body body, Head head) {
        this.body = body;
        this.head = head;
    }

    public Body getBody() {
        return body;
    }

    public void setBody(Body body) {
        this.body = body;
    }

    public Head getHead() {
        return head;
    }

    public void setHead(Head head) {
        this.head = head;
    }

    @Override
    public String toString() {
        return "Robot{" +
                "body=" + body +
                ", head=" + head +
                '}';
    }
}
