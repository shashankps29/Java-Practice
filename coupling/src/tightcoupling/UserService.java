package tightcoupling;

public class UserService {

    NotificationService not = new NotificationService(); //Tightly Coupled With Notificaton Services.

    public void notify(String message){
        not.send("Hellooooooo");

    }
}
