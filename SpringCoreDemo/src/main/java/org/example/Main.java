package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        PaymentService payment = new PaymentService();
//        OrderService order = new OrderService(payment);
//        order.placeOrder();

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService orderBean = context.getBean(OrderService.class);
        orderBean.placeOrder();

//        PaymentService paymentBean = context.getBean(PaymentService.class);
//        paymentBean.placeOrder();

        User user = context.getBean(User.class);
        System.out.println(user.getName() + " " + user.getAge());
    }
}