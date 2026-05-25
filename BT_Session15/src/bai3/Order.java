package bai3;

import java.util.ArrayList;
import java.util.List;

class Order {
    private int orderId;
    private List<Product> products;

    public Order(int orderId) {
        this.orderId = orderId;
        this.products = new ArrayList<>();
    }

    public int getOrderId() { return orderId; }
    public List<Product> getProducts() { return products; }

    // Thêm sản phẩm vào đơn hàng
    public void addProductToOrder(Product product) {
        this.products.add(product);
    }

    // Tính tổng tiền toàn bộ sản phẩm nằm trong hóa đơn đơn hàng
    public double calculateTotal() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }

    public void displayOrderDetails() {
        System.out.println(" Mã đơn hàng: " + orderId);
        if (products.isEmpty()) {
            System.out.println(" -> (Chưa có sản phẩm nào trong đơn hàng này)");
        } else {
            for (Product p : products) {
                System.out.println("   + " + p);
            }
            System.out.println(" -> Tổng giá trị thanh toán: " + String.format("%,.0f", calculateTotal()) + " VNĐ");
        }
    }
}
