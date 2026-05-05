package abstractclass;

public abstract class Account {

	  int accountNumber;
	    double balance;
	    Account(int accountNumber, double balance) {
	        this.accountNumber = accountNumber;
	        this.balance = balance;
	    }
	    public void deposit(double amount) {
	        balance = balance + amount;
	    }
	    public abstract double calculateInterest();
	}

