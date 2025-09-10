package ocp;

public class NewPaymentService {

    public static void main(String[] args) {
        Order order = new Order("1", "leandro.gmail.com", 10, 10d);
        CardPayment card = new CardPayment();
        card.pay(order);

        cashPayment cash = new cashPayment();
        cash.pay(order);

        transferPayment transference = new transferPayment();
        transference.pay(order);
    }

}

interface PaymentProcess {
    void pay(Order order);
}

class CardPayment implements PaymentProcess {
    @Override
    public void pay(Order order) {
        System.out.println("Pagamento com cartão");
    }
}

class cashPayment implements PaymentProcess {
    @Override
    public void pay(Order order) {
        System.out.println("Pagamento com dinheiro");
    }
}

class transferPayment implements PaymentProcess {
    @Override
    public void pay(Order order) {
        System.out.println("Pagamento por transferência");
    }
}