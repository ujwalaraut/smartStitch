package org.smartstitch.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roleName;  // e.g. ROLE_ADMIN,ROLE_USER

    @ManyToMany(mappedBy = "roles")
    private Set<User> users = new HashSet<>();


}
