package fi.teemuerk.choresplus.model.entity;

import fi.teemuerk.choresplus.util.RecurrenceType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name="chores")
public class Chore {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name="title", nullable = false)
    private String title;
    @Column(name="description")
    private String description;
    @Column(name="start_date",nullable = false)
    private LocalDate startDate;
    @Column(name="next_due_date",nullable = false)
    private LocalDate nextDueDate;
    @Column(name="is_active", nullable = false)
    private boolean isActive = true;
    @Enumerated(EnumType.STRING)
    @Column(name = "recurrence_type", nullable = false)
    private RecurrenceType recurrenceType;
    @Column(name="recurrence_day_of_week")
    private Integer recurrenceDayOfWeek;
    @Column(name="recurrence_day_of_month")
    private Integer recurrenceDayOfMonth;
    @Column(name="recurrence_interval", nullable = false)
    private int recurrenceInterval = 1;
    @ManyToOne
    @JoinColumn(name="household_id", nullable = false)
    private Household household;
    @ManyToOne
    @JoinColumn(name="created_by_id")
    private User createdBy;
    @ManyToOne
    @JoinColumn(name="assigned_to_id")
    private User assignedTo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "chore", orphanRemoval = true)
    private List<ChoreOccurrence> occurrences = new ArrayList<>();
}
