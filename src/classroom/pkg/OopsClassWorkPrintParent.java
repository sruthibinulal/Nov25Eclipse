package classroom.pkg;

//Parent class
class Parent {
 void showParent() {
     System.out.println("This is parent class");
 }
}

//Child class
class Child extends Parent {
 void showChild() {
     System.out.println("This is child class");
 }
}

public class OopsClassWorkPrintParent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Object of Parent class
        Parent p = new Parent();

        // Object of Child class
        Child c = new Child();

        // 1 - method of parent class by object of parent class
        p.showParent();

        // 2 - method of child class by object of child class
        c.showChild();

        // 3 - method of parent class by object of child class
        c.showParent();
    }
}
	


