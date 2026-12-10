package fi.teemuerk.choresplus.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name="pswd_hash", nullable = false)
    private String password;

    @Column(name = "active_household_id", nullable = true)
    private UUID activeHouseholdId;

    @Column(nullable = false)
    private String name;

}
