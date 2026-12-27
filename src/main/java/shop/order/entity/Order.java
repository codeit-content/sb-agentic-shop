package shop.order.entity;

import jakarta.persistence.*;
import org.springframework.http.HttpStatus;
import shop.common.exception.ShopException;
import java.util.ArrayList;
import java.util.List;
import shop.user.entity.User;

@Entity(name = "ShopOrder")
@Table(name = "shop_orders")
public class Order {
    public enum Status { PLACED, CANCELLED }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private User user;
    @Enumerated(EnumType.STRING)
    private Status status = Status.PLACED;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id")
    @OrderBy("id")
    private List<OrderItem> items = new ArrayList<>();

    protected Order() {}

    public Order(User user, List<OrderItem> items) {
        this.user = user;
        this.items.addAll(items);
    }

    public Long getId() { return id; }
    public Status getStatus() { return status; }
    public List<OrderItem> getItems() { return List.copyOf(items); }

    public void cancel() {
        if (status == Status.CANCELLED) {
            throw new ShopException(HttpStatus.CONFLICT, "ALREADY_CANCELLED");
        }
        status = Status.CANCELLED;
    }

    public long totalPrice() {
        return items.stream().mapToLong(item -> (long) item.getUnitPrice() * item.getQuantity()).sum();
    }
}
