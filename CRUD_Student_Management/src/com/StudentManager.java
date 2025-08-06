package com;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {
	 private List<Student> studentList = new ArrayList<>();
	 
	// Add student
	    public void addStudent(Student student) {
	        studentList.add(student);
	        System.out.println("Student added successfully!");
	    }
	 // View all students
	    public void viewStudents() {
	        if (studentList.isEmpty()) {
	            System.out.println("No student records found.");
	        } else {
	            for (Student s : studentList) {
	                System.out.println(s);
	            }
	        }
	    }
	    // Find student by ID
	    public Student findStudentById(int id) {
	        for (Student s : studentList) {
	            if (s.getId() == id) return s;
	        }
	        return null;
	    }
	    // Update student
	    public void updateStudent(Student student) {
	        Student s = findStudentById(student.getId());
	        if (s != null) {
	            s.setName(student.getName());
	            s.setAge(student.getAge());
	            s.setMarks(student.getMarks());;
	            System.out.println("Student updated successfully!");
	        } else {
	            System.out.println("Student not found.");
	        }
	    }
	    
	    // delete Student
	    public void deleteStudent(int id) {
	        Student s = findStudentById(id);
	        if (s != null) {
	            studentList.remove(s);
	            System.out.println("Student deleted successfully.");
	        } else {
	            System.out.println("Student not found.");
	        }
	    }
}
