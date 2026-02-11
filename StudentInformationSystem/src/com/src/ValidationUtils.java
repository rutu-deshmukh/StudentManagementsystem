package com.src;

  import java.util.Scanner;

	public class ValidationUtils {

	    public static int getValidAge(Scanner sc) {
	        int age;
	        while (true) {
	            try {
	                age = Integer.parseInt(sc.nextLine());
	                if (age > 0) return age;
	                else System.out.print("Age must be positive. Enter again: ");
	            } catch (NumberFormatException e) {
	                System.out.print("Invalid input. Enter numeric age: ");
	            }
	        }
	    }

	    public static double getValidGrade(Scanner sc) {
	        double grade;
	        while (true) {
	            try {
	                grade = Double.parseDouble(sc.nextLine());
	                if (grade >= 0 && grade <= 100) return grade;
	                else System.out.print("Grade must be 0-100. Enter again: ");
	            } catch (NumberFormatException e) {
	                System.out.print("Invalid input. Enter numeric grade: ");
	            }
	        }
	    }
	}



