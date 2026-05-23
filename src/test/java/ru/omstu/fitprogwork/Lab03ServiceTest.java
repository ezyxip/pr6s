package ru.omstu.fitprogwork;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Lab03ServiceTest {

    @Autowired
    private DataExtractorService service;

    private final ObjectMapper json = new ObjectMapper();

    @Test
    void extractJsonValue() {
        var request = new DataExtractRequest();
        request.setType("json");
        request.setData("{\"user\":{\"name\":\"Alex\"}}");
        request.setPath("user/name");

        var response = service.extract(request);
        assertEquals("Alex", response.getValue());
        assertNull(response.getError());
    }

    @Test
    void extractXmlValue() {
        var request = new DataExtractRequest();
        request.setType("xml");
        request.setData("<root><name>Alice</name></root>");
        request.setPath("name");

        var response = service.extract(request);
        assertEquals("Alice", response.getValue());
        assertNull(response.getError());
    }

    @Test
    void extractYamlValue() {
        var request = new DataExtractRequest();
        request.setType("yaml");
        request.setData("user:\n  name: Bob\n");
        request.setPath("user/name");

        var response = service.extract(request);
        assertEquals("Bob", response.getValue());
        assertNull(response.getError());
    }

    @Test
    void extractUnsupportedTypeReturnsError() {
        var request = new DataExtractRequest();
        request.setType("csv");
        request.setData("");
        request.setPath("");

        var response = service.extract(request);
        assertNull(response.getValue());
        assertTrue(response.getError().contains("Unsupported type"));
    }
}