package ua.com.kneu.unit8;

import java.util.LinkedList;
import java.util.Queue;

public class MyFiFo {


    static void main() {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);

        System.out.println(q.peek());
        System.out.println(q);

        System.out.println(q.poll());
        System.out.println(q);

    }
}
