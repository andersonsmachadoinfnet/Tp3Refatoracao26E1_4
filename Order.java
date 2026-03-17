import java.util.ArrayList;
import java.util.Objects;

public class Order {
    private Client client;
    private ArrayList<Product> products = new ArrayList<>();
    private OrderNotification notification;
    private OrderExport export;
    private DiscountPolicy discountPolicy;

    public Order(OrderNotification notification, OrderExport export, DiscountPolicy discountPolicy) {
        Objects.requireNonNull(notification, "Deve ser instanciado um objeto do tipo OrderNotification");
        Objects.requireNonNull(export, "Deve ser instanciado um objeto do tipo OrderExport");
        Objects.requireNonNull(discountPolicy, "Deve ser instanciado um objeto do tipo DiscountPolicy");
        this.notification = notification;
        this.export = export;
        this.discountPolicy = discountPolicy;

        this.notification.setOrder(this);
        this.export.setOrder(this);
    }

    public void printInvoice() {
        export.export();
    }

    public void sendEmail(String message) {
        notification.send(message);
    }

    public void add(Product product) {
        products.add(product);
    }

    public Double getSubTotal() {
        Double total = 0.0;
        for (Product product : products) {
            total += product.prices();
        }
       return total;
    }

    public Double getDiscount() {
        return this.discountPolicy.calculateDiscount(getSubTotal());
    }

    public Double getTotal() {
        return getSubTotal() - getDiscount();
    }

    public Client getClient() {
        return client;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void setClient(Client client) {
        this.client = client;
    }
}
