package abstractclass;

public class CurrentAccount extends Account {
	CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    public double calculateInterest() {
        return 0;
    }


}
