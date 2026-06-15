package loosecoupling;

public class UserService {
    NotificationService notificationService;

    public UserService(NotificationService notificationService){
        this.notificationService = notificationService;
    }  // Constructor Injection

    public void notifyUser(String message){
        notificationService.send("Notification Hiiiiiiii");
    }

    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
}
