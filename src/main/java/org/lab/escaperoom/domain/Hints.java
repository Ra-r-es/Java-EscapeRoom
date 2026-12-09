package org.lab.escaperoom.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Entity
@Table(name="hints", uniqueConstraints = @UniqueConstraint(columnNames = {"room_id", "hint_number"}))
@Data
public class Hints {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @Min(1)
    @Column(name = "hint_number", nullable = false)
    @NotNull
    private Integer hintNumber;

    @Column(name = "description", length = 500)
    @NotBlank
    private String description;

    @Column(name = "time_penalty")
    @PositiveOrZero
    private Integer timePenalty;
}
