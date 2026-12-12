package com.samcosta.collections;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsBasics {

    public static void run(List<Student> students) {
        long passing = students.stream()
                .filter(s -> s.getScore() >= 70)
                .count();
        System.out.println("filter + count, students scoring 70+: " + passing);

        List<String> upperNames = students.stream()
                .map(Student::getName)
                .distinct()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("map + distinct + collect, names in upper case: " + upperNames);

        List<String> mathRanking = students.stream()
                .filter(s -> s.getSubject().equals("Math"))
                .sorted(Comparator.comparingInt(Student::getScore).reversed())
                .map(s -> s.getName() + "=" + s.getScore())
                .collect(Collectors.toList());
        System.out.println("filter + sorted, Math ranking: " + mathRanking);

        List<Student> topThree = students.stream()
                .sorted(Comparator.comparingInt(Student::getScore).reversed())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("sorted + limit, top 3 scores: " + topThree);

        boolean anyPerfect = students.stream().anyMatch(s -> s.getScore() == 100);
        boolean allPassed = students.stream().allMatch(s -> s.getScore() >= 50);
        boolean noneZero = students.stream().noneMatch(s -> s.getScore() == 0);
        System.out.println("anyMatch score 100: " + anyPerfect);
        System.out.println("allMatch score >= 50: " + allPassed);
        System.out.println("noneMatch score 0: " + noneZero);

        double average = students.stream()
                .mapToInt(Student::getScore)
                .average()
                .orElse(0);
        System.out.printf("Average score: %.2f%n", average);

        Map<String, Double> averageBySubject = students.stream()
                .collect(Collectors.groupingBy(Student::getSubject, Collectors.averagingInt(Student::getScore)));
        System.out.println("groupingBy, average per subject: " + averageBySubject);

        List<String> namesStartingWithS = Stream.of("Sam", "Maria", "Steve", "Leo", "Sara")
                .filter(name -> name.startsWith("S"))
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Stream.of + filter + sorted, names starting with S: " + namesStartingWithS);
    }
}
