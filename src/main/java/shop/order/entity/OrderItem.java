package shop.order.entity;

import jakarta.persistence.*;
import shop.product.entity.Product;

@Entity
public class OrderItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Product product;
    private int unitPrice;
    private int quantity;

    protected OrderItem() {}

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.unitPrice = product.getPrice();
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
}
