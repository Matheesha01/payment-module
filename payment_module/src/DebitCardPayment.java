
public class DebitCardPayment extends CardPayment implements Discount {
    public double availableBalance;
    private double discountedAmount;

    public DebitCardPayment(double amount, String currency, String cardNumber,
                            String cardHolderName, String expiryDate, double availableBalance) {
        super(amount, currency, cardNumber, cardHolderName, expiryDate);
        this.availableBalance = availableBalance;
        this.discountedAmount = amount;
    }

    @Override
    public void processPayment() {
        System.out.println("Debiting from account balance " + this.availableBalance +
                " for amount " + amount + " | Reference: " + getReference());
        System.out.println("Final payable amount after discount: " + finalAmount());
        checkSufficientBalance();
    }

    public void checkSufficientBalance() {
        System.out.println("Checking if balance covers amount");
    }


    @Override
    public double applyDiscount(double percent) {
        System.out.println("Applying " + percent + "% discount on debit card payment");
        double discount = amount * (percent / 100);
        discountedAmount = amount - discount;
        return discountedAmount;
    }

    @Override
    public double finalAmount() {
        return discountedAmount;
    }
}