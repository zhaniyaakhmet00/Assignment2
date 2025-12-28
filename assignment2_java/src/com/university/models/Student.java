package com.university.models;

import com.university.interfaces.IStudyable;

public final class Student extends Human implements IStudyable {
    private String uniName;
    private float gpa;
    private final String studentId;

    public Student(String name, int age, boolean isMarried, String uniName, float gpa, String studentId) {
        super(name, age, isMarried);
        this.uniName = uniName;
        this.gpa = gpa;
        this.studentId = studentId;
    }

    public String getUniName() {
        return this.uniName;
    }

    public void setUniName(String uniName) {
        this.uniName = uniName;
    }

    public float getGpa() {
        return this.gpa;
    }

    public void setGpa(float gpa) {
        this.gpa = gpa;
    }

    @Override
    public void introduce() {
        System.out.println("Hi I am a Student at " + this.uniName + ", my GPA is " + this.gpa + " (ID: " + this.studentId + ")");
    }

    @Override
    public void attendLecture() {
        System.out.println(this.name + " is listening to the professor.");
    }

    @Override
    public void submitAssignment() {
        System.out.println(this.name + " has uploaded the homework.");
    }

    public final void checkTranscript() {
        System.out.println("Transcript for ID " + this.studentId + ": Current GPA " + this.gpa);
    }
}