package ua.com.kneu.unit_5;

public interface Calculation {

    final int a = 5;

    default double add(double a, double b){
       return a + b;
    }

    static double sub(double a, double b){
        return a - b;
    }

    double mul(double a, double b);
    double div(double a, double b);

}
