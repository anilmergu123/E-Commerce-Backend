package com.ecommerce.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "cart_items")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id" , nullable = false)
    @JsonIgnore // Use DTO for alternative best approach
    private Cart cart;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="product_id",nullable = false)
    private Product product;

    @Column(nullable = false)
    private int quantity;
}



/*
cartItem -> Product
1             1
M             1

M         :   1
 */

/*
Infinite Loop Explained (STEP BY STEP)

When you return Cart from controller:

1️⃣ Jackson starts serializing Cart
2️⃣ Sees items → serializes CartItem
3️⃣ Sees cart inside CartItem → serializes Cart again
4️⃣ That cart has items → serialize again
5️⃣ Loop continues forever…

🔥 Cart → Items → Cart → Items → Cart → …

After 500 levels → 💥 crash
 */