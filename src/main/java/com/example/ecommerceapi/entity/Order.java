package com.example.ecommerceapi.entity;

import com.example.ecommerceapi.enums.OrderStatus;
import com.example.ecommerceapi.enums.PaymentMethod;
import com.example.ecommerceapi.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="orders",
uniqueConstraints = {
        @UniqueConstraint(name = "uq_orders_order_number" , columnNames = "order_number")
})
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_number" , nullable = false , unique = true)
    private String orderNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "status" , nullable = false , length = 30)
    private OrderStatus status = OrderStatus.DANG_CHO;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false , length = 30)
    private PaymentStatus paymentStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", nullable = false , length = 30)
    private PaymentMethod paymentMethod;

    @Column(name = "sub_total", nullable = false, precision = 15, scale = 2)
    private BigDecimal subTotal;

    @Column(name = "delivery_fee", precision = 15, scale = 2)
    private BigDecimal deliveryFee =BigDecimal.ZERO;

    @Column(name = "discount", precision = 15, scale = 2)
    private BigDecimal discount =BigDecimal.ZERO;

    @Column(name = "total", nullable = false, precision = 15, scale = 2)
    private BigDecimal total;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id" , nullable = false , foreignKey = @ForeignKey(name = "fk_orders_users_user_id"))
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id" , nullable = false , foreignKey = @ForeignKey(name = "fk_orders_adresses_address_id"))
    private Address address;
}
