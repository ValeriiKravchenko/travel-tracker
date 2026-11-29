package dev.valkravchenko.backend.place;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlaceService {

    private final PlaceRepository placeRepository;

    public PlaceService(PlaceRepository placeRepository) {
        this.placeRepository = placeRepository;
    }

    public List<PlaceResponse> findAll(String countryCode) {
        List<Place> places = (countryCode == null) ?
                placeRepository.findAllByOrderByNameAsc()
                :
                placeRepository.findByCountryCodeOrderByNameAsc(countryCode);
        return places.stream()
                .map(PlaceResponse::from)
                .toList();
    }

    public Optional<PlaceResponse> findById(Long id) {
        return placeRepository.findById(id).map(PlaceResponse::from);
    }
}
