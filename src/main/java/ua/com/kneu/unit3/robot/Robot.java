package ua.com.kneu.unit3.robot;

public class Robot {

    double x = 0;
    private double y = 0;
    protected double course = 0;
    public double distance = 100;

    @Override
    public String toString() {
        return "Robot{" +
                "x=" + x +
                ", y=" + y +
                ", course=" + course +
                ", distance=" + distance +
                '}';
    }

    static void main() {
        Robot robot = new Robot();
        System.out.println(robot);
    }
}
