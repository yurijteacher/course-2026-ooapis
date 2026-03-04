package ua.com.kneu.unit8;

import java.util.Arrays;
import java.util.Random;

public class MyArrays {

    static void main() {

        int [] array = new int [3];
        array[0] = 1;
        array[1] = 2;
        array[2] = 3;

        System.out.println(Arrays.toString(array));

        array[0] = 0;
        System.out.println(Arrays.toString(array));

        int [] array2 = {1, 2, 3, 4};

        // for / while

        for (int i = 0; i < array2.length; i++) {
            System.out.println(array2[i]);;
        }


        // for
        int i  = 0;
        for (; i < array2.length; ) {
            System.out.println(array2[i]);
            i++;
        }
//
        // while
        i = 0;
        while (i < array2.length) {
            System.out.println(array2[i]);
            i++;
        }
//
        // do-while
        i= 0;
        do {
            System.out.println(array2[i]);
            i++;
        } while (i < array2.length);
//
//        //
        for (int el : array2) {
            System.out.println(el);
        }

//        Stream.of(array2).forEach(e-> System.out.println(e.toString()));


        int [][] arrays =  new int [3][3];
        for (int j = 0; j < arrays.length; j++) {
            for (int k = 0; k < arrays[j].length; k++) {
                arrays[j][k] = new Random().nextInt(101);
            }
        }

        for (int j = 0; j < arrays.length; j++) {
            System.out.println(Arrays.toString(arrays[j]));
        }


        for (int j = 0; j < arrays.length; j++) {
            for (int k = 0; k < arrays[j].length; k++) {
                System.out.print(arrays[j][k] + ",");
            }
            System.out.println();
        }

    }


}
