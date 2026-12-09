package org.lab.escaperoom.domain;

import org.lab.escaperoom.domain.enums.RoomStatus;
import org.lab.escaperoom.domain.enums.RoomTheme;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "room")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, unique = true)
    @NotBlank
    private String name;

    @Column(name = "theme")
    private RoomTheme theme;

    @Min(1)
    @Max(5)
    @Column(nullable = false)
    @NotNull
    private Integer difficulty;

    @Min(1)
    @Column(name = "min_players", nullable = false)
    @NotNull
    private Integer minPlayers;

    @Max(10)
    @Column(name = "max_players",nullable = false)
    @NotNull
    private Integer maxPlayers;

    @Column(nullable = false)
    @NotNull
    @Min(30)
    @Max(120)
    private Integer duration;

    @Column(name = "price_on_player", nullable = false)
    @NotNull
    @Positive
    private BigDecimal priceOnPlayer;

    @Column(name = "status", nullable = false)
    @NotNull
    private RoomStatus status;

}
