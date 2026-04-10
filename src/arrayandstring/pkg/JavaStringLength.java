package arrayandstring.pkg;

public class JavaStringLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//String length
		
		String s= "Sruthi";
		System.out.println(s.length());
		
		//String CharAt
		
		String T = "Testing";
		System.out.println(T.charAt(5));
		
		//String CompareTo
		
		String S1="Varun";
		String S2="Divya";
		String S3="Ziya";
		String S4 = "Ziya";
		
		System.out.println(S1.compareTo(S2));
		System.out.println(S2.compareTo(S3));
		System.out.println(S3.compareTo(S4));
		
		//String Concat
		
		String P= "SRUTHI";
		String Q = "BINULAL";
		System.out.println(P.concat(Q));
		
		//String Contains
		
		String x ="Good Morning Everyone";
		System.out.println(x.contains("Good"));
		System.out.println(x.contains("Morning"));
		System.out.println(x.contains("All"));
		
		//String equals
		
		String S6 = new String ("Ziya");
	
		System.out.println(S6.equals(S3));
		
		//String equalsignorecase
		
		String S5="ZIYA";
		System.out.println(S4.equalsIgnoreCase(S5));
		
		//toLowercase
		System.out.println(S5.toLowerCase());
		
		//toUppercase
		System.out.println(S3.toUpperCase());
		
		//getbytes
		
		String xy= "ABCDEFG";
		byte b[]=xy.getBytes();
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
			
			//startswith
			
			System.out.println(x.startsWith("Good"));
			System.out.println(x.startsWith("Everyone"));
			
			//endswith
			
			System.out.println(x.endsWith("Everyone"));
			System.out.println(x.endsWith("Good"));
			
			//substring
			
			System.out.println(xy.substring(3));
			
			//replace
			
			System.out.println(x.replace("o", "k"));
			
			//trim
			
			String new1= "Hello World          ";
			System.out.println(new1.trim()+"!");
		}
		
		
		
	}

}
