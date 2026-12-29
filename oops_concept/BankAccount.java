class BankAccount {
    // Instance variables
    private String accountHolderName;
    private double balance;

    // Parameterized constructor to initialize values
    public BankAccount(String accountHolderName, double balance) {
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Method to display account details
    public void displayAccountDetails() {
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account Balance: ₹" + balance);
    }

    // Main method to test the class
    public static void main(String[] args) {
        
        BankAccount account1 = new BankAccount("Aarav Sharma", 15000.50);     // Creating an object and initializing it via the constructor

        // Displaying the details
        account1.displayAccountDetails();
    }
}
