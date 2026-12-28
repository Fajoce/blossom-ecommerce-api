package com.blossom.ecommerce.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "roles"
)
@Getter
@NoArgsConstructor
public class RoleEntity extends BaseEntity {
    @Column(
            nullable = false,
            unique = true,
            length = 50
    )
    private String name;
}
