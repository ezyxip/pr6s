package ru.omstu.fitprogwork;

public class DataExtractResponse {
    private String value;
    private String error;

    private DataExtractResponse() {}

    public static DataExtractResponse value(String value) {
        DataExtractResponse r = new DataExtractResponse();
        r.value = value;
        return r;
    }

    public static DataExtractResponse error(String error) {
        DataExtractResponse r = new DataExtractResponse();
        r.error = error;
        return r;
    }

    public String getValue() { return value; }
    public String getError() { return error; }
}