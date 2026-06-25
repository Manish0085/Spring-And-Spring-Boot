package org.example;


import org.example.payment.CardPayment;
import org.example.payment.PaymentService;
import org.example.payment.UpiPayment;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.annotation.Order;


//@ComponentScan("pkg name need to be scanned")
@ComponentScan
@Configuration
public class AppConfig {

    @Bean
    public User createUser() {
        return new User("Manish", 21);
    }



    @Bean
    public CardPayment createCardPayment() {
        return new CardPayment();
    }

    @Bean
    @Primary
    public UpiPayment createUpiPayment() {
        return new UpiPayment();
    }


    @Bean
    public OrderService createOrderService(PaymentService payment) {
        return new OrderService();
    }
}
