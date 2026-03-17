public interface OrderNotification extends OrderRequired {
    public void send(String message);
}
