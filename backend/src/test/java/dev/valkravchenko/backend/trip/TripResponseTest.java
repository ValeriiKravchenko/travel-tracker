package dev.valkravchenko.backend.trip;

import dev.valkravchenko.backend.place.Place;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class TripResponseTest {
    @Test
    void fromCopiesPlaceNameAndDates() {
        Place place = new Place("Raja Ampat", "ID");
        Trip trip = new Trip(place, LocalDate.of(2025, 3, 10), (short) 5);
        TripResponse response = TripResponse.from(trip);
        assertThat(response.placeName()).isEqualTo("Raja Ampat");
        assertThat(response.startDate()).isEqualTo(LocalDate.of(2025, 3,
                10));
        assertThat(response.rating()).isEqualTo((short) 5);
    }
}
