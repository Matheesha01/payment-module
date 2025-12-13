public class CashOnDelivery extends Payment {

    public String deliveryAddress;

    @Override
    public void processPayment(){

        System.out.println("Cash will be collected at delivery address:"+this.deliveryAddress);

    }

    public CashOnDelivery(double amount, String currency, String deliveryAddress) {
        super(amount, currency);
        this.deliveryAddress = deliveryAddress;
    }

    @Override
    public boolean validate() {
        return false;
    }

}
