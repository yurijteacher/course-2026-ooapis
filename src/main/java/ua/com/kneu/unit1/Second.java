package ua.com.kneu.unit1;

public class Second {

    static void main() {

        System.out.println(First.add(5, 10));

        String text = "Hello World";
        System.out.println(text + " " + text.hashCode());
        text +="!";
        System.out.println(text + " " + text.hashCode());

        StringBuilder sb = new StringBuilder("Hello World");
        System.out.println(sb + " " + sb.hashCode());
        sb.append("!");
        System.out.println(sb + " " + sb.hashCode());

        StringBuffer sb1 = new StringBuffer("Hello World");
        System.out.println(sb1 + " " + sb1.hashCode());

    }

}
