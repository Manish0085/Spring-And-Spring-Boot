import notification.EmailService;
import notification.NotificationService;

public class OrderService {


//    Loosely coupled code

    /*
    Here Dependency injection is done not by Spring Or IOC by Manually as we made the order service loosely coupled
    DI:- Dependency injection says that Do not create own dependency but get your dependency from outside.
     */

    private NotificationService notification;

    public OrderService(NotificationService notification) {
        this.notification = notification;
    }


    public void placeOrder() {
        notification.sendNotification();
        System.out.println("Order Placed Successfully");
    }

    /*
    Here order service is responsible for handling the Order related Business Logic
    as well as Creation of Email Service Object. So Single Responsibility Principle(SRP)
    is also breaking here and the code is becoming loosely coupled.

    Also Order Service is creating its own dependency
     */

//    private EmailService email = new EmailService();
//
//    public void placeOrder() {
//        email.sendNotification();
//        System.out.println("Order Placed Successfully");
//    }
}
