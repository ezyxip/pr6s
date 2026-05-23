package ru.omstu.fitprogwork;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Lab02DataExtractorTest {

    @Test
    void jsonExtractName() throws Exception {
        var result = DataExtractorFactory.forFormat("json").extract("data.json", "name");
        assertEquals("Иван Иванов", result);
    }

    @Test
    void jsonExtractRelationByIndex() throws Exception {
        var result = DataExtractorFactory.forFormat("json").extract("data.json", "relation/[1]/name");
        assertEquals("Анастасия Иванова", result);
    }

    @Test
    void xmlExtractName() throws Exception {
        var result = DataExtractorFactory.forFormat("xml").extract("data.xml", "name");
        assertEquals("Иван Иванов", result);
    }

    @Test
    void xmlExtractRelationByIndex() throws Exception {
        var result = DataExtractorFactory.forFormat("xml").extract("data.xml", "relation/[1]/name");
        assertEquals("Анастасия Иванова", result);
    }
}