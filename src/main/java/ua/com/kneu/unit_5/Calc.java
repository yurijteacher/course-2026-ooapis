package ua.com.kneu.unit_5;

public class Calc implements Calculation {


    @Override
    public double mul(double a, double b) {
        return a * b;
    }

    @Override
    public double div(double a, double b) {

//        if (b == 0) {
//            return 0;
//        } else {
//            return a / b;
//        }

        return (b!=0) ? a/b : 0;
    }
}
