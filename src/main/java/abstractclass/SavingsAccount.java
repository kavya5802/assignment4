package abstractclass;

public class SavingsAccount extends Account {
	SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    public double calculateInterest() {
        return balance * 0.04;
    }
}


