package com.revature;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("application.xml");
        PaymentProcessor paymentProcessor = context.getBean("paymentProcessor", PaymentProcessor.class);
        paymentProcessor.processCreditCardPayment();
        paymentProcessor.processPaypalPayment();

        ((ClassPathXmlApplicationContext) context).close();
    }
}
