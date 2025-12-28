package com.university.models;

public abstract class Human {
    protected String name;
    protected int age;
    protected boolean IsMarried;

    public Human(String name, int age, boolean isMarried) {
        this.name = name;
        this.age = age;
        this.IsMarried = isMarried;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isMarried() {
        return this.IsMarried;
    }

    public void setMarried(boolean married) {
        this.IsMarried = married;
    }

    public void eat() {
        System.out.println(this.name + " is eating lunch.");
    }

    public abstract void introduce();
}