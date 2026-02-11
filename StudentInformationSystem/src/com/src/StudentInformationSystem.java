package com.src;

  import java.util.Scanner;

	public class StudentInformationSystem {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        StudentManager manager = new StudentManager();

	        while (true) {
	            System.out.println("\n===== Student Information System =====");
	            System.out.println("1. Add Student");
	            System.out.println("2. View Students");
	            System.out.println("3. Search Student");
	            System.out.println("4. Update Student");
	            System.out.println("5. Delete Student");
	            System.out.println("6. Exit");
	            System.out.print("Choose option: ");

	            int choice = Integer.parseInt(sc.nextLine());

	            switch (choice) {

	                case 1:
	                    System.out.print("Enter ID: ");
	                    String id = sc.nextLine();

	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Enter Age: ");
	                    int age = ValidationUtils.getValidAge(sc);

	                    System.out.print("Enter Grade (0-100): ");
	                    double grade = ValidationUtils.getValidGrade(sc);

	                    System.out.print("Enter Contact: ");
	                    String contact = sc.nextLine();

	                    manager.addStudent(new Student(id, name, age, grade, contact));
	                    break;

	                case 2:
	                    manager.viewStudents();
	                    break;

	                case 3:
	                    System.out.print("Enter ID to search: ");
	                    Student s = manager.searchById(sc.nextLine());
	                    if (s != null)
	                        System.out.println(s);
	                    else
	                        System.out.println("Student not found.");
	                    break;

	                case 4:
	                    System.out.print("Enter ID to update: ");
	                    String updateId = sc.nextLine();

	                    System.out.print("Enter new Age: ");
	                    int newAge = ValidationUtils.getValidAge(sc);

	                    System.out.print("Enter new Grade: ");
	                    double newGrade = ValidationUtils.getValidGrade(sc);

	                    System.out.print("Enter new Contact: ");
	                    String newContact = sc.nextLine();

	                    manager.updateStudent(updateId, newAge, newGrade, newContact);
	                    break;

	                case 5:
	                    System.out.print("Enter ID to delete: ");
	                    manager.deleteStudent(sc.nextLine());
	                    break;

	                case 6:
	                    System.out.println("Exiting...");
	                    sc.close();
	                    return;

	                default:
	                    System.out.println("Invalid choice.");
	            }
	        }
	    }
	}



