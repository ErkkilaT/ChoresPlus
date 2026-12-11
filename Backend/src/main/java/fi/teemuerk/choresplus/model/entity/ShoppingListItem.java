package fi.teemuerk.choresplus.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name="shopping_list_items")
public class ShoppingListItem {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name="name", nullable = false)
    private String name;
    @Column(name="is_purchased", nullable = false)
    private boolean isPurchased = false;
    @Column(name="quantity", nullable = false)
    private int quantity = 1;
    @Column(name="created_at",updatable = false,insertable = false)
    private Instant createdAt;
    @Column(name="purchased_at")
    private Instant purchasedAt;
    @ManyToOne
    @JoinColumn(name="household_id", nullable = false)
    private Household household;
    @ManyToOne
    @JoinColumn(name="purchased_by_id")
    private User purchasedBy;
    @ManyToOne
    @JoinColumn(name="added_by_id")
    private User addedBy;
}
