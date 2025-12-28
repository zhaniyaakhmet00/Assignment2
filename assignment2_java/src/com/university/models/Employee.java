package com.university.models;

import com.university.interfaces.IStudyable;
import com.university.interfaces.IWorkable;

public class Employee extends Human implements IWorkable, IStudyable {
    private String job;
    private float salary;
    public static String company = "LG";

    public Employee(String name, int age, boolean isMarried, String job, float salary) {
        super(name, age, isMarried);
        this.job = job;
        this.salary = salary;
    }

    public String getJob() {
        return this.job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public float getSalary() {
        return this.salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    @Override
    public void introduce() {
        System.out.println("Hello I work as a " + this.job + " and my salary is $" + this.salary);
    }

    @Override
    public void startShift() {
        System.out.println(this.name + " clocked in at " + company + ".");
    }

    @Override
    public void endShift() {
        System.out.println(this.name + " clocked out.");
    }

    @Override
    public void attendLecture() {
        System.out.println(this.name + " is attending a corporate workshop.");
    }

    @Override
    public void submitAssignment() {
        System.out.println(this.name + " submitted the quarterly report.");
    }
}