public interface PaymentProcessor {
    boolean processPayment(double amount);
    String getPaymentMethodName();
}
