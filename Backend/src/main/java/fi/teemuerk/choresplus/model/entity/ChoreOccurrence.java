package fi.teemuerk.choresplus.model.entity;

import fi.teemuerk.choresplus.util.ChoreOccurrenceStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(
        name="chore_occurrences",
        uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_chore_occurrence_date",
            columnNames = {"chore_id", "due_date"}
)
    })
public class ChoreOccurrence {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name="completed_at")
    private Instant completedAt;
    @Column(name="due_date", nullable = false)
    private LocalDate dueDate;
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ChoreOccurrenceStatus status = ChoreOccurrenceStatus.PENDING;
    @ManyToOne
    @JoinColumn(name="chore_id",nullable = false)
    private Chore chore;
    @ManyToOne
    @JoinColumn(name="completed_by_id")
    private User completedBy;
}
