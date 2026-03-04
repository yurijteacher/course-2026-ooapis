package ua.com.kneu.unit1;

public class First {

    static int i = 10;
    static double d = 10.0;

    static void main() {
        print();
        System.out.println(add(i, d));
    }

    static public void print(){
        System.out.println(i + ", " + d);
    }

    static double add(double a, double b){
        return a + b;
    }

}
