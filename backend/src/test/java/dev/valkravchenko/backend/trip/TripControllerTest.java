package dev.valkravchenko.backend.trip;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TripController.class)
class TripControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private TripService tripService;

    @Test
    void getAllReturnsTrips() throws Exception {
        when(tripService.findAll()).thenReturn(List.of(
                new TripResponse(1L, 1L, "Raja Ampat", LocalDate.of(2025, 3,
                        10), (short) 5)));
        mockMvc.perform(get("/api/trips"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].placeName").value("Raja Ampat"))
                .andExpect(jsonPath("$[0].startDate").value("2025-03-10"))
                .andExpect(jsonPath("$[0].rating").value(5));
    }
}
