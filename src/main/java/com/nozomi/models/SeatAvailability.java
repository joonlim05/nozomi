package com.nozomi.models;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "seat_availability")
public class SeatAvailability {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seat_id", nullable = false)
    private Seat seat;

    @Column(nullable = false)
    private Integer bitmap = 0;

    @Column(nullable = false)
    private LocalDate travelDate;

    @Builder
    public SeatAvailability(Seat seat, Integer bitmap, LocalDate travelDate){
        this.seat = seat;
        this.bitmap = bitmap;
        this.travelDate = travelDate;
    }
}
