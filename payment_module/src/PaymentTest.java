import java.util.ArrayList;
import java.util.List;

public class PaymentTest {
    public static void main(String[] args) {

      CashOnDelivery cashOnDelivery = new CashOnDelivery(5000, "LKR", "No. 45, Dambulla Road, Kurunegala");
      BankTransfer bankTransfer = new BankTransfer(10000, "LKR", "Commercial Bank", "123456789", "REF123");
      CreditCardPayment creditCardPayment = new CreditCardPayment(15000, "LKR", "4111 1111 1111 1111", "Sahan Matheesha", "12/27", 50000);
      DebitCardPayment debitCardPayment = new DebitCardPayment(8500, "LKR", "5555 5555 5555 4444", "Sahan Matheesha", "11/25", 10000);

      List<Payment> payments = new ArrayList<>();
      payments.add(cashOnDelivery);
      payments.add(bankTransfer);
      payments.add(creditCardPayment);
      payments.add(debitCardPayment);

      for (Payment p : payments) {
        System.out.println("----------------------------------------------------");
        p.processPayment();
        p.generateReceipt();
      }

    }
}
