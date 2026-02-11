package com.src;

  import java.util.ArrayList;

	public class StudentManager {

	    private ArrayList<Student> students = new ArrayList<>();

	    public void addStudent(Student student) {
	        students.add(student);
	        System.out.println("Student added successfully!");
	    }

	    public void viewStudents() {
	        if (students.isEmpty()) {
	            System.out.println("No students found.");
	            return;
	        }

	        System.out.println("\nID        Name                 Age   Grade    Contact");
	        System.out.println("------------------------------------------------------------");
	        for (Student s : students) {
	            System.out.println(s);
	        }
	    }

	    public Student searchById(String id) {
	        for (Student s : students) {
	            if (s.getStudentId().equalsIgnoreCase(id))
	                return s;
	        }
	        return null;
	    }

	    public void deleteStudent(String id) {
	        Student s = searchById(id);
	        if (s != null) {
	            students.remove(s);
	            System.out.println("Student deleted successfully.");
	        } else {
	            System.out.println("Student not found.");
	        }
	    }

	    public void updateStudent(String id, int age, double grade, String contact) {
	        Student s = searchById(id);
	        if (s != null) {
	            s.setAge(age);
	            s.setGrade(grade);
	            s.setContact(contact);
	            System.out.println("Student updated successfully.");
	        } else {
	            System.out.println("Student not found.");
	        }
	    }
	}



