package ua.com.kneu.unit8;

import java.util.HashSet;
import java.util.Set;

public class MySet {


    static void main() {

        Set<Student> students = new HashSet<Student>();

        Student student1 = new Student();
        student1.setId(1L);
        student1.setFirstName("Vasya");
        student1.setLastName("Pypkin");
        student1.setAge(18);

        Student student2 = new Student(2L, "Ivan", "Saliv", 27);
        Student student3 = new Student(3L, "Ivanka", "Pypkina", 20);
        Student student4 = new Student(4L, "Ivanka", "Pypkina", 20);

        students.add(student1);
        students.add(student2);
        students.add(student3);
        students.add(student4);

        System.out.println(students);



    }


}
