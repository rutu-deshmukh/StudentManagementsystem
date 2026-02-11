package com.src;

 public class Student {

	    private String studentId;
	    private String name;
	    private int age;
	    private double grade;
	    private String contact;

	    public Student(String studentId, String name, int age, double grade, String contact) {
	        this.studentId = studentId;
	        this.name = name;
	        setAge(age);
	        setGrade(grade);
	        this.contact = contact;
	    }

	    // Getters
	    public String getStudentId() { return studentId; }
	    public String getName() { return name; }
	    public int getAge() { return age; }
	    public double getGrade() { return grade; }
	    public String getContact() { return contact; }

	    // Setters with validation
	    public void setAge(int age) {
	        if (age > 0)
	            this.age = age;
	        else
	            System.out.println("Invalid age! Must be positive.");
	    }

	    public void setGrade(double grade) {
	        if (grade >= 0 && grade <= 100)
	            this.grade = grade;
	        else
	            System.out.println("Invalid grade! Must be between 0-100.");
	    }

	    public void setContact(String contact) {
	        this.contact = contact;
	    }

	    @Override
	    public String toString() {
	        return String.format("%-10s %-20s %-5d %-8.2f %-15s",
	                studentId, name, age, grade, contact);
	    }
	}



