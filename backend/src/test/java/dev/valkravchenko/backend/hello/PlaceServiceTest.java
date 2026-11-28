package dev.valkravchenko.backend.hello;

import dev.valkravchenko.backend.place.Place;
import dev.valkravchenko.backend.place.PlaceRepository;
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
public class PlaceServiceTest {

    @Mock
    private PlaceRepository placeRepository;

    @InjectMocks
    private PlaceService placeService;

    @Test
    void findAllReturnsPlacesSortedByName() {
        when(placeRepository.findAll()).thenReturn(List.of(
                new Place(1L, "Raja Ampat", "ID"),
                new Place(2L, "Galapagos", "EC")
        ));
        List<Place> result = placeService.findAll();
        assertThat(result).extracting(Place::name)
                .containsExactly("Galapagos", "Raja Ampat");
    }

    @Test
    void findByIdReturnsEmptyWhenPlaceMissing() {
        when(placeRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Place> result = placeService.findById(99L);
        assertThat(result).isEmpty();
        verify(placeRepository).findById(99L);
    }
}
