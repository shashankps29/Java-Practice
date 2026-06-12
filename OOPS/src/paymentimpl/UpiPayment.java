package paymentimpl;

public class UpiPayment implements Payment {

    @Override
    public String pay(Long amount) {
        try{
            System.out.println("Pay Amount" + amount);
            return "Paid " + amount + " via UPI";
        }
        catch (Exception e){
            System.out.println("Exception Occurs" + e.getMessage());
            return "payment Failed";
        }
    }
}
