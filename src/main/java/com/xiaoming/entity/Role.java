package com.xiaoming.entity;

import com.xiaoming.common.BaseEntity;
import com.xiaoming.enums.RoleEnum;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
@Entity
@Table(
        name = "sys_role",
        uniqueConstraints = @UniqueConstraint(
                columnNames = "code" // Role code must be Unique
        )
)
public class Role extends BaseEntity {

    @Column(nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private RoleEnum code;

    @Column(length = 200)
    private String description;

    // Many-to-many relationship with User (owning side is User)
    @ManyToMany(mappedBy = "roles")
    private Set<User> users = new HashSet<>();
}
