package com.pfe.challenge.Model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @Column(unique = true)
    private String email;

    private String password;

    private String role; // Ex: "ADMIN", "USER"

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null; // à implémenter si vous utilisez des rôles avec authorities
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }
    @Override
    public String getUsername() {
        return this.email; // ✅ Assure que le username est l'email
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
