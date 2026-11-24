package Zad12;

public class OrderService {
    private PaymentMethod paymentMethod;

    public OrderService(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void checkout(double amount) {
        System.out.println("Przetwarzanie");
        paymentMethod.pay(amount);
    }
}
