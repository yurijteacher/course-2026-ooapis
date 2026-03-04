package ua.com.kneu.unit10.creational.singleton;

import java.util.Calendar;

public class Main {

    public static void main(String[] args) {

        Singleton test1 = Singleton.getInstance();
        test1.print();

        Singleton test2 = Singleton.getInstance();
        test2.print();

        Calendar calendar = Calendar.getInstance();
        System.out.println(calendar.get(Calendar.YEAR));
        System.out.println(calendar.get(Calendar.MONTH));
        System.out.println(calendar.get(Calendar.DAY_OF_MONTH));

    }

}
