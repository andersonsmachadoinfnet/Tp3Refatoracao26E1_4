import java.util.*;

public class App {
    public static void main(String[] args) {
        Order order = new Order(new OrderNotificationEmail(), new OrderExportToSimpleText(), new DiscountPolicyImpl(0.1));
        order.setClient(new Client("João", "joao@email.com"));
        order.add(new Product("Notebook", 1F, 3500.0F));
        order.add(new Product("Mouse", 2F, 80.0F));

        order.printInvoice();
        order.sendEmail("Pedido recebido! Obrigado pela compra.");
    }
}