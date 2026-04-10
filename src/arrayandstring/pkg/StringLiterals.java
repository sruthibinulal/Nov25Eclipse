package arrayandstring.pkg;

public class StringLiterals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//String literals
		
		String name= "Amjith";
		String name1= "Amjith";
		
		System.out.println("Name : "+name+"\nName 1 : "+name1);
		System.out.println(name==name1);
		
		//String using new keyword
		
		String newname = new String("Amjith");
		System.out.println(name==newname);
		
		//String immutable
		
		name = name+"k";  //+ operator overload
		System.out.println("\n"+name);
		
		name1.concat("k");        // concat wont make any change
		System.out.println("\n"+name1);
		
		String newdata = name1.concat("k");
		System.out.println("\nName : "+newdata);
		
		// String mutable
		//  String buffer and String builder
		
		StringBuffer firstname = new StringBuffer ("Athul");
		StringBuilder lastname = new StringBuilder("Thomas");
		
		firstname.append(lastname);
		System.out.println(firstname);
		
		firstname.append("  P");
		System.out.println("Fullname: "+firstname);
		

	}

}
