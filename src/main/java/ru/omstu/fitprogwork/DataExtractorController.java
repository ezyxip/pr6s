package ru.omstu.fitprogwork;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/data")
public class DataExtractorController {

    private final DataExtractorService service;

    @Autowired
    public DataExtractorController(DataExtractorService service) {
        this.service = service;
    }

    @PostMapping("/extract")
    public DataExtractResponse extract(@RequestBody DataExtractRequest request) {
        return service.extract(request);
    }
}