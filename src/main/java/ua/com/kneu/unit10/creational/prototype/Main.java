package ua.com.kneu.unit10.creational.prototype;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Robot robot = new Robot();
        System.out.println(robot);

        Robot t2000 = (Robot) robot.copy("Robot 1", "T2000");
        System.out.println(t2000);

        List<Robot> robots = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            robots.add(new Robot("Robot" + i, "T" + i + "000"));
        }

        for (Robot el : robots) {
            System.out.println(el);
        }

        for (int i = 0; i < 10; i++) {
            robots.add(new Robot("Robot" + i, "T" + i + "000"));
        }

        for (int i = 0; i < robots.size(); i++) {
            System.out.println(robots.get(i));
        }

        int i = 0;

        while (i < robots.size()) {
            System.out.println(robots.get(i));
            i++;
        }

        i = 0;
        do {
            System.out.println(robots.get(i));
            i++;
        } while (i < robots.size());


    }

}
