package org.example;

import org.example.payment.PaymentService;

//@Component
public class OrderService {

    private final PaymentService payment;
//    private PaymentService payment;

    public OrderService(PaymentService payment) {
        this.payment = payment;
        System.out.println("Order Service Created");
    }


//    public void setPayment(PaymentService payment) {
//        this.payment = payment;
//        System.out.println("Setter is called");
//    }

    public void placeOrder() {
        payment.pay();
        System.out.println("Order Placed");
    }
}
