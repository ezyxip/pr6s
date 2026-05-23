package ru.omstu.fitprogwork;

import java.io.IOException;

public interface DataExtractor {
    String extract(String data, String dataPath) throws IOException;
}