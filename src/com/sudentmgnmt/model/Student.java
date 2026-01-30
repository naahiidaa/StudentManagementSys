package com.sudentmgnmt.model;

import java.util.Objects;

public class Student {
    private final int id;
    private String name;
    private int age;
    private String course;
    private int marks;

    public Student(int id, String name, int age, String course, int marks) {
        this.id = id;
        this.name = name;
        validateAge(age);
        this.age = age;
        this.course = course;
        validateMarks(marks);
        this.marks = marks;
    }

    private void validateMarks(int marks) {
        if (marks<0 || marks>=100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
            }
    }

    private void validateAge(int age) {
        if (age<=17 && age>=30) {
            throw  new IllegalArgumentException("Age must be between 17 and 30");
        }
    }

    public int getMarks() {
        return marks;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public void setMarks(int marks) {
        validateMarks(marks);
        this.marks = marks;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        validateAge(age);
        this.age = age;
    }


    public void setCourse(String course) {
        this.course = course;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return id == student.id;
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return id + ", " + name + ", " + age + ", " + course + ", " + marks;
    }

}