package stNovember26;
public class StudentDetailsNew {
	public static void main(String args[]) {
		
		String name= "Alisha"; 					//non primitive data type,class
		byte age = 23;                      	//-127 to 128 
		String Dateofbirth = "21/05/2002";		//
		char Gender = 'F';						//0-9,A-Z,a-z,special characters
		String Address = "Kannur";		
		String EmailId = "alishahanan@gmail.com";
		long PhNo = 1234567890l;				//above 9 digits
		String Qualification = "MCA";
		float totalmarks = 82.57f;			//decimal
		char Grade = 'A';						// -2147483648 to 2147483647
		String Course = "CS";
		int Amount = 65000;
		short Instalment = 5000;			//-32768 to 32767
		boolean Joiningornot = true;
				
		System.out.println("Student Details");	
		System.out.println("==========================");
		System.out.println("Name  :"+name+"\nAge  :"+age+"\nDOB  :"+Dateofbirth);
		System.out.println("Gender  :"+Gender+"\nAddress  :"+Address+"\nEmail Id  :"+EmailId);
		System.out.println("Ph No  :"+PhNo+"\nQualification"+Qualification+"\nTotal Marks  :"+totalmarks);
		System.out.println("Grade  :"+Grade+"\nCourse  :"+Course+"\nAmount  :"+Amount);
		System.out.println("Amount  :"+Amount+"\nInstalment  :"+Instalment+"\nJoin or Not  :"+Joiningornot);
		
		
				
	}

}
