package classroom.pkg;


public class ClassWork27School_Department {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("    Admission");
		System.out.println("-------------------------------------");
		System.out.println("Schools  :");
		System.out.println("\n1.SCHOOL OF  COMPUTER SCIENCE "+"\n"+"\n  Departments :"+"\n"+"\n  a)Department of Informatics  "+"\n"+"\n  b)Department of Machine Learning");
		System.out.println("\n2.SCHOOL OF BUSINESS"+"\n"+"\n  Departments :"+"\n"+"\n  a)Department of Commerce"+"\n"+"\n  b)Department of Purchasing");
		System.out.println("\n3.SCHOOL OF ENGINEERING"+"\n"+"\n  Departments :"+"\n"+"\n  a)Department of Mechanical Engineering"+"\n"+"\n  b)Mechatronics Engineering");
		System.out.println("==========================================");
		
		String School = "School of Engineeri";
		String Depart = "Department of Mechatroni";
		
		switch(School) {
		case "School of Computer Science":System.out.println("\n"+"\nYou Selected School of Computer Science");
		  	switch (Depart) {
		  	case "Department of Informatics" : System.out.println("\nDepartment of Informatics");
		  	break;
		  	case "Department of Machine Learning" : System.out.println("\nDepartment of Machine Learning");
		  	break;
		  	default: System.out.println("\nInvalid Department");
		  	}
		
		  	break;
		case "School of Business":  System.out.println("\n"+"\nYou Selected School of Business");
	  	switch (Depart) {
	  	    	case "Department of Commerce" : System.out.println("\nDepartment of Commerce");
	  	    	break;
	  	    	case "Department of Purchasing" : System.out.println("\nDepartment of Purchasing");
	  	    	break;
	  	    	default: System.out.println("\nInvalid Department");	
		  	}
		
	  		break;
		case "School of Engineering": System.out.println("\n"+"\nYou Selected School of Engineering");
	  		switch (Depart) {
	  		case "Department of Mechanical Engineering" : System.out.println("\nDepartment of Mechanical Engineering");
	  		break;
	  		case "Department of Mechatronics" : System.out.println("\nDepartment of Mechatronics");
	  		break;
	  		default: System.out.println("\nInvalid Department");
		}
		break;
		default: System.out.println("\n Invalid School option");
		
	}
	
}
}
