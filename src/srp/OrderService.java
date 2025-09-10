package srp;

public class OrderService {

    // SRP - Cada classe ou módulo deve ter apenas uma responsabilidade e, portanto
    // uma única razão para mudar

    public void processOrder(Order order){

        // 1. Validação
        if(order.items() <= 0){
            throw new IllegalArgumentException("O pedido não pode ser vazio");
        } else if (order.email().isEmpty()){
            throw new IllegalArgumentException("O e-mail não pode ser vazio");
        }

        // 2. Pagamento
        double calculateTotal = order.items() * order.total();
        System.out.println("O valor a ser pago será " + calculateTotal);
        // Chamar a API de pagaento
        // Validar o retorno
        // Validar se o pagamento foi feito
        // Reprocessar o pagamento em caso de erro

        // 3. Calcular o frete
        double shipping = calculateTotal > 100 ? 0 : 20;
        // Chamar API da transportadora
        // Enviar o pedido
        System.out.println("O valor do frete " + shipping);

        // 4. Envio de e-mail
        // Criar a função de envio de email
        // Validar o conteúdo
        // Validar o email
        System.out.println("Enviando o e-mail " + order.email());

    }
}

record Order(String id, String email, int items, double total){}