package ua.com.kneu.unit8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MyList {

    static void main() {

        List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

        System.out.println(list.get(0));
        System.out.println(list);

//        list.add(10);
//        System.out.println(list);

        List<Integer> list2 = new ArrayList<>();
        list2.add(1);
        list2.add(2);
        list2.add(3);
        list2.set(0,4);

        System.out.println(list2);
        list2.remove(2);
        System.out.println(list2);

        list2.clear();
        System.out.println(list2);


        Student student1 = new Student();
        student1.setId(1L);
        student1.setFirstName("Vasya");
        student1.setLastName("Pypkin");
        student1.setAge(18);

        Student student2 = new Student(2L, "Ivan", "Saliv", 27);
        Student student3 = new Student(3L, "Ivanka", "Pypkina", 20);


        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);

        System.out.println(students);

        students.stream().forEach(System.out::println);

        for (Student student : students) {
            System.out.println(student);
        }

        List<Student> studentsSorted = students
                                               .stream()
                                               .sorted(Comparator.comparing(Student::getAge))
                                               .toList();

        System.out.println(studentsSorted);

        Student student = students.stream().max(Comparator.comparing(Student::getAge)).get();
        System.out.println(student);


        Student student4 = new Student(3L, "Ivanka", "Pypkina", 20);
        students.add(student4);

        System.out.println(students);


    }

}
