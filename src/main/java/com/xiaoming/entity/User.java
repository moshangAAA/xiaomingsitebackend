package com.xiaoming.entity;

import com.xiaoming.common.BaseEntity;
import com.xiaoming.enums.RoleEnum;
import com.xiaoming.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Builder
@Entity
@Table(
        name = "sys_user",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "username"),
                @UniqueConstraint(columnNames = "phone"),
                @UniqueConstraint(columnNames = "email"),
                @UniqueConstraint(columnNames = "wechat_open_id")
        })
public class User extends BaseEntity implements UserDetails {
        @Column(nullable = false, length = 50)
        private String username;

        @Column(length = 100)
        private String email;

        @Column(nullable = false, length = 20)
        private String phone;

        @Column(nullable = false)
        private String password;

        @Column(name = "wechat_open_id", length = 100)
        private String wechatOpenId;

        // User status (enabled/disabled/deleted)
        @Column(nullable = false)
        @Enumerated(EnumType.STRING)
        private StatusEnum status = StatusEnum.ENABLED;

        // Many-to-many with Role (owning side)
        @ManyToMany(fetch = FetchType.EAGER)
        @JoinTable(
                name = "sys_user_role",
                joinColumns = @JoinColumn(name = "user_id"),
                inverseJoinColumns = @JoinColumn(name = "role_id")
        )
        private Set<Role> roles = new HashSet<>();


        // Spring Security UserDetails Implementation


        @Override
        public Collection<? extends GrantedAuthority> getAuthorities() {
                return roles.stream()
                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getCode().getCode()))
                        .collect(Collectors.toSet());
        }

        @Override
        public boolean isAccountNonExpired() {
                return true;
        }

        @Override
        public boolean isAccountNonLocked() {
                return !status.equals(StatusEnum.DISABLED);
        }

        @Override
        public boolean isCredentialsNonExpired() {
                return true;
        }

        @Override
        public boolean isEnabled() {
                // Use BaseEntity's deleted flag
                return status.equals(StatusEnum.ENABLED) && !isDeleted();
        }
        // Helper method
        public boolean hasRole(RoleEnum roleEnum) {
                return roles.stream()
                        .anyMatch(role -> role.getCode()
                        .equals(roleEnum));
        }

}
