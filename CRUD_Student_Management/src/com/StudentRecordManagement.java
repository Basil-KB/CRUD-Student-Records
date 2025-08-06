package com;

import java.util.Scanner;

public class StudentRecordManagement {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
	        StudentManager manager = new StudentManager();
	        boolean running = true;
	        while (running) {
	            System.out.println("\n--- Student Record Management ---");
	            System.out.println("1. Add Student");
	            System.out.println("2. View All Students");
	            System.out.println("3. Update Student");
	            System.out.println("4. Delete Student");
	            System.out.println("5. Exit");
	            System.out.print("Enter your choice: ");

	            int choice = scanner.nextInt();
	            scanner.nextLine(); 
	            switch (choice) {
                case 1:
                	manager.addStudent(StudentInputData.addingStudent(scanner));
                	break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                	System.out.print("Enter ID of student for Update: ");
                    int updateId = scanner.nextInt();
                    manager.updateStudent(StudentInputData.UpdatedStudentInfo(scanner, updateId));
                    break;

                case 4:
                    System.out.print("Enter ID of student to delete: ");
                    int deleteId = scanner.nextInt();
                    manager.deleteStudent(deleteId);
                    break;

                case 5:
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
	            }
	        }
	        scanner.close();   
	}

}
