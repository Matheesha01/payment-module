public class Payment implements Payable{




    public double amount;
    public String currency;
    public String status;
    public String referenceId;



    public Payment(double amount, String currency) {
        this.amount = amount;
        this.currency = currency;
        this.status = "PENDING";
        this.referenceId = "0001";
    }

    public void processPayment() {}

    public void generateReceipt() {
        System.out.println("Receipt for amount " + amount + " " + currency);
    }

    public void markAsCompleted() {
        this.status = "COMPLETED";
        System.out.println("Payment marked as COMPLETED.");
    }

    @Override
    public boolean validate() {
        return false;
    }

    @Override
    public String getReference() {
        return "";
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }
}
