package dev.valkravchenko.backend.trip;

import dev.valkravchenko.backend.place.Place;

import java.time.LocalDate;

public record TripResponse(Long id, Long placeId, String placeName, LocalDate
startDate, Short rating) {
    public static TripResponse from(Trip trip) {
        Place place = trip.getPlace();
        return new TripResponse(trip.getId(), place.getId(), place.getName(),
                trip.getStartDate(), trip.getRating());
    }
}
