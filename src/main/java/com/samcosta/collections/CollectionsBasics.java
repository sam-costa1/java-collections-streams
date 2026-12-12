package com.samcosta.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsBasics {

    public static void run(List<Student> students) {
        arrayListDemo(students);
        hashSetDemo(students);
        hashMapDemo(students);
        hashtableDemo();
    }

    private static void arrayListDemo(List<Student> students) {
        System.out.println("--- ArrayList ---");
        List<String> names = new ArrayList<>();
        for (Student student : students) {
            names.add(student.getName());
        }
        System.out.println("Names (duplicates allowed, insertion order kept): " + names);
        System.out.println("Size: " + names.size());
        System.out.println("Element at index 2: " + names.get(2));
        System.out.println("Contains 'Maria'? " + names.contains("Maria"));
        System.out.println("First index of 'Sam': " + names.indexOf("Sam"));

        names.remove("Leo");
        System.out.println("After removing 'Leo': " + names);
    }

    private static void hashSetDemo(List<Student> students) {
        System.out.println("--- HashSet ---");
        Set<String> subjects = new HashSet<>();
        for (Student student : students) {
            subjects.add(student.getSubject());
        }
        System.out.println("Unique subjects (no duplicates, no order): " + subjects);
        System.out.println("Adding 'Math' again returns: " + subjects.add("Math"));

        System.out.print("Iterating with Iterator: ");
        Iterator<String> iterator = subjects.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
    }

    private static void hashMapDemo(List<Student> students) {
        System.out.println("--- HashMap ---");
        Map<String, Integer> totalScoreByStudent = new HashMap<>();
        for (Student student : students) {
            int current = totalScoreByStudent.getOrDefault(student.getName(), 0);
            totalScoreByStudent.put(student.getName(), current + student.getScore());
        }

        for (Map.Entry<String, Integer> entry : totalScoreByStudent.entrySet()) {
            System.out.println(entry.getKey() + " -> total " + entry.getValue());
        }
        System.out.println("Sam's total: " + totalScoreByStudent.get("Sam"));
        System.out.println("Has key 'Nina'? " + totalScoreByStudent.containsKey("Nina"));

        Map<String, String> hashMap = new HashMap<>();
        hashMap.put(null, "HashMap allows one null key");
        System.out.println(hashMap.get(null));
    }

    private static void hashtableDemo() {
        System.out.println("--- Hashtable ---");
        Map<Integer, String> rooms = new Hashtable<>();
        rooms.put(101, "Math");
        rooms.put(102, "Science");
        rooms.put(103, "History");
        System.out.println("Rooms (synchronized, no null keys or values): " + rooms);

        try {
            rooms.put(null, "Art");
        } catch (NullPointerException e) {
            System.out.println("Hashtable rejected a null key");
        }
    }
}
