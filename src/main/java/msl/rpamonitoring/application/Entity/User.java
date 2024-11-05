package msl.rpamonitoring.application.Entity;

import java.time.LocalDateTime;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import msl.rpamonitoring.application.Enum.Roles;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String mobileNumber;
    
    private String password;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private boolean isActive;

    private boolean isAdmin;

    private Roles role;

    @ManyToMany(mappedBy = "users")
    private Set<Organisation> organisations;

    @ManyToMany(mappedBy = "users")
    private Set<Project> projects;

}
