package ua.com.kneu.unit8;

import java.util.Comparator;
import java.util.TreeSet;

public class MyTree {

    static void main() {

        TreeSet<Integer> treeSet = new TreeSet<>(Comparator.naturalOrder());
        treeSet.add(4);
        treeSet.add(3);
        treeSet.add(2);
        treeSet.add(10);

        TreeSet<Integer> treeSet2 = new TreeSet<>(Comparator.reverseOrder());
        treeSet2.add(4);
        treeSet2.add(3);
        treeSet2.add(12);
        treeSet2.add(14);

        System.out.println(treeSet);
        System.out.println(treeSet2);

        //
        TreeSet<Integer> treeSet3 = new TreeSet<>(treeSet);
        treeSet3.addAll(treeSet2);
        System.out.println(treeSet3);

        //
        TreeSet<Integer> treeSet4 = new TreeSet<>(treeSet);
        treeSet4.removeAll(treeSet2);
        System.out.println(treeSet4);


    }
}
