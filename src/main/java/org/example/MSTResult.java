package org.example;

import java.util.List;
import java.util.Map;

public class MSTResult {
    public List<Edge> mstEdges;
    public double totalCost;
    public long operationsCount;
    public double executionTimeMs;
    public Map<String, Long> operationCounts;
    public boolean valid;

    public MSTResult(List<Edge> mstEdges, double totalCost, long operationsCount, double executionTimeMs) {
        this.mstEdges = mstEdges;
        this.totalCost = totalCost;
        this.operationsCount = operationsCount;
        this.executionTimeMs = executionTimeMs;
        this.operationCounts = null;
        this.valid = false;
    }

    public MSTResult(List<Edge> mstEdges, double totalCost, long operationsCount, double executionTimeMs, Map<String, Long> operationCounts, boolean valid) {
        this.mstEdges = mstEdges;
        this.totalCost = totalCost;
        this.operationsCount = operationsCount;
        this.executionTimeMs = executionTimeMs;
        this.operationCounts = operationCounts;
        this.valid = valid;
    }
}
