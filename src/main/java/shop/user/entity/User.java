package shop.user.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "shop_users")
public class User {
    @Id
    private Long id;
    private String name;

    protected User() {}

    public Long getId() { return id; }
    public String getName() { return name; }
}
