package classroom.pkg;

class Bank_Account {
 
    private int account_Number;
    private double balance;

    public void setAccountNumber(int account_Number) {
        this.account_Number = account_Number;
    }

    public int getAccountNumber() {
        return account_Number;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    public double getBalance() {
        return balance;
    }
}
public class OopsClassWrkBankAC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Bank_Account acc = new Bank_Account();

	        acc.setAccountNumber(12345);
	        acc.setBalance(5000);

	        System.out.println("Account Number: " + acc.getAccountNumber());
	        System.out.println("Balance: " + acc.getBalance());

	}
}
