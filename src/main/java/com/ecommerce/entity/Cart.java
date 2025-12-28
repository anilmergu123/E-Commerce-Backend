package com.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "carts")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @OneToMany(fetch = FetchType.EAGER,
                       mappedBy = "cart",
                       cascade = CascadeType.ALL,
                       orphanRemoval = true)
    private List<CartItem> cartItems = new ArrayList<>();
}


/*
Cart -> cartItem
1         M
1         1

1 : M

CartItem :
Cart



 */