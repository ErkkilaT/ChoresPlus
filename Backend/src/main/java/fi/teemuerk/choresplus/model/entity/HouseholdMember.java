package fi.teemuerk.choresplus.model.entity;

import fi.teemuerk.choresplus.model.key.HouseholdMemberId;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name="household_members")
public class HouseholdMember {
    @EmbeddedId
    private HouseholdMemberId id;

    @MapsId("householdId")
    @ManyToOne
    @JoinColumn(name="household_id", nullable = false)
    private Household household;

    @MapsId("userId")
    @ManyToOne
    @JoinColumn(name="user_id", nullable = false)
    private User user;

    @Column(name="role", nullable = false)
    private String role;
}
