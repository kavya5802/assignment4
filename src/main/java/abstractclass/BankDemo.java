package abstractclass;

public class BankDemo {

	public static void main(String[] args) {
		
		SavingsAccount sa = new SavingsAccount(126, 18000);
        sa.deposit(14056);
        System.out.println("Savings Account Interest: " + sa.calculateInterest());
 
        CurrentAccount ca = new CurrentAccount(134, 100670);
        ca.deposit(1000);
        System.out.println("Current Account Interest: " + ca.calculateInterest());
    }
}

	

