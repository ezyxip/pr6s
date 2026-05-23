package ru.omstu.fitprogwork;

public final class DataExtractorFactory {

    private DataExtractorFactory() {}

    public static DataExtractor forFormat(String format) {
        return switch (format.toLowerCase()) {
            case "json" -> new JsonDataExtractor();
            case "xml" -> new XmlDataExtractor();
            default -> throw new IllegalArgumentException("Unsupported format: " + format);
        };
    }
}