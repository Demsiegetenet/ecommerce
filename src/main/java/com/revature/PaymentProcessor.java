package com.revature;

public class PaymentProcessor {
    private CreditCardPayment creditCardPayment;
    private PaypalPayment paypalPayment;

    public PaymentProcessor() {
        this.creditCardPayment = new CreditCardPayment();
        this.paypalPayment = new PaypalPayment();
    }

    public void setCreditCardPayment(CreditCardPayment creditCardPayment) {
        this.creditCardPayment = creditCardPayment;
    }

    public void setPaypalPayment(PaypalPayment paypalPayment) {
        this.paypalPayment = paypalPayment;
    }

    public void processCreditCardPayment() {
        creditCardPayment.processPayment();
    }

    public void processPaypalPayment() {
        paypalPayment.processPayment();
    }
}
