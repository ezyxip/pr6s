package ru.omstu.fitprogwork;

import java.util.function.Function;

public interface CacheService {
    DataExtractResponse getOrCompute(DataExtractRequest request, Function<DataExtractRequest, DataExtractResponse> computer);
}