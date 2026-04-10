package classroom.pkg;

public class ClassWork_35_Amstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		for (int i = 1; i <= 500; i++) {
            int Num = i;
            int sum = 0;
            int digit;

            while (Num > 0) {
                digit = Num % 10;   // Get last digit
                sum += digit * digit * digit;  // Cube of digit
                Num /= 10;          // Remove last digit
            }

            if (sum == i) {
                System.out.println(i);
            }
        }
				
			
		}

	}


