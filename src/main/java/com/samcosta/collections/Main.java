package com.samcosta.collections;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Sam", "Math", 92));
        students.add(new Student("Sam", "Science", 85));
        students.add(new Student("Maria", "Math", 78));
        students.add(new Student("Maria", "History", 100));
        students.add(new Student("Leo", "Science", 64));
        students.add(new Student("Leo", "Math", 55));
        students.add(new Student("Nina", "History", 88));

        System.out.println("===== Student Grades Manager =====");
        System.out.println("Students: " + students);
        System.out.println();

        System.out.println("===== Collections =====");
        CollectionsBasics.run(students);
        System.out.println();

        System.out.println("===== Streams =====");
        StreamsBasics.run(students);
    }
}
