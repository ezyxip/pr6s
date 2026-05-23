package ru.omstu.fitprogwork;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ParserUnitTest {

    private final JsonDataExtractor json = new JsonDataExtractor();
    private final XmlDataExtractor xml = new XmlDataExtractor();
    private final YamlDataExtractor yaml = new YamlDataExtractor();

    @Test
    void jsonSimple() throws Exception {
        assertEquals("Alex", json.extract("{\"name\":\"Alex\"}", "name"));
    }

    @Test
    void jsonNested() throws Exception {
        assertEquals("Bob", json.extract("{\"user\":{\"name\":\"Bob\"}}", "user/name"));
    }

    @Test
    void jsonArrayIndex() throws Exception {
        assertEquals("two", json.extract("{\"arr\":[\"one\",\"two\"]}", "arr/[1]"));
    }

    @Test
    void jsonInvalidPathThrows() {
        assertThrows(Exception.class, () ->
            json.extract("{\"name\":\"Alex\"}", "nonexistent")
        );
    }

    @Test
    void xmlSimple() throws Exception {
        assertEquals("Alice", xml.extract("<root><name>Alice</name></root>", "name"));
    }

    @Test
    void xmlNested() throws Exception {
        assertEquals("Charlie", xml.extract("<root><user><name>Charlie</name></user></root>", "user/name"));
    }

    @Test
    void xmlArrayIndex() throws Exception {
        assertEquals("second", xml.extract("<root><item>first</item><item>second</item></root>", "item/[1]"));
    }

    @Test
    void yamlSimple() throws Exception {
        assertEquals("Dave", yaml.extract("name: Dave", "name"));
    }

    @Test
    void yamlNested() throws Exception {
        assertEquals("Eve", yaml.extract("user:\n  name: Eve\n", "user/name"));
    }

    @Test
    void yamlArrayIndex() throws Exception {
        assertEquals("second", yaml.extract("items:\n  - first\n  - second\n", "items/[1]"));
    }
}