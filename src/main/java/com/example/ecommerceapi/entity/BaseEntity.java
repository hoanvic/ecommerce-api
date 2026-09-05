package com.example.ecommerceapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

/**
 * Base abstract class chứa các trường Audit chuẩn Enterprise.
 * @MappedSuperclass: Báo cho JPA biết đây không phải 1 bảng riêng biệt, các class con sẽ thừa hưởng toàn bộ cột này.
 * @EntityListeners: Kích hoạt tính năng tự động ghi nhận ngày tạo/cập nhật qua Spring Data JPA.
 */

@MappedSuperclass
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {

    @CreatedDate
    @Column(name = "create_at" , nullable = false , updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "update_at" , nullable = false)
    private Instant updatedAt;
}
