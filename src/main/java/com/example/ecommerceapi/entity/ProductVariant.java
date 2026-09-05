package com.example.ecommerceapi.entity;

import com.example.ecommerceapi.enums.VariantSize;
import com.example.ecommerceapi.enums.VariantType;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "product_variants")
public class ProductVariant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_variant_name", nullable = false)
    private String productVariantName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VariantSize size = VariantSize.SIZE_16;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VariantType type = VariantType.MONG;

    @Column(name = "modified_price", nullable = false)
    private Integer modifiedPrice = 0;

    @Column(name = "is_active", nullable = false)
    private boolean isActive = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false, foreignKey = @ForeignKey(name = "fk_product_variants_products_product_id"))
    private Product product;
}
