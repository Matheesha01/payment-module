
import java.util.ArrayList;
import java.util.List;

public class PaymentTest {
    public static void main(String[] args) {

        CashOnDelivery cashOnDelivery = new CashOnDelivery(5000, "LKR", "No. 45, Dambulla Road, Kurunegala");
        BankTransfer bankTransfer = new BankTransfer(10000, "LKR", "Commercial Bank", "123456789", "REF123");
        CreditCardPayment creditCardPayment = new CreditCardPayment(15000, "LKR", "4111 1111 1111 1111", "Sahan Matheesha", "12/27", 50000);
        DebitCardPayment debitCardPayment = new DebitCardPayment(8500, "LKR", "5555 5555 5555 4444", "Sahan Matheesha", "11/25", 10000);


        creditCardPayment.applyDiscount(10);
        debitCardPayment.applyDiscount(5);


        System.out.println("=== Demonstrating Payable Interface Polymorphism ===");
        List<Payable> payableItems = new ArrayList<>();
        payableItems.add(cashOnDelivery);
        payableItems.add(bankTransfer);
        payableItems.add(creditCardPayment);
        payableItems.add(debitCardPayment);

        for (Payable payable : payableItems) {
            System.out.println("\nProcessing Payable item:");
            System.out.println("Reference: " + payable.getReference());
            System.out.println("Validation result: " + payable.validate());
        }


        System.out.println("\n\n=== Demonstrating Payment Class Inheritance ===");
        List<Payment> payments = new ArrayList<>();
        payments.add(cashOnDelivery);
        payments.add(bankTransfer);
        payments.add(creditCardPayment);
        payments.add(debitCardPayment);

        for (Payment p : payments) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("Payment Type: " + p.getClass().getSimpleName());
            System.out.println("Status: " + p.getStatus());
            p.processPayment();
            p.generateReceipt();
        }


        System.out.println("\n\n=== Demonstrating Discount Interface (Multiple Inheritance) ===");
        List<Discount> discountablePayments = new ArrayList<>();
        discountablePayments.add(creditCardPayment);
        discountablePayments.add(debitCardPayment);

        for (Discount discount : discountablePayments) {
            System.out.println("\nDiscountable Payment:");
            System.out.println("Original Amount: " +
                    ((Payment) discount).getAmount());
            System.out.println("Final Amount after discount: " + discount.finalAmount());
        }


        System.out.println("\n\n=== Type Checking ===");
        System.out.println("Is CreditCardPayment a Discount? " + (creditCardPayment instanceof Discount));
        System.out.println("Is DebitCardPayment a Discount? " + (debitCardPayment instanceof Discount));
        System.out.println("Is CashOnDelivery a Discount? " + (cashOnDelivery instanceof Discount));
        System.out.println("Is BankTransfer a Discount? " + (bankTransfer instanceof Discount));
    }
}