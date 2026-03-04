package ua.com.kneu.unit10.creational.abst_factory;

public class Main {

    public static void main(String[] args) {

        AppleBody appleBody = new AppleBody();
        AppleHead appleHead = new AppleHead();
        SonyBody sonyBody = new SonyBody();
        IbmHead ibmHead = new IbmHead();

        Robot robot = new Robot();
        robot.setBody(appleBody);
        robot.setHead(ibmHead);

        System.out.println(robot);

        Robot robot2 = new Robot();
        robot2.setBody(sonyBody);
        robot2.setHead(appleHead);
        System.out.println(robot2);


    }
}
