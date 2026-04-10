package classroom.pkg;

public class ClassWork_36_MutiplicatnTabl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 24;     
		 int j=10;
		 for(int i=1;i<=j;i++) {
			 int mul= num*i;
			 System.out.println(i+"*"+num+"="+mul);
		 }
		
		 System.out.println();
		 int l = 29;
		 int limit1=10;
		 int m=1;
		 while(m<=limit1) {			 
			 int mul3= m*l;		
			 System.out.println(m+"*"+l+"="+mul3);
			 m++;
		 }			 
		       {
				 System.out.println();
				 int x=1,y=50,limit=10;
				 do {
					 int mul=x*y;
					 System.out.println(x+"*"+y+"="+mul);
					 x++;	 
			 	 }
				 while(x<=limit);
					 }
	}}
