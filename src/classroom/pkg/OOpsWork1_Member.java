package classroom.pkg;


	// Parent class
	class Member {
	    String name;
	    int age;
	    String phoneNumber;
	    String address;
	    double salary;

	    // Constructor for Member
	    Member(String name, int age, String phoneNumber, String address, double salary) {
	        this.name = name;
	        this.age = age;
	        this.phoneNumber = phoneNumber;
	        this.address = address;
	        this.salary = salary;
	    }

	    void printSalary() {
	        System.out.println("Salary: " + salary);
	    }
	}

	// Child class Employee
	class Employee extends Member {
	    String specialization;

	    // Constructor for Employee
	    Employee(String name, int age, String phoneNumber, String address, double salary, String specialization) {
	        super(name, age, phoneNumber, address, salary);
	        this.specialization = specialization;
	    }
	}

	// Child class Manager
	class Manager extends Member {
	    String department;

	    // Constructor for Manager
	    Manager(String name, int age, String phoneNumber, String address, double salary, String department) {
	        super(name, age, phoneNumber, address, salary);
	        this.department = department;
	    }
	}

	public class OOpsWork1_Member {
		public static void main(String[] args) {
		// TODO Auto-generated method stub

			Employee emp = new Employee("Anu", 25, "9876543210", "Kochi", 30000, "Software Testing");
	        Manager mgr = new Manager("Rahul", 35, "9123456780", "Calicut", 60000, "IT");

	        // Employee details
	        System.out.println("Employee Details:");
	        System.out.println("Name: " + emp.name);
	        System.out.println("Age: " + emp.age);
	        System.out.println("Phone: " + emp.phoneNumber);
	        System.out.println("Address: " + emp.address);
	        System.out.println("Specialization: " + emp.specialization);
	        emp.printSalary();

	        System.out.println();

	        // Manager details
	        System.out.println("Manager Details:");
	        System.out.println("Name: " + mgr.name);
	        System.out.println("Age: " + mgr.age);
	        System.out.println("Phone: " + mgr.phoneNumber);
	        System.out.println("Address: " + mgr.address);
	        System.out.println("Department: " + mgr.department);
	        mgr.printSalary();
	    }
	}