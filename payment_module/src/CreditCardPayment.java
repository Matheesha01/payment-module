public class CreditCardPayment extends CardPayment implements Discount{

    public double creditLimit;
    private double discountedAmount;

    public CreditCardPayment(double amount, String currency, String cardNumber, String cardHolderName, String expiryDate, double creditLimit) {
        super(amount, currency, cardNumber, cardHolderName, expiryDate);
        this.creditLimit = creditLimit;
        this.discountedAmount = amount;
    }

    @Override
    public void processPayment() {
        System.out.println("Charging credit card with limit " + this.creditLimit +
                " for amount " + amount + " | Reference: " + getReference());
        System.out.println("Final payable amount after discount: " + finalAmount());
        applyInterest();
    }

    public void applyInterest(){
        System.out.println("Applying interest if payment is not settled by due date");
    }

    @Override
    public double applyDiscount(double percent) {
        System.out.println("Applying " + percent + "% discount on credit card payment");
        double discount = amount * (percent / 100);
        discountedAmount = amount - discount;
        return discountedAmount;
    }

    @Override
    public double finalAmount() {
        return discountedAmount;
    }
}
    