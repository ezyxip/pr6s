package ru.omstu.fitprogwork;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DataExtractorController.class)
class Lab03ControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DataExtractorService service;

    private final ObjectMapper json = new ObjectMapper();

    @Test
    void extractJsonValue() throws Exception {
        var request = new DataExtractRequest();
        request.setType("json");
        request.setData("{\"user\":{\"name\":\"Alex\"}}");
        request.setPath("user/name");

        when(service.extract(any())).thenReturn(DataExtractResponse.value("Alex"));

        mockMvc.perform(post("/api/data/extract")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.value").value("Alex"));
    }

    @Test
    void extractError() throws Exception {
        var request = new DataExtractRequest();
        request.setType("unknown");
        request.setData("");
        request.setPath("");

        when(service.extract(any())).thenReturn(DataExtractResponse.error("Unsupported type: unknown"));

        mockMvc.perform(post("/api/data/extract")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.error").value("Unsupported type: unknown"));
    }
}