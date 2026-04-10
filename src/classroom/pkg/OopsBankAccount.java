package classroom.pkg;

abstract class BankAccount {
    double balance = 0;

    // Abstract methods
    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}
class SavingsAccount extends BankAccount {

    void deposit(double amount) {
        balance += amount;
        System.out.println("Savings Account Deposit: " + amount);
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Savings Account Withdraw: " + amount);
        } else {
            System.out.println("Insufficient balance in Savings Account");
        }
    }
}
class CurrentAccount extends BankAccount {

    void deposit(double amount) {
        balance += amount;
        System.out.println("Current Account Deposit: " + amount);
    }

    void withdraw(double amount) {
        balance -= amount; // allow overdraft
        System.out.println("Current Account Withdraw: " + amount);
    }
}
public class OopsBankAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 BankAccount acc;

	        // Savings Account
	        acc = new SavingsAccount();
	        acc.deposit(8000);
	        acc.withdraw(2000);

	        System.out.println("Balance: " + acc.balance);

	        System.out.println();

	        // Current Account
	        acc = new CurrentAccount();
	        acc.deposit(6000);
	        acc.withdraw(4000);

	        System.out.println("Balance: " + acc.balance);
	}

}
