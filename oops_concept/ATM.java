// Abstract class defining the blueprint for an ATM
abstract class ATM {
    protected double balance;

    public ATM(double initialBalance) {
        this.balance = initialBalance;
    }

    // Abstract methods (no implementation here)
    public abstract void withdraw(double amount);
    public abstract void checkBalance();
}

// Concrete class providing the actual implementation
class BankATM extends ATM {

    public BankATM(double initialBalance) {
        super(initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance! Withdrawal failed.");
        } else {
            balance -= amount;
            System.out.println("Successfully withdrew: ₹" + amount);
        }
    }

    @Override
    public void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }
}

// Main class to test the ATM system
public class ATMSystem {
    public static void main(String[] args) {
        // Using an ATM reference pointing to a BankATM object (Polymorphism + Abstraction)
        ATM myATM = new BankATM(5000.0);

        myATM.checkBalance();
        myATM.withdraw(1500.0);
        myATM.checkBalance();
        myATM.withdraw(4000.0); // Attempts to withdraw more than available
    }
}
