package encapsulation.pkg;

public class EncapsulatnDet extends Encapsulatn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EncapsulatnDet st = new EncapsulatnDet();
		st.setUserName("Binu");
		st.setPassword("123456");
		
		System.out.println("UserName = "+(st.getUserName()));
		System.out.println("Password = "+(st.getPassword()));
	}

	}


