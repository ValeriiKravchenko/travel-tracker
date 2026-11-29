package dev.valkravchenko.backend.place;

public record PlaceResponse(Long id, String name, String countryCode) {

    public static PlaceResponse from(Place place) {
        return new PlaceResponse(place.getId(), place.getName(), place.getCountryCode());
    }
}
