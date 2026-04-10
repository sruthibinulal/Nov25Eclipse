package classroom.pkg;

class Student1 {
    String name;
    int roll_no;
    String phoneNumber;
    String address;
}
public class OopsStudentPrint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student1 s1 = new Student1();
        s1.name = "Ananthu";
        s1.roll_no = 1;
        s1.phoneNumber = "9876543210";
        s1.address = "Calicut";

        // Second student (John)
        Student1 s2 = new Student1();
        s2.name = "Varun";
        s2.roll_no = 2;
        s2.phoneNumber = "9123456780";
        s2.address = "Calicut";

        // Print details
        System.out.println("Student 1 Details:");
        System.out.println("Name: " + s1.name);
        System.out.println("Roll No: " + s1.roll_no);
        System.out.println("Phone: " + s1.phoneNumber);
        System.out.println("Address: " + s1.address);

        System.out.println();

        System.out.println("Student 2 Details:");
        System.out.println("Name: " + s2.name);
        System.out.println("Roll No: " + s2.roll_no);
        System.out.println("Phone: " + s2.phoneNumber);
        System.out.println("Address: " + s2.address);
        
	}

}
