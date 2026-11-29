package dev.valkravchenko.backend.hello;

import static org.mockito.Mockito.when;
import static
        org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static
        org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static
        org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import java.util.List;

import dev.valkravchenko.backend.place.PlaceController;
import dev.valkravchenko.backend.place.PlaceResponse;
import dev.valkravchenko.backend.place.PlaceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(PlaceController.class)
public class PlaceControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private PlaceService placeService;

    @Test
    void getAllReturnsPlaces() throws Exception {
        when(placeService.findAll(null))
                .thenReturn(List.of(new PlaceResponse(1L, "Raja Ampat",
                        "ID")));
        mockMvc.perform(get("/api/places"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Raja Ampat"));
    }
    @Test
    void getAllPassesCountryFilter() throws Exception {
        when(placeService.findAll("ID"))
                .thenReturn(List.of(new PlaceResponse(1L, "Raja Ampat",
                        "ID")));
        mockMvc.perform(get("/api/places?country=ID"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].countryCode").value("ID"));
    }
}
