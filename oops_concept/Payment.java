// 1. Define the Payment interface
interface Payment {
    void pay(double amount);
}

// 2. Implement the interface for UPI payments
class UPIPayment implements Payment {
    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " via UPI (" + upiId + ").");
    }
}

// 3. Implement the interface for Card payments
class CardPayment implements Payment {
    private String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        // Mask the card number for basic display formatting
        String maskedCard = "XXXX-XXXX-XXXX-" + cardNumber.substring(cardNumber.length() - 4);
        System.out.println("Paid ₹" + amount + " using Card (" + maskedCard + ").");
    }
}

// 4. Main class to test the implementations
public class OnlinePaymentDemo {
    public static void main(String[] args) {
        // Using interface reference for polymorphism
        Payment upi = new UPIPayment("user@okaxis");
        upi.pay(1500.50);

        Payment card = new CardPayment("1234567812349876");
        card.pay(3200.00);
    }
}
