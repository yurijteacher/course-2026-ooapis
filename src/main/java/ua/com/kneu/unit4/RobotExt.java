package ua.com.kneu.unit4;

public class RobotExt extends Robot {

    double totalDistance = 0;

    public RobotExt() {
    }

    public RobotExt(double x, double y, double course, double distance) {
        super(x, y, course, distance);
    }

    static void main() {
        RobotExt robot = new RobotExt(100,100,90,1000);
        robot.forward();
        System.out.println(robot);
    }

    @Override
    public void forward() {
        super.forward();
        totalDistance += super.distance;
    }

    @Override
    public String toString() {
        return "RobotExt{" +
                "totalDistance=" + totalDistance +
                ", x=" + x +
                ", y=" + y +
                ", course=" + course +
                ", distance=" + distance +
                '}';
    }
}
