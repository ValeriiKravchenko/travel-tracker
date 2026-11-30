package dev.valkravchenko.backend.trip;

import dev.valkravchenko.backend.place.Place;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "trips")
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "place_id")
    private Place place;
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;
    private Short rating;
    protected Trip() {
    }
    public Trip(Place place, LocalDate startDate, Short rating) {
        this.place = place;
        this.startDate = startDate;
        this.rating = rating;
    }
    public Long getId() {
        return id;
    }
    public Place getPlace() {
        return place;
    }
    public LocalDate getStartDate() {
        return startDate;
    }

    public Short getRating() {
        return rating;
    }
}