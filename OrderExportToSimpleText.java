public class OrderExportToSimpleText implements OrderExport{
    private Order order;

    @Override
    public void export() {
        System.out.println("Cliente: " + order.getClient());
        for (Product product : order.getProducts()) {
            System.out.println(product.quantity() + "x " + product.Name() + " - R$" + product.prices());
        }
        System.out.println("Subtotal: R$" + order.getSubTotal());
        System.out.println("Desconto: R$" + order.getDiscount());
        System.out.println("Total final: R$" + order.getTotal());
    }

    @Override
    public void setOrder(Order order) {
        this.order = order;
    }
}
