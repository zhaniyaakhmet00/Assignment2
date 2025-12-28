package com.university;

import com.university.interfaces.IWorkable;
import com.university.models.Employee;
import com.university.models.Human;
import com.university.models.Student;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Human person = new Employee("Zhaniya Akhmet", 18, false, "Intern", 0.0F);

        IWorkable worker = new Employee("Anel Smith", 22, true, "Software Engineer", 85000.5F);

        System.out.println("Enter Student details:");
        System.out.print("Enter Student Name: ");
        String stuName = scanner.nextLine();

        System.out.print("Enter University Name: ");
        String uniName = scanner.nextLine();

        System.out.print("Enter Age: ");
        int stuAge = scanner.nextInt();

        System.out.print("Is the student married? (true or false): ");
        boolean isMarried = scanner.nextBoolean();

        System.out.print("Enter GPA (e.g. 3.5): ");
        float stuGpa = scanner.nextFloat();

        Student student1 = new Student(stuName, stuAge, isMarried, uniName, stuGpa, "S2025");

        System.out.println();

        person.eat();
        person.introduce();

        System.out.println();
        worker.startShift();
        worker.endShift();

        System.out.println();
        student1.eat();
        student1.introduce();
        student1.attendLecture();
        student1.submitAssignment();
        student1.checkTranscript();

        scanner.close();
    }
}