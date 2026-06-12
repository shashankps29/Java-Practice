package paymentimpl;

public class CardPayment implements Payment {

    @Override
    public String pay(Long amount) {
        return "Paid " + amount + " via CARD";
    }
}
