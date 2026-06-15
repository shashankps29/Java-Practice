import loosecoupling.EmailService;
import loosecoupling.NotificationService;
import loosecoupling.UserService;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//
//        //Tight Coupling
//        UserService userService = new UserService();
//        userService.notify("Order Placed!");


        //Loose Coupling
        NotificationService email = new EmailService();
loosecoupling.UserService userService = new loosecoupling.UserService(email); //passing dependency through constructor
userService.notifyUser("Order Processed");


    }
}