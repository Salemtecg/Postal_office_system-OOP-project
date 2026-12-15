public class BankAccount {

    private double balance;

    public BankAccount(double balance) {
        if (balance < 0) {

            throw new IllegalArgumentException("Balance cannot be negative");
        } 
            this.balance = balance;
       
    }

    public double getBalance() {
        return balance;
    }

    public boolean withdraw(double amount) {
        if (amount < 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean deposit(double amount) {
        if (amount < 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    @Override
    public String toString() {
        return "Bank account balance = " + balance;
    }
}

