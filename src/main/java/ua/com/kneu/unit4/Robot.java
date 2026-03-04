package ua.com.kneu.unit4;

import static java.lang.Math.*;
import static java.lang.Math.PI;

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

        Robot robot = new Robot();
        robot.forward();
        System.out.println(robot);


    }

}
