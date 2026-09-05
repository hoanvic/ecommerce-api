package com.example.ecommerceapi.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "cart_item_ingredients")
public class CartItemIngredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_item_id", nullable = false, foreignKey = @ForeignKey(name = "fk_cartItemIngredients_orderItem_orderItemId"))
    private CartItem cartItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingredient_id", nullable = false, foreignKey = @ForeignKey(name = "fk_cartItemIngredients_ingredient_ingredientId"))
    private Ingredient ingredient;

    @JoinColumn(name = "quantity", nullable = false)
    private Integer quantity = 1;
}
