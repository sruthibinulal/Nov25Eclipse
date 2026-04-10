package inheritance.pkg;

public class StudentsWithThis {
	String name;
	int age;
	
	public StudentsWithThis(String name,int age) {
		this.name = name;
		this.age=age;
		
	}
	
	public void display() {
		System.out.println("Name : "+name+"\nAge : "+age);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StudentsWithThis st = new StudentsWithThis("Anu", 25);
		st.display();

	}

}
