package ocp;

public class PaymentService {

    public void processPayment(Order order, String method){
        if("card".equalsIgnoreCase(method)){
            System.out.println("Pagamento com cartão");
        } else if("cash".equalsIgnoreCase(method)){
            System.out.println("Pagamento com dinheiro");
        } else if("transfer".equalsIgnoreCase(method)){
            System.out.println("Pagamento por transferência");
        }
    }
}

record Order(String id, String email, int items, double total){}