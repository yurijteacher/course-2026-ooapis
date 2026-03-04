package ua.com.kneu.unit8;

import java.util.HashMap;
import java.util.Map;

public class MyMap {

    static void main() {

        Map<Integer,String> map = new HashMap<>();
        map.put(1,"Jeep");
        map.put(2,"Sport car");

        for (Map.Entry<Integer,String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ", " + entry.getValue());
        }

        System.out.println(map.get(2));
        map.remove(1);
        map.put(1,"Jeep");


    }


}
