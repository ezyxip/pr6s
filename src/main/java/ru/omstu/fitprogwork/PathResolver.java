package ru.omstu.fitprogwork;

import com.fasterxml.jackson.databind.JsonNode;


import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PathResolver {

    private static final Pattern INDEX_PATTERN = Pattern.compile("^\\[(\\d+)\\]$");

    public static JsonNode resolve(JsonNode node, String path) {
        String[] parts = path.split("/");
        JsonNode current = node;
        for (String part : parts) {
            if (part.isEmpty()) continue;
            Matcher m = INDEX_PATTERN.matcher(part);
            if (m.matches()) {
                int idx = Integer.parseInt(m.group(1));
                current = current.get(idx);
            } else {
                current = current.get(part);
            }
            if (current == null) break;
        }
        return current;
    }
}