public class OrderNotificationEmail implements OrderNotification {
    private Order order;

    @Override
    public void send(String message) {
        System.out.println("Enviando e-mail para: " + message);
    }

    @Override
    public void setOrder(Order order) {
        this.order = order;
    }
}
