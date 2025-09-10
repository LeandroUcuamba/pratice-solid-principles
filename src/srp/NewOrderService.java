package srp;

public class NewOrderService {

    public void processOrder(NewOrder order){
        boolean isValid = ValidatorOrder.isValid(order);
        if(!isValid) throw new IllegalArgumentException("Erro no processamento do order!");

        PaymentOrder.processPay(order);
        ShippingOrder.calculateShipping(order.total());
        SendNotification.sendEmail(order);
    }
}

class ValidatorOrder {
    public static boolean isValid(NewOrder order){
        if(order.items() <= 0){
            throw new IllegalArgumentException("O pedido não pode ser vazio");
        } else if (order.email().isEmpty()){
            throw new IllegalArgumentException("O e-mail não pode ser vazio");
        }

        return true;
    }
}

class PaymentOrder {
    static double processPay(NewOrder order){
        return order.items() * order.total();
    }
}

class ShippingOrder {
    static double calculateShipping(double total){
        return total > 100 ? 0 : 20;
    }
}

class SendNotification {
    static void sendEmail(NewOrder order){
        System.out.println("Enviando o e-mail " + order.email());
    }
}

record NewOrder(String id, String email, int items, double total){}