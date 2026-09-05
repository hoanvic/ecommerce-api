package com.example.ecommerceapi.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Setter
@Table(
        name = "product_ingredients"
)
public class ProductIngredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id" ,nullable = false, foreignKey = @ForeignKey(name="fk_product_ingredients_products_product_id"))
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingredient_id" , nullable = false, foreignKey = @ForeignKey(name="fk_productIngredients_ingredient_ingredientId"))
    private Ingredient ingredient;

    @Column(nullable = false)
    private boolean isDefault;

    @Column(nullable = false)
    private Integer quantity = 0;
}
