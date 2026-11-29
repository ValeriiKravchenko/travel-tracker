package dev.valkravchenko.backend.hello;

import dev.valkravchenko.backend.place.Place;
import dev.valkravchenko.backend.place.PlaceRepository;
import dev.valkravchenko.backend.place.PlaceResponse;
import dev.valkravchenko.backend.place.PlaceService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PlaceServiceTest {
    @Mock
    private PlaceRepository placeRepository;
    @InjectMocks
    private PlaceService placeService;
    @Test
    void findAllReturnsPlacesOrderedByNameAsDtos() {
        when(placeRepository.findAllByOrderByNameAsc()).thenReturn(List.of(
                new Place(2L, "Galapagos", "EC"),
                new Place(1L, "Raja Ampat", "ID")));
        List<PlaceResponse> result = placeService.findAll(null);
        assertThat(result).extracting(PlaceResponse::name)
                .containsExactly("Galapagos", "Raja Ampat");
    }

    @Test
    void findAllFiltersByCountryWhenProvided() {
        when(placeRepository.findByCountryCodeOrderByNameAsc("ID"))
                .thenReturn(List.of(new Place(1L, "Raja Ampat", "ID")));
        List<PlaceResponse> result = placeService.findAll("ID");
        assertThat(result).hasSize(1);
        verify(placeRepository).findByCountryCodeOrderByNameAsc("ID");
    }
    @Test
    void findByIdReturnsEmptyWhenPlaceMissing() {
        when(placeRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<PlaceResponse> result = placeService.findById(99L);
        assertThat(result).isEmpty();
    }
}
