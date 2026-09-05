package com.example.ecommerceapi.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "order_item_ingredients")
public class OrderItemIngredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_item_id" , nullable = false, foreignKey = @ForeignKey(name = "fk_orderItemIngredients_orderItems_orderItemId"))
    private OrderItem orderItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingredient_id" , nullable = false, foreignKey = @ForeignKey(name = "fk_orderItemIngredients_Ingredients_ingredientId"))
    private Ingredient ingredient;

    @Column(name="quantity" , nullable = false)
    private Integer quantity = 1;
}
