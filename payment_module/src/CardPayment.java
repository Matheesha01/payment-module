public class CardPayment extends Payment{

    public String cardNumber;
    public String cardHolderName ;
    public String expiryDate ;

    public CardPayment(double amount, String currency, String cardNumber, String cardHolderName, String expiryDate) {
        super(amount, currency);
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;
    }

    @Override
    public void processPayment(){
        System.out.println("Authorizing card payment for"+this.cardHolderName);
        validateCard();
    }

    @Override
    public boolean validate() {
        if (cardNumber == null || cardNumber.isEmpty()) {
            System.out.println("Validation failed: Invalid card number");
            return false;
        }


        else if (expiryDate == null || expiryDate.isEmpty()) {
            System.out.println("Validation failed: Invalid expiry date");
            return false;
        }


        else if (cardHolderName == null || cardHolderName.isEmpty()) {
            System.out.println("Validation failed: Invalid card holder name");
            return false;
        }


        else {
            System.out.println("Card validation passed!");
            return true;
        }
    }

    public void validateCard() {
        System.out.println("Validating card number format...");
    }

}
