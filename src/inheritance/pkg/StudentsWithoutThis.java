package inheritance.pkg;

public class StudentsWithoutThis {
	String name;
	int age;
	
	public StudentsWithoutThis(String name,int age) {
		name = name;
		age=age;
		
	}
	
	public void display() {
		System.out.println("Name : "+name+"\nAge : "+age);
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentsWithoutThis ob = new StudentsWithoutThis("Anu",25);
		
     ob.display();
	}

}
