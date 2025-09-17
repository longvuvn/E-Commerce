package com.microservices.user_service.model;


import com.microservices.user_service.enums.RoleStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "\"roles\"")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "Tên không được để trống")
    @Column(nullable = false)
    @Size(min = 3, max = 255)
    private String name;

    private RoleStatus status;

    @OneToMany(mappedBy = "role")
    private Set<User> users;
}
