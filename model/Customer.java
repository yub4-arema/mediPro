package model;

public class Customer {
    private final Product order;

    public Customer(Product order) {
        this.order = order;
    }

    public Product getOrder() {
        return order;
    }

    public boolean matches(Product servedProduct) {
        if (order == null || servedProduct == null) {
            return false;
        }
        return order.equals(servedProduct);
    }
}