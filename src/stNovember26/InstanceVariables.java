package stNovember26;

public class InstanceVariables {
		String name;
		int age;
	static String course ="Software testing";
public static void main(String args[]) {
	InstanceVariables stud1 = new InstanceVariables();
	System.out.println("Name   :"+(stud1.name = "Sruthi"));
	System.out.println("Age  :"+(stud1.age = 24));
	System.out.println("Course  :"+course);
	
	InstanceVariables stud2 = new InstanceVariables();
	System.out.println("Name   :"+(stud2.name = "Divya"));
	System.out.println("Age  :"+(stud2.age = 25));
	System.out.println("Course  :"+course);
	
	InstanceVariables stud3 = new InstanceVariables();
	System.out.println("Name   :"+(stud3.name = "Amjith"));
	System.out.println("Age  :"+(stud3.age = 21));
	System.out.println("Course  :"+(course = "Software Developer"));
	
	InstanceVariables stud4 = new InstanceVariables();
	System.out.println("Name   :"+(stud4.name = "Shakeeb"));
	System.out.println("Age  :"+(stud4.age = 23));
	System.out.println("Course  :"+course);
}
}
