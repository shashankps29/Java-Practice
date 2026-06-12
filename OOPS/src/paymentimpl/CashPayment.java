package paymentimpl;

public class CashPayment implements Payment {

  @Override
    public String pay(Long amount) {
        return "Paid " + amount + " via Cash";
    }
}
