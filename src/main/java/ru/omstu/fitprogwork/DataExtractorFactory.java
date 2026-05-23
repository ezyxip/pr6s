package ru.omstu.fitprogwork;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class DataExtractorFactory {

    private DataExtractorFactory() {}

    public static DataExtractor forFormat(String format) {
        return switch (format.toLowerCase()) {
            case "json" -> resourceReader(new JsonDataExtractor());
            case "xml" -> resourceReader(new XmlDataExtractor());
            default -> throw new IllegalArgumentException("Unsupported format: " + format);
        };
    }

    private static DataExtractor resourceReader(DataExtractor delegate) {
        return (resourcePath, dataPath) -> {
            var content = Files.readString(Path.of("src/main/resources/" + resourcePath));
            return delegate.extract(content, dataPath);
        };
    }
}