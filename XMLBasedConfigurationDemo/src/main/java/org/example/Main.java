package org.example;

import org.springframework.context.support.ClassPathXmlApplicationContext;


public class Main {
    public static void main(String[] args) {
//        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        OrderService order = context.getBean(OrderService.class);
//        order.placeOrder();

//        ApplicationContext context = new ClassPathXmlApplicationContext("beans1.xml");
        // Get bean by class
//        OrderService order = context.getBean(OrderService.class);

//        Get Bean by bean id/name
//        OrderService order = (OrderService) context.getBean("orderService1");
//        order.placeOrder();

//        Fetch bean by name
//        OrderService order = (OrderService) context.getBean("order3");
//        order.placeOrder();

        // Get bean by Id and type
//        OrderService order =
//                context.getBean("orderService", OrderService.class);
//        order.placeOrder();

//        PaymentService payment =
//                context.getBean("paymentService", PaymentService.class);



        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("appConfig.xml");

        UserService user = (UserService) context.getBean("userService");
//        System.out.println(user.getUsers());
        context.close();
    }
}