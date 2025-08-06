package com;

import java.util.Scanner;

public class StudentInputData {
	
	public static Student addingStudent(Scanner scanner) {
		
		 System.out.print("Enter ID: ");
         int id = scanner.nextInt();
         scanner.nextLine();

         System.out.print("Enter Name: ");
         String name = scanner.nextLine();

         System.out.print("Enter Age: ");
         int age = scanner.nextInt();

         System.out.print("Enter number of subjects: ");
         int n = scanner.nextInt();
         float[] marks = new float[n];
         for (int i = 0; i < n; i++) {
             System.out.print("Enter mark for subject " + (i + 1) + ": ");
             marks[i] = scanner.nextFloat();
         }

         return new Student(id, name, age, marks);
		
	}
	
	public static Student UpdatedStudentInfo(Scanner scanner, int id) {
		scanner.nextLine();
		System.out.print("Enter New Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter New Age: ");
        int age = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int n = scanner.nextInt();

        float[] marks = new float[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter mark for subject " + (i + 1) + ": ");
            marks[i] = scanner.nextFloat();
        }

        return new Student(id, name, age, marks);
    }
}
