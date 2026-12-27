package shop.product.entity;

import jakarta.persistence.*;
import org.springframework.http.HttpStatus;
import shop.common.exception.ShopException;

@Entity
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int price;
    private int stock;

    protected Product() {}

    public Product(String name, int price, int stock) {
        update(name, price, stock);
    }

    public void update(String name, int price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public void decreaseStock(int quantity) {
        if (stock < quantity) {
            throw new ShopException(HttpStatus.CONFLICT, "OUT_OF_STOCK");
        }
        stock -= quantity;
    }

    public void restoreStock(int quantity) {
        stock += quantity;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getStock() { return stock; }
}
