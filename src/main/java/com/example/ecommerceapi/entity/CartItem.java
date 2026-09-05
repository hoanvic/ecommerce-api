package com.example.ecommerceapi.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "cart_items")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "quantity" , nullable = false)
    private Integer quantity =1;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false , foreignKey = @ForeignKey(name = "fk_cartsItems_carts_cartId"))
    private Cart cart;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false , foreignKey = @ForeignKey(name = "fk_cartsItems_products_productId"))
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "variant_id", nullable = false , foreignKey = @ForeignKey(name = "fk_cartsItems_productVariants_productVariantId"))
    private ProductVariant variant;
}
