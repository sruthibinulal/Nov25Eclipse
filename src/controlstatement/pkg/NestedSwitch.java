package controlstatement.pkg;

public class NestedSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Admission");
		System.out.println("---------------------------");
		
		System.out.println("1. PG");
		System.out.println("\nDepartments:");
		System.out.println("\na) MCA \nb) MBA \nc) MSC");
		
		System.out.println("\n2. UG");
		System.out.println("\nDepartments:");
		System.out.println("\na) BCA \nb) BBA \nc) BSC");

		String qualification = "PG";
		String department = "bcom";
		
		switch(qualification) {
		
		case "PG" : System.out.println("\nQualified for PG");
		
			switch (department) {
			
			case "MBA": System.out.println("Admission for MBA");
			break;
			
			case "MCA": System.out.println("Admission for MCA");
			break;
			
			case "MSC": System.out.println("Admission for MSC");
			break;
			default : System.out.println("\nChoose valid option");
			
			}
		
		break;	
		case "UG" : System.out.println("\nQualified for UG");
		
			switch (department) {
			case "BBA": System.out.println("Admission for BBA");
			break;
			
			case "BCA": System.out.println("Admission for BCA");
			break;
			
			case "BSC": System.out.println("Admission for BSC");
			break;
			default : System.out.println("\ninvalid options");
		
		}
		
	}

	}
}
