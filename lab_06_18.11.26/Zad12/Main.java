package Zad12;

public class Main {
    static void main(String[] args) {
        OrderService cardOrder = new OrderService(new CardPayment());
        cardOrder.checkout(213.70);

        OrderService blikOrder = new OrderService(new BlikPayment());
        blikOrder.checkout(50.00);

        OrderService transferOrder = new OrderService(new TransferPayment());
        transferOrder.checkout(1200.00);
    }
}
