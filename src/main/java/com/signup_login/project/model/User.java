
package com.signup_login.project.model;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import lombok.Data;

@Entity
@Data
@Table(name = "user")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

   @NotBlank(message="Firstname is req")
    @Column(name = "first_name")
    private String firstName;

    @NotBlank(message = "Last is imp")
    @Column(name = "last_name")
    private String lastName;

    @NotBlank(message = "username is req")
    @Column(name = "username", unique = true)
    private String username;

    @NotBlank(message = "pass is req")
    // @Size(min= 8, message = "password must be atleast 8 character")
   
    // @Pattern(regexp = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[a-zA-Z])(?=\\S*$).{8,15}$", message = "Password must contain at least one uppercase letter, one number, no space and between 8 and 15 characters.")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]{8,15}$", 
    message = "Password must contain at least one uppercase letter, one number, no space, and be between 8 and 15 characters.")

    @Column(name = "password")
    private String password;

    @NotNull(message = "Role is required")
    @Enumerated(value = EnumType.STRING)
    private Role role;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }
    }

 