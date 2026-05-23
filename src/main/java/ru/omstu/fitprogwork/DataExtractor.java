package ru.omstu.fitprogwork;

import java.io.IOException;

public interface DataExtractor {
    String extract(String resourcePath, String dataPath) throws IOException;
}