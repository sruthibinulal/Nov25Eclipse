package classroom.pkg;

class Student {
    String name;
    int roll_no;
}

public class OopsStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student s = new Student();

        s.name = "John";
        s.roll_no = 2;

        System.out.println("Name: " + s.name);
        System.out.println("Roll No: " + s.roll_no);
	}

}
