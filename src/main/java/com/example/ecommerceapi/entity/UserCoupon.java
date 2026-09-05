package com.example.ecommerceapi.entity;


import com.example.ecommerceapi.enums.CouponType;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(
        name = "user_coupons",
        uniqueConstraints = { @UniqueConstraint(name = "uk_coupons_code", columnNames = "code") }
)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserCoupon extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "is_used", nullable = false)
    private String isUsed;

    @Column(name = "user_at")
    private Instant userAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_userCoupons_users_userId"))
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "coupon_id", nullable = false, foreignKey = @ForeignKey(name = "fk_userCoupons_coupons_couponId"))
    private Coupon coupon;

}
