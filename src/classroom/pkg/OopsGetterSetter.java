package classroom.pkg;

class Person {

    private String name;
    private int age;
    private String country;

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Getter methods
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }

    public String getCountry() {
        return country;
    }
}


public class OopsGetterSetter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Person p = new Person();

	        p.setName("Anu");
	        p.setAge(25);
	        p.setCountry("India");

	        System.out.println("Name: " + p.getName());
	        System.out.println("Age: " + p.getAge());
	        System.out.println("Country: " + p.getCountry());

	}

}
