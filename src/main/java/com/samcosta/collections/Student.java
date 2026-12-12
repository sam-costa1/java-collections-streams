package com.samcosta.collections;

public class Student {

    private final String name;
    private final String subject;
    private final int score;

    public Student(String name, String subject, int score) {
        this.name = name;
        this.subject = subject;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public String getSubject() {
        return subject;
    }

    public int getScore() {
        return score;
    }

    @Override
    public String toString() {
        return name + " (" + subject + ": " + score + ")";
    }
}
