package ru.omstu.fitprogwork;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Lab04CachingTest {

    @Autowired
    private DataExtractorService service;

    @Test
    void sameRequestReturnsCachedResult() {
        var req = new DataExtractRequest();
        req.setType("json");
        req.setData("{\"name\":\"Cached\"}");
        req.setPath("name");

        var r1 = service.extract(req);
        var r2 = service.extract(req);

        assertEquals("Cached", r1.getValue());
        assertEquals("Cached", r2.getValue());
    }

    @Test
    void differentPathsNotCached() {
        var req1 = new DataExtractRequest();
        req1.setType("json");
        req1.setData("{\"a\":\"1\",\"b\":\"2\"}");
        req1.setPath("a");

        var req2 = new DataExtractRequest();
        req2.setType("json");
        req2.setData("{\"a\":\"1\",\"b\":\"2\"}");
        req2.setPath("b");

        assertEquals("1", service.extract(req1).getValue());
        assertEquals("2", service.extract(req2).getValue());
    }

    @Test
    void differentTypesNotConfused() {
        var reqJson = new DataExtractRequest();
        reqJson.setType("json");
        reqJson.setData("{\"name\":\"JsonName\"}");
        reqJson.setPath("name");

        var reqXml = new DataExtractRequest();
        reqXml.setType("xml");
        reqXml.setData("<root><name>XmlName</name></root>");
        reqXml.setPath("name");

        assertEquals("JsonName", service.extract(reqJson).getValue());
        assertEquals("XmlName", service.extract(reqXml).getValue());
    }
}