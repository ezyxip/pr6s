package ru.omstu.fitprogwork;

public class Lab02Runner {
    public static void main(String[] args) throws Exception {
        System.out.println("=== JSON ===");
        System.out.println("name: " + DataExtractorFactory.forFormat("json").extract("data.json", "name"));
        System.out.println("relation/[1]/name: " + DataExtractorFactory.forFormat("json").extract("data.json", "relation/[1]/name"));
        System.out.println("=== XML ===");
        System.out.println("name: " + DataExtractorFactory.forFormat("xml").extract("data.xml", "name"));
        System.out.println("relation/[1]/name: " + DataExtractorFactory.forFormat("xml").extract("data.xml", "relation/[1]/name"));
    }
}