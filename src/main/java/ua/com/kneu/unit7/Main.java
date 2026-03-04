package ua.com.kneu.unit7;

public class Main {

    static void main() {

        // Robot robot = new Robot();

        AppleHand hand = new AppleHand();
        AppleLeg leg = new AppleLeg();
        IbmHead head = new IbmHead();
        SonyBody body = new SonyBody();

        // Body body, Hand hand, Leg leg, Head head, String name
        RobotT1000 robotT1000 = new RobotT1000(body, hand, leg, head, "red");


    }

}
