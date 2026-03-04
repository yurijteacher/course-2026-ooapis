package ua.com.kneu.unit2;

import static java.lang.Math.*;

public class Robot {

    double x = 0;
    double y = 0;
    double course = 90;
    double distance = 100;

    public Robot() {}

    public Robot(double x) {
        this.x = x;
    }

    public Robot(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Robot(double x, double y, double course) {
        this.x = x;
        this.y = y;
        this.course = course;
    }

    public Robot(double x, double y, double course, double distance) {
        this.x = x;
        this.y = y;
        this.course = course;
        this.distance = distance;
    }

    public void forward(){
        x += distance * cos(course * PI/180);
        y += distance * sin(course * PI/180);
    }

    @Override
    public String toString() {
       return "x:"+x+
               ", y:" +y+
               ", course:" +course+
               ", distance:"+distance;
    }


    static void main() {

        Robot robot1 = new Robot();

        System.out.println(robot1.toString());

        Robot robot2 = new Robot(100,100);
        System.out.println(robot2);

        Robot robot3 = new Robot(100,100,45,100);
        System.out.println(robot3);

        robot3.x = 5;
        robot3.y = 5;
        robot3.course = 90;
        robot3.distance = 100;

        robot3.forward();
        System.out.println(robot3);

    }


}
